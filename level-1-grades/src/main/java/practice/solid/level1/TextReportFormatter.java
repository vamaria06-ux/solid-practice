package practice.solid.level1;

import java.util.List;
import java.util.Locale;

public class TextReportFormatter implements GradeReportFormatter {
    @Override
    public String format(List<StudentStats> stats, double groupAverage) {
        StringBuilder sb = new StringBuilder();
        sb.append("ВЕДОМОСТЬ УСПЕВАЕМОСТИ\n======================\n");

        for (StudentStats s : stats) {
            String avgStr = String.format(Locale.US, "%.1f", s.getAverageScore());
            sb.append(s.getName())
                    .append(": предметов ").append(s.getSubjectsCount())
                    .append(", средний балл ").append(avgStr)
                    .append(" (").append(s.getGrade()).append(")\n");
        }

        String groupAvgStr = Double.isNaN(groupAverage) ? "-" : String.format(Locale.US, "%.1f", groupAverage);
        sb.append("----------------------\n");
        sb.append("Средний балл группы: ").append(groupAvgStr).append("\n");
        return sb.toString();
    }
}
