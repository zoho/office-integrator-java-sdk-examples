import com.zoho.officeintegrator.util.APIResponse;
import com.zoho.officeintegrator.util.StreamWrapper;
import com.zoho.officeintegrator.v1.*;
import java.util.*;

public class SdkSurfaceCheck {
	static void writer(V1Operations ops) throws Exception {
		CreateDocumentParameters cd = new CreateDocumentParameters();
		cd.setUrl("u"); cd.setDocument((StreamWrapper) null); cd.setCallbackSettings(new CallbackSettings());
		cd.setDocumentDefaults(new DocumentDefaults()); cd.setEditorSettings(new EditorSettings());
		cd.setPermissions(new HashMap<String, Object>()); cd.setDocumentInfo(new DocumentInfo());
		cd.setUserInfo(new UserInfo()); cd.setUiOptions(new UiOptions());
		APIResponse<WriterResponseHandler> r = ops.createDocument(cd);
		CreateDocumentResponse cr = (CreateDocumentResponse) r.getObject();
		cr.getDocumentUrl(); cr.getDocumentId(); cr.getSaveUrl(); cr.getSessionId(); cr.getSessionDeleteUrl(); cr.getDocumentDeleteUrl();
		r = ops.createFillableTemplateDocument(cd);
		FillableLinkParameters fl = new FillableLinkParameters();
		fl.setDocument(null); fl.setUrl("u"); fl.setDocumentInfo(new DocumentInfo()); fl.setUserInfo(new UserInfo());
		fl.setPrefillData(new HashMap<String, Object>()); fl.setFormLanguage("en");
		FillableSubmissionSettings fs = new FillableSubmissionSettings();
		FillableCallbackSettings fc = new FillableCallbackSettings();
		fc.setUrl("u"); fc.setOutput(new FillableLinkOutputSettings()); fc.setHttpMethodType("post"); fc.setRetries(1); fc.setTimeout(1);
		fs.setCallbackOptions(fc); fs.setRedirectUrl("u"); fs.setOnsubmitMessage("m"); fl.setSubmitSettings(fs);
		FillableFormOptions fo = new FillableFormOptions(); fo.setDownload(true); fo.setPrint(true); fo.setSubmit(true); fl.setFormOptions(fo);
		r = ops.createFillableLink(fl);
		((FillableLinkResponse) r.getObject()).getFillableFormUrl();
		CompareDocumentParameters cp = new CompareDocumentParameters();
		cp.setDocument1(null); cp.setUrl1("u"); cp.setDocument2(null); cp.setUrl2("u"); cp.setTitle("t"); cp.setLang("en");
		r = ops.compareDocument(cp);
		CompareDocumentResponse cmp = (CompareDocumentResponse) r.getObject(); cmp.getCompareUrl(); cmp.getSessionDeleteUrl();
		WatermarkParameters wp = new WatermarkParameters(); WatermarkSettings ws = new WatermarkSettings();
		ws.setText("t"); ws.setType("t"); ws.setOrientation("o"); ws.setFontName("f"); ws.setFontSize(10); ws.setFontColor("#000"); ws.setOpacity(70.0);
		wp.setUrl("u"); wp.setDocument(null); wp.setWatermarkSettings(ws);
		r = ops.createWatermarkDocument(wp);
		((FileBodyWrapper) r.getObject()).getFile().getName();
		PreviewParameters pp = new PreviewParameters(); PreviewDocumentInfo pi = new PreviewDocumentInfo(); pi.setDocumentName("n");
		pp.setUrl("u"); pp.setDocument(null); pp.setDocumentInfo(pi); pp.setPermissions(new HashMap<String, Object>());
		r = ops.createDocumentPreview(pp);
		PreviewResponse pr = (PreviewResponse) r.getObject();
		pr.getPreviewUrl(); pr.getDocumentId(); pr.getSessionId(); pr.getSessionDeleteUrl(); pr.getDocumentDeleteUrl();
		DocumentConversionParameters dc = new DocumentConversionParameters(); DocumentConversionOutputOptions oo = new DocumentConversionOutputOptions();
		oo.setFormat("pdf"); oo.setDocumentName("n"); oo.setPassword("p"); oo.setIncludeChanges("all"); oo.setIncludeComments("all");
		dc.setDocument(null); dc.setUrl("u"); dc.setPassword("p"); dc.setOutputOptions(oo);
		r = ops.convertDocument(dc);
		((FileBodyWrapper) r.getObject()).getFile().getStream();
		CombinePdfParameters cb = new CombinePdfParameters(); CombinePdfOutputSettings co = new CombinePdfOutputSettings(); co.setName("n");
		cb.setFiles(new ArrayList<StreamWrapper>()); cb.setInputOptions(new HashMap<String, Object>()); cb.setOutputSettings(co);
		r = ops.combinePdf(cb);
		((FileBodyWrapper) r.getObject()).getFile();
		DocumentMeta dm = (DocumentMeta) ops.getDocumentInfo("id").getObject();
		dm.getDocumentId(); dm.getCollaboratorsCount(); dm.getActiveSessionsCount(); dm.getDocumentName(); dm.getDocumentType();
		dm.getCreatedTime(); dm.getCreatedTimeMs(); dm.getExpiresOn(); dm.getExpiresOnMs();
		((DocumentDeleteSuccessResponse) ops.deleteDocument("id").getObject()).getDocumentDeleted();
		SessionMeta sm = (SessionMeta) ops.getSession("id").getObject();
		sm.getStatus(); SessionInfo si = sm.getInfo(); SessionUserInfo su = sm.getUserInfo();
		si.getDocumentId(); si.getCreatedTime(); si.getCreatedTimeMs(); si.getExpiresOn(); si.getExpiresOnMs(); si.getSessionUrl(); si.getSessionDeleteUrl();
		AllSessionsResponse as = (AllSessionsResponse) ops.getAllSessions("id").getObject();
		as.getDocumentId(); as.getCollaboratorsCount(); as.getActiveSessionsCount(); as.getDocumentName(); as.getDocumentType(); as.getSessions();
		((DocumentSessionDeleteSuccessResponse) ops.deleteSession("id").getObject()).getSessionDeleted();
		MailMergeTemplateParameters mt = new MailMergeTemplateParameters();
		r = ops.createMailMergeTemplate(mt); r = ops.getMergeFields(new GetMergeFieldsParameters());
	}

	static void pdf(V1Operations ops) throws Exception {
		EditPdfParameters e = new EditPdfParameters(); PdfEditorSettings es = new PdfEditorSettings(); es.setUnit("in"); es.setLanguage("en");
		e.setUrl("u"); e.setDocument(null); e.setCallbackSettings(new CallbackSettings()); e.setEditorSettings(es);
		e.setDocumentInfo(new DocumentInfo()); e.setUserInfo(new UserInfo()); e.setUiOptions(new PdfEditorUiOptions());
		APIResponse<PdfEditorResponseHandler> r = ops.editPdf(e);
		CreateDocumentResponse c = (CreateDocumentResponse) r.getObject();
		DocumentMeta dm = (DocumentMeta) ops.getPdfDocumentInfo("id").getObject();
		((DocumentDeleteSuccessResponse) ops.deletePdfDocument("id").getObject()).getDocumentDeleted();
		SessionMeta sm = (SessionMeta) ops.getPdfDocumentSession("id").getObject();
		((DocumentSessionDeleteSuccessResponse) ops.deletePdfDocumentSession("id").getObject()).getSessionDeleted();
	}

	static void sheet(V1Operations ops) throws Exception {
		CreateSheetParameters p = new CreateSheetParameters(); SheetCallbackSettings cs = new SheetCallbackSettings();
		cs.setSaveFormat("xlsx"); cs.setSaveUrl("u"); cs.setSaveUrlParams(new HashMap<String, Object>()); cs.setSaveUrlHeaders(new HashMap<String, Object>());
		p.setUrl("u"); p.setDocument(null); p.setCallbackSettings(cs); p.setEditorSettings(new SheetEditorSettings());
		p.setPermissions(new HashMap<String, Object>()); p.setDocumentInfo(new DocumentInfo()); p.setUserInfo(new SheetUserSettings()); p.setUiOptions(new SheetUiOptions());
		APIResponse<SheetResponseHandler> r = ops.createSheet(p);
		CreateSheetResponse c = (CreateSheetResponse) r.getObject();
		c.getDocumentUrl(); c.getDocumentId(); c.getSaveUrl(); c.getSessionId(); c.getSessionDeleteUrl(); c.getDocumentDeleteUrl(); c.getGridviewUrl();
		((FileDeleteSuccessResponse) ops.deleteSheet("id").getObject()).getDocDelete();
		SheetPreviewParameters sp = new SheetPreviewParameters(); sp.setUrl("u"); sp.setDocument(null); sp.setLanguage("en"); sp.setPermissions(new HashMap<String, Object>());
		SheetPreviewResponse pr = (SheetPreviewResponse) ops.createSheetPreview(sp).getObject();
		pr.getGridviewUrl(); pr.getPreviewUrl(); pr.getDocumentId(); pr.getSessionId(); pr.getSessionDeleteUrl(); pr.getDocumentDeleteUrl();
		SheetDownloadParameters dp = new SheetDownloadParameters(); dp.setFormat("pdf");
		APIResponse<SheetResponseHandler> d = ops.downloadSheet("id", dp);
		SheetConversionParameters cp = new SheetConversionParameters(); SheetConversionOutputOptions oo = new SheetConversionOutputOptions();
		oo.setFormat("pdf"); oo.setDocumentName("n"); cp.setUrl("u"); cp.setDocument(null); cp.setOutputOptions(oo);
		((FileBodyWrapper) ops.convertSheet(cp).getObject()).getFile();
		SessionMeta sm = (SessionMeta) ops.getSheetSession("id").getObject();
		((SessionDeleteSuccessResponse) ops.deleteSheetSession("id").getObject()).getSessionDelete();
	}

	static void show(V1Operations ops) throws Exception {
		CreatePresentationParameters p = new CreatePresentationParameters(); ZohoShowEditorSettings es = new ZohoShowEditorSettings();
		p.setUrl("u"); p.setDocument(null); p.setCallbackSettings(new CallbackSettings()); p.setEditorSettings(es);
		p.setPermissions(new HashMap<String, Object>()); p.setDocumentInfo(new DocumentInfo()); p.setUserInfo(new UserInfo());
		APIResponse<ShowResponseHandler> r = ops.createPresentation(p);
		CreateDocumentResponse c = (CreateDocumentResponse) r.getObject();
		((FileDeleteSuccessResponse) ops.deletePresentation("id").getObject()).getDocDelete();
		PresentationPreviewParameters pp = new PresentationPreviewParameters(); pp.setUrl("u"); pp.setDocument(null); pp.setLanguage("en"); pp.setDocumentInfo(new DocumentInfo());
		PreviewResponse pr = (PreviewResponse) ops.createPresentationPreview(pp).getObject();
		ConvertPresentationParameters cp = new ConvertPresentationParameters(); cp.setUrl("u"); cp.setDocument(null); cp.setFormat("pdf");
		((FileBodyWrapper) ops.convertPresentation(cp).getObject()).getFile();
		SessionMeta sm = (SessionMeta) ops.getPresentationSession("id").getObject();
		((SessionDeleteSuccessResponse) ops.deletePresentationSession("id").getObject()).getSessionDelete();
	}
}
