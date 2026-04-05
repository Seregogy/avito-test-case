package org.seregogy.di;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean
    @Primary
    public DataSource dataSource() {
        // Жестко задаем параметры для Docker
        String url = System.getenv().getOrDefault("DATASOURCE_URL", "jdbc:postgresql://postgres:5432/avito-test-case");
        String username = System.getenv().getOrDefault("DATASOURCE_USERNAME", "postgres");
        String password = System.getenv().getOrDefault("DATASOURCE_PASSWORD", "postgres");

        System.out.println("Connecting to: " + url); // Для отладки

        HikariConfig config = new HikariConfig();
        config.setDriverClassName("org.postgresql.Driver");
        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);

        return new HikariDataSource(config);
    }
}