package com.user.infrastructure.config;

import com.user.domain.api.IUserServicePort;
import com.user.domain.spi.IUserPersistencePort;
import com.user.domain.usecase.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public IUserServicePort userService(IUserPersistencePort userPersistencePort) {
        return new UserUseCase(userPersistencePort);
    }
}
