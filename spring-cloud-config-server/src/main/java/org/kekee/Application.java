package org.kekee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.config.server.EnableConfigServer;
//import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author cocoa
 */
@SpringBootApplication // Boot 4 modular: no JDBC starter on classpath, DataSource auto-config absent so no exclude needed
@EnableDiscoveryClient
@EnableConfigServer
public class Application {
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}
