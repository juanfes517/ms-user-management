package com.user;

import com.user.infrastructure.config.DotenvInitializer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MsUserManagenemtApplication {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(MsUserManagenemtApplication.class);
		app.addInitializers(new DotenvInitializer());
		app.run(args);
	}

}
