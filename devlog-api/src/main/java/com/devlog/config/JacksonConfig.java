package com.devlog.config;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;

@Configuration
public class JacksonConfig {

    private static final String DATE_TIME_FORMAT =
            "yyyy-MM-dd HH:mm:ss";

    @Bean
    JsonMapperBuilderCustomizer jsonMapperBuilderCustomizer() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);

        SimpleModule javaTimeModule =
                new SimpleModule();

        //LocalDateTime 출력 형식
        javaTimeModule.addSerializer(
                LocalDateTime.class,
                new LocalDateTimeSerializer(formatter)
        );

        //LocalDateTime 입력 형식
        javaTimeModule.addDeserializer(
                LocalDateTime.class,
                new LocalDateTimeDeserializer(formatter)
        );

        return builder ->
                builder.addModule(javaTimeModule);
    }
}