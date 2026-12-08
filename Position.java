package applications;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** An open position and the applicants who applied for it. */
public class Position {
    private final String name;
    private final List<Skill> requiredSkills;
    private final Map<String, Applicant> applicants = new TreeMap<>();
    private String winner;

    Position(String name, List<Skill> requiredSkills) {
        this.name = name;
        this.requiredSkills = new ArrayList<>(requiredSkills);
    }

    public String getName() {
        return name;
    }

    List<Skill> getRequiredSkills() {
        return Collections.unmodifiableList(requiredSkills);
    }

    void addApplicant(Applicant applicant) {
        applicants.put(applicant.getName(), applicant);
    }

    Applicant findApplicant(String applicantName) {
        return applicants.get(applicantName);
    }

    public List<String> getApplicants() {
        return new ArrayList<>(applicants.keySet());
    }

    void setWinner(String applicantName) {
        winner = applicantName;
    }

    public String getWinner() {
        return winner;
    }
}
