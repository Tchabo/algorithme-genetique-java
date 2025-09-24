import java.util.*;

public class GeneticAlgorithm {
    private List<Individual> population;
    private double mutationRate;
    private int geneLength;

    public GeneticAlgorithm(int populationSize, int geneLength, double mutationRate) {
        this.geneLength = geneLength;
        this.mutationRate = mutationRate;
        population = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            population.add(new Individual(geneLength));
        }
    }

    public List<Individual> getPopulation() {
        return population;
    }

    public void evaluateFitnessSequential() {
        for (Individual ind : population) {
            ind.computeFitness();
        }
    }

    public void evaluateFitnessParallel() {
        population.parallelStream().forEach(Individual::computeFitness);
    }

    private Individual tournamentSelection() {
        Random rand = new Random();
        Individual i1 = population.get(rand.nextInt(population.size()));
        Individual i2 = population.get(rand.nextInt(population.size()));
        return (i1.getFitness() > i2.getFitness()) ? i1 : i2;
    }

    public void evolve() {
        List<Individual> newPopulation = new ArrayList<>();
        for (int i = 0; i < population.size(); i++) {
            Individual parent1 = tournamentSelection();
            Individual parent2 = tournamentSelection();
            Individual child = parent1.crossover(parent2);
            child.mutate(mutationRate);
            newPopulation.add(child);
        }
        population = newPopulation;
    }
}
