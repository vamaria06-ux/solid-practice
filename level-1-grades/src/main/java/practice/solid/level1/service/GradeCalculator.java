package practice.solid.level1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GradeCalculator {
    public List<StudentStats> calculate(ParsedGrades data) {
        Map<String, List<Integer>> scores = data.getScores();

        List<StudentStats> stats = new ArrayList<>();

        for (String name : scores.keySet()) {
            List<Integer> s = scores.get(name);
            double sum = 0;

            for (int x : s) {
                sum += x;
            }

            double avg = sum / s.size();

            stats.add(new StudentStats(
                    name,
                    data.getSubjects().get(name).size(),
                    avg
            ));
        }
        return stats;
    }

    public  double calculateGroupAverage(List<StudentStats> stats) {
        if (stats.isEmpty()) {
            return Double.NaN;
        }

        double total = 0;

        for (StudentStats student : stats) {
            total += student.getAverageScore();
        }

        return  total / stats.size();
    }
}
