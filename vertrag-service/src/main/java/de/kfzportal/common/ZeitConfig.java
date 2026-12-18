package de.kfzportal.common;

import java.time.Clock;
import java.time.ZoneId;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Eine Uhr als Bean: In Tests lässt sich so ein festes Datum einsetzen. */
@Configuration
public class ZeitConfig {

    @Bean
    public Clock clock() {
        return Clock.system(ZoneId.of("Europe/Berlin"));
    }
}