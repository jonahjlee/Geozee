import java.util.*;

public class RankedAttribute extends Attribute {

    public RankedAttribute(String name) {
        super(name);
    }

    public double getScore(int indexInt, int numTotal) {
        // Interpolate linearly: if index == 0, return 100
        //                       if index <= numTotal - 1, return 0

        double maxPointsIndex = 0;
        double minPointsIndex = numTotal - 1;

        double fractionOfMax = ((double) indexInt - minPointsIndex) / (maxPointsIndex - minPointsIndex);

        return Double.max(0.0, Double.min(fractionOfMax, 1.0)) * 100;
    }

    @Override
    double[] getScores(Country[] countries, Scanner scanner) {

        System.out.println("Rank the countries in terms of " + name);

        List<String> countryNamesCleaned = Arrays.stream(countries)
                .map(Country::getName)
                .map(String::toLowerCase)
                .map(String::trim)
                .toList();

        boolean[] hasBeenRanked = new boolean[countries.length];
        Arrays.fill(hasBeenRanked, false);

        double[] scores = new double[countries.length];
        for (int i = 0; i < countries.length; i++) {

            System.out.print("Number " + (i + 1) + ": ");

            int countryIndex = -1;
            while (countryIndex == -1) {
                String scanInput = scanner.nextLine();
                try {
                    countryIndex = getCountryIndex(countryNamesCleaned, hasBeenRanked, scanInput);
                } catch (NoSuchElementException | IllegalArgumentException e) {
                    System.out.print(e.getMessage() + ", try again: ");
                }
            }

            hasBeenRanked[countryIndex] = true;
            scores[countryIndex] = getScore(i, countries.length);
        }

        return scores;
    }

    private int getCountryIndex(
            List<String> countryNamesToRankCleaned,
            boolean[] hasBeenRanked,
            String scanInput
    ) throws NoSuchElementException {
        String inputCleaned = scanInput.toLowerCase().trim();

        if (!countryNamesToRankCleaned.contains(inputCleaned)) {
            throw new NoSuchElementException("Invalid country name: \"" + scanInput + "\"");
        }

        int matchIdx = countryNamesToRankCleaned.indexOf(inputCleaned);

        if (hasBeenRanked[matchIdx]) {
            throw new IllegalArgumentException("Country \"" + inputCleaned + "\" is already ranked");
        }

        return matchIdx;
    }
}
