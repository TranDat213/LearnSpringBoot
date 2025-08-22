package com.video2.identity.mapper;

import com.video2.identity.dto.request.UserCreationRequest;
import com.video2.identity.dto.request.UserUpdateRequest;
import com.video2.identity.dto.response.UserResponse;
import com.video2.identity.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);


    UserResponse toUserresponse(User user);
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
