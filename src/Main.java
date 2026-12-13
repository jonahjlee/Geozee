import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Properties;
import java.util.stream.IntStream;

public class Main {

    private static final Path defaultProperties = Path.of("./countries.properties");

    private static final int NUM_SLOTS = 9;

    public static void main(String[] args) throws IOException {

        Path toProperties = getPropertiesPath(args);
        Properties countriesProperties = getCountriesProperties(toProperties);
        ScoreOptimizer optimizer = getOptimizer(countriesProperties);

        optimizer.run();
    }

    private static Path getPropertiesPath(String[] args) {
        Path toProperties;
        try {
            toProperties = Path.of(args[0]);
        } catch (Exception e) {
            System.out.printf("Could not parse properties from CLI args; " +
                    "using default file: %s%n", defaultProperties);
            toProperties = defaultProperties;
        }
        return toProperties.normalize().toAbsolutePath();
    }

    private static Properties getCountriesProperties(Path toProperties) throws IOException {
        Properties countries = new Properties();
        countries.load(new FileReader(toProperties.toFile()));
        return countries;
    }

    private static ScoreOptimizer getOptimizer(Properties countriesProperties) {
        Country[] countries = new Country[NUM_SLOTS];
        Attribute[] attributes = new Attribute[NUM_SLOTS];

        IntStream.range(0, NUM_SLOTS).forEach(i -> {
            countries[i] = Country.parse(countriesProperties, i);
            attributes[i] = Attribute.parse(countriesProperties, i);
        });

        return new ScoreOptimizer(countries, attributes);
    }

}