package com.digthetechnology.dagger.configuration;

import javax.sql.DataSource;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.quartz.QuartzDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for a custom Quartz DataSource.
 * 
 * <p>
 * This configuration defines a dedicated DataSource for Quartz Scheduler jobs
 * and triggers persistence. It uses the {@link QuartzDataSource} annotation to
 * indicate that this DataSource bean is exclusively for Quartz usage,
 * separating it from the main application DataSource.
 * </p>
 * 
 * <h3>Use case</h3>
 * <p>
 * In applications where you want to keep your Quartz job data separate from
 * your main application's database, define a custom Quartz DataSource here.
 * This avoids polluting your business database with scheduling tables.
 * </p>
 * 
 * <h3>Example:</h3>
 * 
 * <pre>
 * // application.properties
 * spring.datasource.driver-class-name=org.postgresql.Driver
 * spring.datasource.url=jdbc:postgresql://localhost:5432/myappdb
 * spring.datasource.username=myapp_user
 * spring.datasource.password=myapp_pass
 * 
 * 
 * spring.quartz-datasource.url=jdbc:postgresql://localhost:5432/quartzdb
 * spring.quartz-datasource.username=quartz_user
 * spring.quartz-datasource.password=quartz_pass
 * spring.quartz-datasource.driver-class-name=org.postgresql.Driver
 * </pre>
 * 
 * <p>
 * Quartz will use the above quartzdb for all job scheduling persistence,
 * keeping it isolated from the main app database.
 * </p>
 */
@Configuration
@ConditionalOnProperty(name = "spring.custom-quartz.datasource.enabled", havingValue = "true", matchIfMissing = false)
public class DaggerQuartzDataSourceConfig {

	/**
	 * Creates the DataSource for Quartz Scheduler.
	 * 
	 * The configuration properties should be prefixed with
	 * "spring.quartz-datasource".
	 * 
	 * This bean is annotated with {@link QuartzDataSource} to ensure Spring Boot
	 * uses it only for Quartz internals.
	 * 
	 * @return the configured Quartz DataSource
	 */
	@Bean
	@QuartzDataSource
	@ConfigurationProperties(prefix = "spring.quartz-datasource")
	DataSource quartzDataSource() {
		return DataSourceBuilder.create().build();
	}
}
