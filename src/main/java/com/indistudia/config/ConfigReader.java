package com.indistudia.config;

import java.io.File;
import java.io.IOException;

public class ConfigReader {
    private static final String PATH_TO_CONFIG_FILE = "src/main/resources/application.yml";

    public static DbConfig parseConfig() {
        var mapper = ObjectMapperConfig.initJackson();

        try {
            var result = mapper.readValue(new File(PATH_TO_CONFIG_FILE), DbConfig.class);

            return result;
        } catch (IOException e) {
            System.err.println("Error reading config file: " + e.getMessage());
        }

        return null;
    }
}
