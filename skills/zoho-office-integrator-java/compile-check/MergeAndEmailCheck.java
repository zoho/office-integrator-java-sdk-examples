import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import org.apache.commons.io.IOUtils;

import com.zoho.officeintegrator.util.APIResponse;
import com.zoho.officeintegrator.v1.FileBodyWrapper;
import com.zoho.officeintegrator.v1.InvalidConfigurationException;
import com.zoho.officeintegrator.v1.MergeAndDownloadDocumentParameters;
import com.zoho.officeintegrator.v1.V1Operations;
import com.zoho.officeintegrator.v1.WriterResponseHandler;

/** Compile-only check for the "merge to PDF, then email" example in the merge java-mapping. */
public class MergeAndEmailCheck {

    /** Implemented by the application; not part of the SDK. */
    interface MailSender {
        void send(String to, String subject, File attachment) throws Exception;
    }

    static void mergeToPdfAndEmail(MailSender mailer, String recipient) throws Exception {
        V1Operations sdkOperations = new V1Operations();
        MergeAndDownloadDocumentParameters parameters = new MergeAndDownloadDocumentParameters();
        parameters.setFileUrl("https://example.com/template.zdoc");
        parameters.setMergeDataJsonUrl("https://example.com/data.json");
        parameters.setOutputFormat("pdf");

        APIResponse<WriterResponseHandler> response = sdkOperations.mergeAndDownloadDocument(parameters);
        int status = response.getStatusCode();
        if (status < 200 || status > 299) {
            InvalidConfigurationException error = (InvalidConfigurationException) response.getObject();
            throw new IllegalStateException("Merge failed: " + error.getMessage() + " code=" + error.getCode());
        }

        FileBodyWrapper body = (FileBodyWrapper) response.getObject();
        File pdf = new File(System.getProperty("java.io.tmpdir"), body.getFile().getName());
        try (InputStream in = body.getFile().getStream(); OutputStream out = new FileOutputStream(pdf)) {
            IOUtils.copy(in, out);
        }
        mailer.send(recipient, "Your document", pdf);
    }
}
