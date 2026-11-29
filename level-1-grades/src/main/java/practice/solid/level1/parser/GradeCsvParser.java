package practice.solid.level1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class GradeCsvParser implements GradeParser {
    private static final Logger logger = LoggerFactory.getLogger(GradeCsvParser.class);

    @Override
    public ParsedGrades parse(Path input) throws IOException {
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

        return new ParsedGrades(scores, subjects);
    }
}
