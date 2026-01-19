package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static ConfigManager cnf;
    private final static Properties prop = new Properties();

    private ConfigManager() throws IOException {

        String path = "/Users/rahul/Desktop/DemoFolderForAPIAutomation/resources/config.properties";

        try (InputStream inputStream = new FileInputStream(path)) {
            prop.load(inputStream);
        }
    }

    public static ConfigManager getInstance() throws IOException {
        if (cnf == null) {
            synchronized (ConfigManager.class) {
                if (cnf == null) { // double-check
                    cnf = new ConfigManager();
                }
            }
        }
        return cnf;
    }

    public String getString(String key) {
        return prop.getProperty(key);
    }
}
