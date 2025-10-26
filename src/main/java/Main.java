import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.amazon.awssdk.services.ses.SesClient;

public final class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    private final ObjectMapper objectMapper;
    private final EmailSender emailSender;

    public Main() {
        try {
            var mailFrom = System.getenv("SECRET_SANTA_MAIL_FROM");
            objectMapper = new ObjectMapper();
            emailSender = new EmailSender(SesClient.create(), mailFrom);
        } catch (RuntimeException e) {
            log.error("Exception thrown.", e);
            throw e;
        }
    }

    void main(String[] args) throws IOException {
        try {
            log.info("args: {}", (Object) args);
            var configFile = args[0];
            log.debug("configFile: {}", configFile);
            var config = objectMapper.readValue(new File(configFile), Configuration.class);
            log.info("config: {}", config);
            var assignments = Drawer.draw(config);
            log.info("assignments: {}", assignments);
            for (var assignment : assignments) {
                emailSender.send(assignment);
            }
        } catch (RuntimeException | IOException e) {
            log.error("Exception thrown.", e);
            throw e;
        }
    }
}
