import java.util.Properties;
import java.util.Scanner;

public abstract class Attribute {

    final String name;

    protected Attribute(String name) {
        this.name = name;
    }

    /**
     * @return Prompt the user to get the scores for a list of countries.
     *         Each country gets a score ranging from 0 to 100, inclusive.
     */
    abstract double[] getScores(Country[] countries, Scanner scanner);

    public String getName() {
        return name;
    }

    static Attribute parse(Properties countriesProperties, int idx) {

        int attributeNumber = idx + 1;
        String name = countriesProperties.getProperty("attribute." + attributeNumber + ".name");
        String type = countriesProperties.getProperty("attribute." + attributeNumber + ".type");

        if (type.equals("Boolean")) {
            return new BooleanAttribute(name);
        } else if (type.equals("Ranked")) {
            return new RankedAttribute(name);
        } else {
            throw new IllegalStateException("Unexpected attribute type: " + type);
        }
    }
}
