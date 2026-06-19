package com.user.infrastructure.input.rest.controller;

import com.user.application.handler.IUserHandler;
import com.user.infrastructure.input.rest.dto.request.UserBootcampRegistrationRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final IUserHandler userHandler;

    @PostMapping("/bootcamps")
    public ResponseEntity<Mono<String>> registerBootcamps(@RequestBody UserBootcampRegistrationRequestDTO request){
        return ResponseEntity
                .ok(userHandler.registerBootcamps(request.getBootcamps(), request.getEmail()));
    }
}
