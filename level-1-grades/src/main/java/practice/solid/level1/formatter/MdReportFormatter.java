package practice.solid.level1;

import java.util.List;
import java.util.Locale;

public class MdReportFormatter implements GradeReportFormatter {
    @Override
    public String format(List<StudentStats> stats, double groupAverage) {
        StringBuilder sb = new StringBuilder();
        sb.append("# Ведомость успеваемости\n\n")
                .append("| Студент | Предметов | Средний балл | Оценка |\n")
                .append("| :--- | :---: | :---: | :--- |\n");

        for (StudentStats s : stats) {
            String avgStr = String.format(Locale.US, "%.1f", s.getAverageScore());
            sb.append("| ").append(s.getName())
                    .append(" | ").append(s.getSubjectsCount())
                    .append(" | ").append(avgStr)
                    .append(" | ").append(s.getGrade())
                    .append(" |\n");
        }

        String groupAvgStr = Double.isNaN(groupAverage) ? "-" : String.format(Locale.US, "%.1f", groupAverage);
        sb.append("\n**Средний балл группы:** ").append(groupAvgStr).append("\n");
        return sb.toString();
    }
}
