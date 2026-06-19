package com.user.domain.spi;

import com.user.domain.model.User;
import reactor.core.publisher.Mono;

public interface IUserPersistencePort {

    Mono<User> findByEmail(String email);
    Mono<User> save(User user);
}
