package com.user.infrastructure.input.rest.dto.request;

import com.user.domain.model.Bootcamp;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class UserBootcampRegistrationRequestDTO {

    private String email;
    private List<Bootcamp> bootcamps;
}
