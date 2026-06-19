package com.user.infrastructure.output.mongodb.adapter;

import com.user.domain.model.User;
import com.user.domain.spi.IUserPersistencePort;
import com.user.infrastructure.helper.exceptions.UserNotFoundException;
import com.user.infrastructure.helper.mapper.IUserMapper;
import com.user.infrastructure.output.mongodb.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserMongoDBAdapter implements IUserPersistencePort {

    private final IUserRepository userRepository;
    private final IUserMapper userMapper;

    @Override
    public Mono<User> findByEmail(String email) {
        return userRepository.findByEmail(email)
                .switchIfEmpty(Mono.error(new UserNotFoundException(email)))
                .map(userMapper::toDomain);
    }

    @Override
    public Mono<User> save(User user) {
        return userRepository.save(userMapper.toDocument(user))
                .map(userMapper::toDomain);
    }
}
