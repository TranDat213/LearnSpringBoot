package com.nguyendat.myproject.mapper;

import com.nguyendat.myproject.dto.request.UserCreateRequest;
import com.nguyendat.myproject.dto.request.UserUpdateRequest;
import com.nguyendat.myproject.dto.response.UserResponse;
import com.nguyendat.myproject.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateRequest request);
    UserResponse toUUserResponse(User user);
    void userUpdate(@MappingTarget User user, UserUpdateRequest request);

}
