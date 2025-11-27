package com.ridsys.rsms.databaseconfig;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.configuration.FluentConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class FlywayConfig {
	 @Bean(initMethod = "migrate")
	    public Flyway flyway(DataSource dataSource) {
	        return Flyway.configure()
	                .dataSource(dataSource)
	                .locations("classpath:db/migration")
	                .baselineOnMigrate(true)
	                .load();
	    }
	
}
