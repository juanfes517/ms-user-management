package com.user.domain.model;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class User {

    private String id;
    private String email;
    private String fullName;
    private List<Bootcamp> registeredBootcamps;

}
