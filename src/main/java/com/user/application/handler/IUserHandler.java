package com.user.application.handler;

import com.user.domain.model.Bootcamp;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IUserHandler {

    Mono<String> registerBootcamps(List<Bootcamp> bootcamps, String email);
}
