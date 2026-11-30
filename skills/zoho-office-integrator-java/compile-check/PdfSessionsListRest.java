import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * Not SDK-backed: SDK 1.0.1 has no PDF Editor "Document Sessions" method.
 * Built from the official API page (GET /pdfeditor/officeapi/v1/pdf/{document_id}/sessions).
 * Compiles with javac; not run against the live service.
 */
public class PdfSessionsListRest {
	static String requireEnv(String name) {
		String value = System.getenv(name);
		if (value == null || value.isBlank()) {
			throw new IllegalStateException("Missing required environment variable: " + name);
		}
		return value;
	}

	public static void main(String[] args) throws Exception {
		if (args.length != 1) {
			throw new IllegalArgumentException("Usage: PdfSessionsListRest <document_id>");
		}
		String apiKey = requireEnv("OFFICE_INTEGRATOR_API_KEY");
		String baseUrl = requireEnv("OFFICE_INTEGRATOR_BASE_URL").replaceAll("/+$", "");

		// The API takes apikey as a query parameter, so never log this URL.
		URI uri = URI.create(baseUrl + "/pdfeditor/officeapi/v1/pdf/"
				+ URLEncoder.encode(args[0], StandardCharsets.UTF_8)
				+ "/sessions?apikey=" + URLEncoder.encode(apiKey, StandardCharsets.UTF_8));

		HttpResponse<String> response = HttpClient.newHttpClient()
				.send(HttpRequest.newBuilder(uri).GET().build(), HttpResponse.BodyHandlers.ofString());

		if (response.statusCode() / 100 != 2) {
			throw new IllegalStateException("PDF sessions request failed with HTTP " + response.statusCode() + ": " + response.body());
		}
		// Documented fields: document_name, created_time, sessions[] (user_info, status, info.*).
		System.out.println(response.body());
	}
}
