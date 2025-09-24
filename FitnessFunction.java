public class FitnessFunction {
    public static double evaluate(int[] genes) {
        double sum = 0;
        for (int gene : genes) {
            sum += gene;
        }
        return sum;
    }
}
