import java.util.Random;

public class Individual {
    private int[] genes;
    private double fitness;

    public Individual(int geneLength) {
        genes = new int[geneLength];
        Random rand = new Random();
        for (int i = 0; i < geneLength; i++) {
            genes[i] = rand.nextInt(2); // 0 ou 1
        }
    }

    public int[] getGenes() {
        return genes;
    }

    public double getFitness() {
        return fitness;
    }

    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    public void computeFitness() {
        this.fitness = FitnessFunction.evaluate(genes);
    }

    public Individual crossover(Individual partner) {
        Random rand = new Random();
        int geneLength = genes.length;
        Individual child = new Individual(geneLength);
        int crossoverPoint = rand.nextInt(geneLength);

        for (int i = 0; i < geneLength; i++) {
            if (i < crossoverPoint) {
                child.genes[i] = this.genes[i];
            } else {
                child.genes[i] = partner.genes[i];
            }
        }
        return child;
    }

    public void mutate(double mutationRate) {
        Random rand = new Random();
        for (int i = 0; i < genes.length; i++) {
            if (rand.nextDouble() < mutationRate) {
                genes[i] = 1 - genes[i];
            }
        }
    }
}
