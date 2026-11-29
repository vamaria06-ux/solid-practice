package practice.solid.level1;

import java.util.List;

public interface GradeReportFormatter {
    String format(List<StudentStats> stats, double groupAverage);
}
