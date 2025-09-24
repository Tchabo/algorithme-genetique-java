public class Main {
    public static void main(String[] args) {
        int populationSize = 200;
        int geneLength = 50;
        double mutationRate = 0.01;
        int generations = 50;

        System.out.println("=== VERSION SÉQUENTIELLE ===");
        GeneticAlgorithm gaSeq = new GeneticAlgorithm(populationSize, geneLength, mutationRate);

        long startSeq = System.currentTimeMillis();
        for (int generation = 0; generation < generations; generation++) {
            gaSeq.evaluateFitnessSequential();
            double bestFitness = gaSeq.getPopulation().stream()
                                      .mapToDouble(Individual::getFitness)
                                      .max()
                                      .orElse(0);
            System.out.println("[SÉQUENTIEL] Génération " + generation +
                               " | Meilleure fitness : " + bestFitness);
            gaSeq.evolve();
        }
        long endSeq = System.currentTimeMillis();
        long timeSeq = endSeq - startSeq;
        System.out.println("\nTemps total SÉQUENTIEL: " + timeSeq + " ms\n");

        System.out.println("=== VERSION PARALLÈLE ===");
        GeneticAlgorithm gaPar = new GeneticAlgorithm(populationSize, geneLength, mutationRate);

        long startPar = System.currentTimeMillis();
        for (int generation = 0; generation < generations; generation++) {
            gaPar.evaluateFitnessParallel();
            double bestFitness = gaPar.getPopulation().stream()
                                      .mapToDouble(Individual::getFitness)
                                      .max()
                                      .orElse(0);
            System.out.println("[PARALLÈLE] Génération " + generation +
                               " | Meilleure fitness : " + bestFitness);
            gaPar.evolve();
        }
        long endPar = System.currentTimeMillis();
        long timePar = endPar - startPar;
        System.out.println("\nTemps total PARALLÈLE: " + timePar + " ms\n");

        double speedup = (double) timeSeq / timePar;
        System.out.println("Résumé : ");
        System.out.println("  SÉQUENTIEL = " + timeSeq + " ms");
        System.out.println("  PARALLÈLE  = " + timePar + " ms");
        System.out.printf("  Speedup = %.2fx\n", speedup);
    }
}
