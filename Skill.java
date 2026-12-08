package applications;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A skill that can be required by one or more positions. */
public class Skill {
    private final String name;
    private final List<Position> positions = new ArrayList<>();

    Skill(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    void addPosition(Position position) {
        positions.add(position);
        positions.sort((a, b) -> a.getName().compareTo(b.getName()));
    }

    public List<Position> getPositions() {
        return Collections.unmodifiableList(new ArrayList<>(positions));
    }
}
