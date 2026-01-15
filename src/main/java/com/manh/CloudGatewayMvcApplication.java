package com.manh;

import com.manh.gateway.config.tenant.TenantOAuthClientProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
//@EnableConfigurationProperties(TenantOAuthClientProperties.class)
public class CloudGatewayMvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(CloudGatewayMvcApplication.class, args);
	}

}
