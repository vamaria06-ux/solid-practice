package practice.solid.level1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class GradeReport {
    private static final Logger logger = LoggerFactory.getLogger(GradeReport.class);

    public void generate(Path input, Path output, String format) throws IOException {
        List<String> lines = Files.readAllLines(input, StandardCharsets.UTF_8);

        Map<String, List<Integer>> scores = new TreeMap<>();
        Map<String, Set<String>> subjects = new TreeMap<>();

        int lineNo = 0;
        for (String line : lines) {
            lineNo++;
            if (lineNo == 1 || line.trim().isEmpty()) {
                continue;
            }
            String[] parts = line.split(";");
            if (parts.length != 3) {
                logger.warn("строка {} пропущена: неверное число полей", lineNo);
                continue;
            }
            String name = parts[0].trim();
            String subject = parts[1].trim();
            int score;
            try {
                score = Integer.parseInt(parts[2].trim());
            } catch (NumberFormatException e) {
                logger.warn("строка {} пропущена: балл не является числом", lineNo);
                continue;
            }
            if (score < 0 || score > 100) {
                logger.warn("строка {} пропущена: балл вне диапазона 0..100", lineNo);
                continue;
            }
            scores.computeIfAbsent(name, k -> new ArrayList<>()).add(score);
            subjects.computeIfAbsent(name, k -> new TreeSet<>()).add(subject);
        }

        List<StudentStats> studentStatsList = new ArrayList<>();
        double totalAvgSum = 0;

        for (String name : scores.keySet()) {
            List<Integer> s = scores.get(name);
            double sum = 0;
            for (int x : s) {
                sum += x;
            }
            double avg = sum / s.size();

            totalAvgSum += avg;
            studentStatsList.add(new StudentStats(name, subjects.get(name).size(), avg));
        }

        double groupAverage = scores.isEmpty() ? Double.NaN : (totalAvgSum / scores.size());

        GradeReportFormatter formatter;
        switch (format.toLowerCase()) {
            case "txt":
                formatter = new TextReportFormatter();
                break;
            case "html":
                formatter = new HtmlReportFormatter();
                break;
            case "md":
                formatter = new MdReportFormatter();
                break;
            default:
                throw new IllegalArgumentException("Неизвестный формат: " + format);
        }

        String reportContent = formatter.format(studentStatsList, groupAverage);
        Files.writeString(output, reportContent, StandardCharsets.UTF_8);
        logger.info("Отчёт сохранён: {}", output);
    }
}
