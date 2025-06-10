package io.github.venkat1701.rearclang;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.MapPropertySource;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvException;

@SpringBootApplication
public class RearcLangApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(RearcLangApplication.class);

        app.addInitializers((ApplicationContextInitializer<ConfigurableApplicationContext>) context -> {
            try {
                Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
                Map<String, Object> props = new HashMap<>();
                dotenv.entries().forEach(entry -> props.put(entry.getKey(), entry.getValue()));
                context.getEnvironment().getPropertySources()
                    .addFirst(new MapPropertySource("dotenvProperties", props));
            } catch (DotenvException e) {
                System.out.println("No .env file found. Continuing with environment variables from system.");
            }
        });
        app.run(args);
    }

}
