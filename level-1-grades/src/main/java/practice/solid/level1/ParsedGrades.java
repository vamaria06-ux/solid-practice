package practice.solid.level1;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class ParsedGrades {
    private final Map<String, List<Integer>> scores;
    private final Map<String, Set<String>> subjects;

    public ParsedGrades(Map<String, List<Integer>> scores, Map<String, Set<String>> subjects) {
        this.scores = scores;
        this.subjects = subjects;
    }

    public Map<String, List<Integer>> getScores() {
        return scores;
    }

    public Map<String, Set<String>> getSubjects() {
        return subjects;
    }
}
