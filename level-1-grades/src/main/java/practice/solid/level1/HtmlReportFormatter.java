package practice.solid.level1;

import java.util.List;
import java.util.Locale;

public class HtmlReportFormatter implements GradeReportFormatter {
    @Override
    public String format(List<StudentStats> stats, double groupAverage) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><body>\n<h1>Ведомость успеваемости</h1>\n<table>\n")
                .append("<tr><th>Студент</th><th>Предметов</th><th>Средний балл</th><th>Оценка</th></tr>\n");

        for (StudentStats s : stats) {
            String avgStr = String.format(Locale.US, "%.1f", s.getAverageScore());
            sb.append("<tr><td>").append(s.getName())
                    .append("</td><td>").append(s.getSubjectsCount())
                    .append("</td><td>").append(avgStr)
                    .append("</td><td>").append(s.getGrade())
                    .append("</td></tr>\n");
        }

        String groupAvgStr = Double.isNaN(groupAverage) ? "-" : String.format(Locale.US, "%.1f", groupAverage);
        sb.append("</table>\n<p>Средний балл группы: ").append(groupAvgStr).append("</p>\n</body></html>\n");
        return sb.toString();
    }
}
