package utils;
import java.io.*;
import java.util.Properties;

public class PropertyReader {

        private static Properties properties = new Properties();
        private static final String FILE_PATH = "src/main/resources/config.properties";

        // Static block to load properties when the class is first used
        static {
            try (InputStream input = PropertyReader.class.getClassLoader().getResourceAsStream("config.properties")) {
                if (input == null) {
                    System.out.println("Sorry, unable to find config.properties");
                }
                properties.load(input);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        /**
         * Common Getter: Fetches value by key.
         * Returns null if key doesn't exist.
         */
        public static String getPropertyValue(String key) {
            return properties.getProperty(key);
        }

        /**
         * Common Setter: Updates the value in memory and saves it back to the file.
         */
        public static void setProperty(String key, String value) {
            properties.setProperty(key, value);
            saveProperties();
        }

        private static void saveProperties() {
            try (OutputStream output = new FileOutputStream(FILE_PATH)) {
                properties.store(output, "Updated via ConfigManager");
            } catch (IOException e) {
                System.err.println("Could not save config file: " + e.getMessage());
            }
        }
    }



