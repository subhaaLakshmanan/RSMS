package com.ridsys.rsms.databaseconfig;

import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSourceConfig {
//	@Bean(name = "db1DataSource")
//	@ConfigurationProperties(prefix = "spring.datasource.db1")
//	public DataSource db1DataSource() {
//		return DataSourceBuilder.create().build();
//	}
//
//	@Bean(initMethod = "migrate")
//	public Flyway flywayDb1(@Qualifier("db1DataSource") DataSource ds) {
//		return Flyway.configure().dataSource(ds).locations("classpath:db/migration/db1").load();
//	}
}
