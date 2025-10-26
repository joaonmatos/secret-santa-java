import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Drawer {

    private static final Logger log = LoggerFactory.getLogger(Drawer.class);

    private Drawer() {}

    public static List<Assignment> draw(Configuration configuration) {
        log.info("configuration: {}", configuration);
        var interdictions = InterdictionMap.of(configuration);
        log.info("interdictions: {}", interdictions);
        var emails =
                configuration.participants().stream().map(Participant::email).toList();
        var givers =
                configuration.participants().stream().map(Participant::name).toList();
        var receivers = new ArrayList<>(givers);
        do {
            log.info("Suffling...");
            Collections.shuffle(receivers);
        } while (!valid(interdictions, givers, receivers));
        log.debug("emails: {}", emails);
        log.debug("givers: {}", givers);
        log.debug("receivers: {}", receivers);
        return IntStream.range(0, givers.size())
                .mapToObj(i -> new Assignment(emails.get(i), givers.get(i), receivers.get(i)))
                .toList();
    }

    private static boolean valid(InterdictionMap interdictions, List<String> givers, List<String> receivers) {
        return IntStream.range(0, givers.size())
                .noneMatch(i -> interdictions.contains(givers.get(i), receivers.get(i)));
    }
}
