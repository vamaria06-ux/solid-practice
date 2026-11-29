package practice.solid.level1;

import java.io.IOException;
import java.nio.file.Path;

public interface GradeParser {
    ParsedGrades parse(Path input) throws IOException;
}
