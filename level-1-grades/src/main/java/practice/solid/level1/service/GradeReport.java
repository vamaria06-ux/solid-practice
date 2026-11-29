package practice.solid.level1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class GradeReport {
    private static final Logger logger = LoggerFactory.getLogger(GradeReport.class);

    private final GradeParser parser = new GradeCsvParser();
    private final GradeCalculator calculator = new GradeCalculator();

    private final Map<String, GradeReportFormatter> formatters = Map.of(
            "txt", new TextReportFormatter(),
            "html", new HtmlReportFormatter(),
            "md", new MdReportFormatter()
    );

    public void generate(Path input, Path output, String format) throws IOException {
        ParsedGrades data = parser.parse(input);

        GradeReportFormatter formatter = formatters.get(format);

        if (formatter == null) {
            throw new IllegalArgumentException(
                    "Неизвестные формат: " + format
            );
        }

        List<StudentStats> stats = calculator.calculate(data);
        double groupAverage = calculator.calculateGroupAverage(stats);

        String reportContent = formatter.format(stats, groupAverage);

        Files.writeString(output, reportContent, StandardCharsets.UTF_8);

        logger.info("Отчет сохранен: {}", output);
    }
}
