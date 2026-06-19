package com.user.application.handler.impl;

import com.user.application.handler.IUserHandler;
import com.user.domain.api.IUserServicePort;
import com.user.domain.model.Bootcamp;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserHandler implements IUserHandler {

    private final IUserServicePort userService;

    @Override
    public Mono<String> registerBootcamps(List<Bootcamp> bootcamps, String email) {
        return userService.registerBootcamps(bootcamps, email);
    }
}
