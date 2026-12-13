import java.util.NoSuchElementException;
import java.util.Scanner;

public class BooleanAttribute extends Attribute {

    public BooleanAttribute(String name) {
        super(name);
    }

    private String getScanPrompt(Country country) {
        return "Does \"" + name + "\" apply to " + country.getName() + "? (Y/N): ";
    }

    private double getScore(String scanInput) {
        String cleanedInput = scanInput.toLowerCase().trim();
        if (cleanedInput.equals("y")) {
            return 100.0;
        } else if (cleanedInput.equals("n")) {
            return 0.0;
        }
        throw new IllegalArgumentException("Answer to yes or no question must be \"Y\" or \"N\"");
    }

    @Override
    double[] getScores(Country[] countries, Scanner scanner) {
        double[] scores = new double[countries.length];
        for (int i = 0; i < countries.length; i++) {

            Country country = countries[i];

            System.out.print(getScanPrompt(country));

            double score = Double.NaN;
            while (Double.isNaN(score)) {
                String scanInput = scanner.nextLine();
                try {
                    score = getScore(scanInput);
                } catch (NoSuchElementException | IllegalArgumentException e) {
                    System.out.print(e.getMessage() + ", try again: ");
                }
            }

            scores[i] = score;


        }
        return scores;
    }
}
