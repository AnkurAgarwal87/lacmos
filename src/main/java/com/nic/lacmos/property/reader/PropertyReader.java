package com.nic.lacmos.property.reader;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class PropertyReader {

    private static final Properties properties = new Properties();
    
    @Autowired
    private Environment env;

    /*public PropertyReader() {
        loadProperties("application.properties");
        loadProperties("application-beta.properties");
        loadProperties("application-local.properties");
    }

    private void loadProperties(String fileName) {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input != null) {
                properties.load(input);
            } else {
                System.out.println("Warning: Unable to find " + fileName);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }*/

    public String getProperty(String key) {
        return env.getProperty(key);
    }
}
