package applications;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/** Stores skills, positions, applicants, and job applications. */
public class HandleApplications {
    private final SortedMap<String, Skill> skills = new TreeMap<>();
    private final SortedMap<String, Position> positions = new TreeMap<>();
    private final SortedMap<String, Applicant> applicants = new TreeMap<>();

    public void addSkills(String... names) throws ApplicationException {
        if (names == null) throw new ApplicationException();
        SortedMap<String, Boolean> seen = new TreeMap<>();
        for (String name : names) {
            if (name == null || name.trim().isEmpty() || skills.containsKey(name) || seen.put(name, true) != null) {
                throw new ApplicationException();
            }
        }
        for (String name : names) skills.put(name, new Skill(name));
    }

    public void addPosition(String name, String... skillNames) throws ApplicationException {
        if (name == null || name.trim().isEmpty() || positions.containsKey(name) || skillNames == null || skillNames.length == 0) {
            throw new ApplicationException();
        }
        List<Skill> required = new ArrayList<>();
        SortedMap<String, Boolean> seen = new TreeMap<>();
        for (String skillName : skillNames) {
            Skill skill = skills.get(skillName);
            if (skill == null || seen.put(skillName, true) != null) throw new ApplicationException();
            required.add(skill);
        }
        Position position = new Position(name, required);
        positions.put(name, position);
        for (Skill skill : required) skill.addPosition(position);
    }

    public Skill getSkill(String name) {
        return skills.get(name);
    }

    public Position getPosition(String name) {
        return positions.get(name);
    }

    public void addApplicant(String name, String capabilities) throws ApplicationException {
        if (name == null || name.trim().isEmpty() || applicants.containsKey(name) || capabilities == null) {
            throw new ApplicationException();
        }
        SortedMap<String, Integer> parsed = new TreeMap<>();
        if (!capabilities.trim().isEmpty()) {
            for (String item : capabilities.split(",",-1)) {
                String[] parts = item.trim().split(":", -1);
                if (parts.length != 2) throw new ApplicationException();
                String skillName = parts[0].trim();
                if (!skills.containsKey(skillName) || parsed.containsKey(skillName)) throw new ApplicationException();
                try {
                    int level = Integer.parseInt(parts[1].trim());
                    if (level < 1 || level > 10) throw new ApplicationException();
                    parsed.put(skillName, level);
                } catch (NumberFormatException e) {
                    throw new ApplicationException();
                }
            }
        }
        applicants.put(name, new Applicant(name, parsed));
    }

    public String getCapabilities(String applicantName) throws ApplicationException {
        Applicant applicant = applicants.get(applicantName);
        if (applicant == null) throw new ApplicationException();
        StringBuilder result = new StringBuilder();
        for (Map.Entry<String, Integer> capability : applicant.getCapabilities().entrySet()) {
            if (result.length() > 0) result.append(',');
            result.append(capability.getKey()).append(':').append(capability.getValue());
        }
        return result.toString();
    }

    public void enterApplication(String applicantName, String positionName) throws ApplicationException {
        Applicant applicant = applicants.get(applicantName);
        Position position = positions.get(positionName);
        if (applicant == null || position == null || applicant.hasApplied()) throw new ApplicationException();
        for (Skill skill : position.getRequiredSkills()) {
            if (!applicant.getCapabilities().containsKey(skill.getName())) throw new ApplicationException();
        }
        position.addApplicant(applicant);
        applicant.markApplied();
    }

    public int setWinner(String applicantName, String positionName) throws ApplicationException {
        Position position = positions.get(positionName);
        if (position == null || position.getWinner() != null) throw new ApplicationException();
        Applicant applicant = position.findApplicant(applicantName);
        if (applicant == null) throw new ApplicationException();
        int sum = 0;
        for (Skill skill : position.getRequiredSkills()) sum += applicant.getCapabilities().get(skill.getName());
        if (sum <= 6 * position.getRequiredSkills().size()) throw new ApplicationException();
        position.setWinner(applicantName);
        return sum;
    }

    public SortedMap<String, Long> skill_nApplicants() {
        SortedMap<String, Long> counts = new TreeMap<>();
        for (String skillName : skills.keySet()) counts.put(skillName, 0L);
        for (Applicant applicant : applicants.values()) {
            for (String skillName : applicant.getCapabilities().keySet()) {
                counts.put(skillName, counts.get(skillName) + 1L);
            }
        }
        return counts;
    }

    public String maxPosition() {
        String maxName = null;
        int maxApplicants = -1;
        for (Position position : positions.values()) {
            int count = position.getApplicants().size();
            if (count > maxApplicants) {
                maxApplicants = count;
                maxName = position.getName();
            }
        }
        return maxName;
    }
}
