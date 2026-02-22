package com.indistudia.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

public class ObjectMapperConfig {
    private static ObjectMapper mapper;

    private ObjectMapperConfig() {
    }

    public static ObjectMapper initJackson() {
        if (mapper != null) return mapper;

        var objectMapper = new ObjectMapper(new YAMLFactory());

        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        objectMapper.findAndRegisterModules();

        mapper = objectMapper;

        return mapper;
    }
}
