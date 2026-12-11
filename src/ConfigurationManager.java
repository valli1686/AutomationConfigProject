import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class ConfigurationManager {
    private static final ConfigurationManager instance = new ConfigurationManager();
    private final Properties properties = new Properties();

    private ConfigurationManager() {
        try (FileInputStream file = new FileInputStream("config.properties")) {
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static ConfigurationManager getInstance() {
        return instance;
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
