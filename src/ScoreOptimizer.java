import java.util.*;
import java.util.function.Consumer;
import java.util.function.ToDoubleFunction;
import java.util.stream.IntStream;

public class ScoreOptimizer {

    private final Country[] countries;
    private final Attribute[] attributes;

    // scores per country, for each attribute
    private final List<Map<Country, Double>> countryScores = new ArrayList<>();

    private ArrayList<Country> bestPermutation;
    private double bestScore;

    public ScoreOptimizer(Country[] countries, Attribute[] attributes) {
        this.countries = countries;
        this.bestPermutation = new ArrayList<>(List.of(countries));
        this.attributes = attributes;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        // Compute the score for each attribute x each country
        for (Attribute attribute : attributes) {
            double[] attributeCountryScores = attribute.getScores(countries, scanner);
            Map<Country, Double> scoresPerCountry = new HashMap<>();
            for (int i = 0; i < countries.length; i++) {
                Country country = countries[i];
                double score = attributeCountryScores[i];

                System.out.printf("Country %s got a score of %.0f/100 for %s%n",
                        country.getName(), score, attribute.getName());
                scoresPerCountry.put(country, score);
            }
            countryScores.add(scoresPerCountry);
        }


        // Brute force all country permutations
        PermutationHelper.forAllPermutationsRecursive(
                countries.length,
                new ArrayList<>(bestPermutation), // Arbitrary starting input
                getCountryOrderingConsumer()
        );

        System.out.println("Best score is: " + bestScore);
        System.out.println("Best permutation is: " + bestPermutation);

        for (int i = 0; i < attributes.length; i++) {
            Attribute attribute = attributes[i];
            Country country = bestPermutation.get(i);

            System.out.printf("+%.0f for %s in attribute %s%n",
                    countryScores.get(i).get(country), country.getName(), attribute.getName());
        }
    }

    private Consumer<ArrayList<Country>> getCountryOrderingConsumer() {
        int numAttrs = attributes.length;

        // Define the objective to maximize over all permutations of country orderings
        ToDoubleFunction<ArrayList<Country>> objective = countriesOrdering ->
                IntStream.range(0, numAttrs).mapToDouble(i -> {
                    Country selectedCountry = countriesOrdering.get(i);
                    return countryScores.get(i).get(selectedCountry);
                }).sum();

        // For each permutation, compute the score and track the best result
        return countriesOrdering -> {
            double score = objective.applyAsDouble(countriesOrdering);
            if (score > bestScore) {
                bestScore = score;
                bestPermutation = new ArrayList<>(countriesOrdering); // Make a copy, as the list gets mutated during permutation
            }
        };
    }
}
