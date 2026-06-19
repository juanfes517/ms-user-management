package com.user.infrastructure.output.mongodb.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
@Document(collection = "users")
public class UserDocument {

    @Id
    private String id;
    private String email;
    private String fullName;
    @Builder.Default
    private List<BootcampDocument> registeredBootcamps = new ArrayList<>();
}
