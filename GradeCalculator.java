package l5week7workshop;

public class GradeCalculator {

    public double calculateAverage(int[] grades) {
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.length;
    }
}

