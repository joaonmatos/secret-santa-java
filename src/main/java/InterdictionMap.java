import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class InterdictionMap {
    private final Map<String, Set<String>> map = new HashMap<>();

    public static InterdictionMap of(Configuration configuration) {
        var map = new InterdictionMap();
        for (var participant : configuration.participants()) {
            map.add(participant.name());
        }
        for (var pool : configuration.pools()) {
            for (var i = 0; i < pool.size(); i++) {
                for (var j = i + 1; j < pool.size(); j++) {
                    map.add(pool.get(i), pool.get(j));
                }
            }
        }
        return map;
    }

    public void add(String participant) {
        map.computeIfAbsent(participant, _k -> new HashSet<>()).add(participant);
    }

    public void add(String a, String b) {
        map.computeIfAbsent(a, _k -> new HashSet<>()).add(b);
        map.computeIfAbsent(b, _k -> new HashSet<>()).add(a);
    }

    public boolean contains(String a, String b) {
        return map.get(a).contains(b);
    }

    @Override
    public String toString() {
        return "InterdictionMap" + map;
    }
}
