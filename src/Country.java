import java.util.Properties;

public class Country {

    private final String name;

    private Country(String name) {
        this.name = name;
    }

    public static Country parse(Properties countriesProperties, int idx) {
        int countryNumber = idx + 1;
        String name = countriesProperties.getProperty("country." + countryNumber + ".name");
        return new Country(name);
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return name;
    }
}
