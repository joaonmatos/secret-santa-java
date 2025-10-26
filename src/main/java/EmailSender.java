import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.amazon.awssdk.services.ses.SesClient;

public final class EmailSender implements AutoCloseable {
    private static final Logger log = LoggerFactory.getLogger(EmailSender.class);

    private final SesClient sesClient;
    private final String fromMail;

    public EmailSender(SesClient sesClient, String fromMail) {
        this.sesClient = sesClient;
        this.fromMail = fromMail;
    }

    public void send(Assignment assignment) {
        try {
            log.debug("assignment: {}", assignment);
            var subject = String.format("Amigo Oculto: %s", assignment.giver());
            log.debug("subject: {}", subject);
            var body = String.format("%s, tens de dar um presente a %s", assignment.giver(), assignment.receiver());
            log.debug("body: {}", body);
            sesClient.sendEmail(req -> req.source(fromMail)
                    .destination(dst -> dst.toAddresses(assignment.email()))
                    .message(msg -> msg.subject(sub -> sub.charset("UTF-8").data(subject))
                            .body(b -> b.text(txt -> txt.charset("UTF-8").data(body)))));
        } catch (RuntimeException e) {
            log.error("Exception thrown.", e);
            throw e;
        }
    }

    @Override
    public void close() {
        sesClient.close();
    }
}
