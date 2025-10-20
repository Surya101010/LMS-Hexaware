package org.example.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DBPropertyUtil {
    public static Properties loadProperties(String resourceName) throws IOException {
        Properties props = new Properties();
        try (InputStream is = DBPropertyUtil.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (is == null) throw new IOException("Resource not found: " + resourceName);
            props.load(is);
        }
        return props;
    }
}
