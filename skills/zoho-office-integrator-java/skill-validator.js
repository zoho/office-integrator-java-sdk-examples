#!/usr/bin/env node
/**
 * Validates the skill registry against the files on disk, and optionally
 * routes a prompt to matching skills.
 *
 *   node skill-validator.js                 # check structure and links
 *   node skill-validator.js "watermark a document"
 */
const fs = require('fs');
const path = require('path');

const root = __dirname;
const registry = JSON.parse(fs.readFileSync(path.join(root, '.skill-registry.json'), 'utf8'));
const REQUIRED = ['SKILL.md', 'java-mapping.md'];

function checkStructure() {
  const errors = [];
  const ids = new Set();
  for (const skill of registry.skills) {
    if (ids.has(skill.id)) errors.push(`duplicate id ${skill.id}`);
    ids.add(skill.id);
    for (const file of REQUIRED) {
      if (!fs.existsSync(path.join(root, skill.path, file))) errors.push(`${skill.path}/${file} is missing`);
    }
  }
  // every numbered skill folder on disk must be registered
  const registered = new Set(registry.skills.map(s => s.path));
  for (const editor of fs.readdirSync(root).filter(d => d.endsWith('-editor-skill'))) {
    for (const d of fs.readdirSync(path.join(root, editor)).filter(d => /^\d+-/.test(d))) {
      if (!registered.has(`${editor}/${d}`)) errors.push(`${editor}/${d} is not in the registry`);
    }
  }
  return errors;
}

function checkLinks() {
  const errors = [];
  const walk = dir => fs.readdirSync(dir, { withFileTypes: true }).flatMap(e => {
    const p = path.join(dir, e.name);
    if (e.isDirectory()) return e.name === 'compile-check' ? [] : walk(p);
    return e.name.endsWith('.md') && !e.name.startsWith('delete-') ? [p] : [];
  });
  for (const file of walk(root)) {
    const text = fs.readFileSync(file, 'utf8');
    for (const m of text.matchAll(/\]\((?!https?:|#|mailto:)([^)\s]+)\)/g)) {
      const target = m[1].split('#')[0];
      if (target && !fs.existsSync(path.resolve(path.dirname(file), target))) {
        errors.push(`${path.relative(root, file)} links to missing ${target}`);
      }
    }
  }
  return errors;
}

function route(prompt) {
  const p = prompt.toLowerCase();
  return registry.skills
    .map(s => ({ s, hits: s.keywords.filter(k => p.includes(k)).length }))
    .filter(x => x.hits > 0)
    .sort((a, b) => b.hits - a.hits)
    .map(x => x.s);
}

const errors = [...checkStructure(), ...checkLinks()];
errors.forEach(e => console.error('ERROR:', e));
console.log(`${registry.skills.length} skills, ${errors.length} problem(s)`);

// postMessage exists for Writer, Sheet and Show only; PDF Editor has none.
const POSTMESSAGE_WORDS = ['postmessage', 'host page', 'iframe', 'embed', 'xdc'];
function postMessageBranch(prompt, matches) {
  const p = prompt.toLowerCase();
  if (!POSTMESSAGE_WORDS.some(w => p.includes(w))) return null;
  // matches are ranked by keyword hits, so the first one decides the editor
  if (matches.length && matches[0].editor === 'pdf') return 'none';
  return 'offer';
}

const failures = [];
for (const sc of registry.scenarios || []) {
  const matches = route(sc.prompt);
  const ids = matches.map(s => s.id);
  for (const id of sc.expectSkills || []) {
    if (!ids.includes(id)) failures.push(`scenario "${sc.prompt}" did not route to ${id}`);
  }
  const branch = postMessageBranch(sc.prompt, matches);
  if ((sc.expectPostMessage || null) !== branch) {
    failures.push(`scenario "${sc.prompt}" postMessage ${branch} (expected ${sc.expectPostMessage || null})`);
  }
}
failures.forEach(e => console.error('SCENARIO:', e));
console.log(`${(registry.scenarios || []).length} scenario(s), ${failures.length} failure(s)`);
errors.push(...failures);

const prompt = process.argv[2];
if (prompt) {
  const matches = route(prompt);
  if (!matches.length) console.log('No matching skill. Check the SDK before claiming support.');
  matches.forEach(s => {
    console.log(`- ${s.id}: ${s.path}`);
    s.sdkGaps.forEach(g => console.log(`    SDK gap: ${g}`));
  });
  const branch = postMessageBranch(prompt, matches);
  if (branch) console.log(`postMessage: ${branch}`);
}
process.exit(errors.length ? 1 : 0);
