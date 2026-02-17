package pe.edu.cibernext.discoveryserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class McsvInfDiscoveryserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(McsvInfDiscoveryserverApplication.class, args);
	}

}
