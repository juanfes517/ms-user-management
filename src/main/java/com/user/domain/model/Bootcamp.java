package com.user.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class Bootcamp {

    private Long id;
    private String name;
    private String description;
    private LocalDateTime releaseDate;
    private int durationDays;
}
