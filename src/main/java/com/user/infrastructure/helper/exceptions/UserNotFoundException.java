package com.user.infrastructure.helper.exceptions;

import com.user.infrastructure.helper.constants.InfrastructureConstants;
import lombok.Getter;

import java.util.Map;

@Getter
public class UserNotFoundException extends RuntimeException{

    private final String statusCode;
    private final Map<String, String> details;

    public UserNotFoundException(String email) {
        super(InfrastructureConstants.USER_NOT_EXISTS_MESSAGE);
        this.statusCode = InfrastructureConstants.NOT_FOUND_VALUE;
        this.details = Map.of(
                InfrastructureConstants.EMAIL_STRING,
                email);
    }
}
