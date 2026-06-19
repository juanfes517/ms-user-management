package com.user.domain.api;

import com.user.domain.model.Bootcamp;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IUserServicePort {

    Mono<String> registerBootcamps(List<Bootcamp> bootcamps, String email);
}
