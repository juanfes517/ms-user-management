package com.user.domain.helper.exceptions;

import com.user.domain.helper.constants.DomainConstants;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class DuplicateBootcampsException extends RuntimeException {

    private final String statusCode;
    private final Map<String, String> details;

    public DuplicateBootcampsException(String message, List<Long> duplicates) {
        super(message);
        this.statusCode = DomainConstants.CONFLICT_VALUE;
        this.details = Map.of(
                DomainConstants.DUPLICATE_VALUES_STRING,
                String.valueOf(duplicates));
    }
}
