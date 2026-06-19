package com.user.infrastructure.helper.mapper;

import com.user.domain.model.User;
import com.user.infrastructure.output.mongodb.document.UserDocument;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IUserMapper {

    UserDocument toDocument(User user);
    User toDomain(UserDocument userDocument);
}
