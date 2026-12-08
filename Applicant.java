package applications;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/** Internal representation of an applicant and their skill levels. */
final class Applicant {
    private final String name;
    private final Map<String, Integer> capabilities = new TreeMap<>();
    private boolean applied;

    Applicant(String name, Map<String, Integer> capabilities) {
        this.name = name;
        this.capabilities.putAll(capabilities);
    }

    String getName() {
        return name;
    }

    Map<String, Integer> getCapabilities() {
        return Collections.unmodifiableMap(capabilities);
    }

    boolean hasApplied() {
        return applied;
    }

    void markApplied() {
        applied = true;
    }
}
