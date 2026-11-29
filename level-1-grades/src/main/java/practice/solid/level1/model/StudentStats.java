package practice.solid.level1;

public class StudentStats {
    private final String name;
    private final int subjectsCount;
    private final double averageScore;
    private final String grade;

    public StudentStats(String name, int subjectsCount, double averageScore) {
        this.name = name;
        this.subjectsCount = subjectsCount;
        this.averageScore = averageScore;
        this.grade = calculateGrade(averageScore);
    }

    private static String calculateGrade(double avg) {
        if (avg >= 90) return "отлично";
        if (avg >= 75) return "хорошо";
        if (avg >= 60) return "удовлетворительно";
        return "неудовлетворительно";
    }

    public String getName() { return name; }
    public int getSubjectsCount() { return subjectsCount; }
    public double getAverageScore() { return averageScore; }
    public String getGrade() { return grade; }
}
