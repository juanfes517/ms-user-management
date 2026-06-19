package com.user.infrastructure.output.mongodb.document;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class BootcampDocument {

    private Long id;
    private String name;
    private String description;
    private LocalDateTime releaseDate;
    private int durationDays;
}
