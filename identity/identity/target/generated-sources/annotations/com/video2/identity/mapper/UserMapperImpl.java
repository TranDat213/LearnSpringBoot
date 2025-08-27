package com.video2.identity.mapper;

import com.video2.identity.dto.request.UserCreationRequest;
import com.video2.identity.dto.request.UserUpdateRequest;
import com.video2.identity.dto.response.UserResponse;
import com.video2.identity.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-23T21:45:53+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toUser(UserCreationRequest request) {
        if ( request == null ) {
            return null;
        }

        User user = new User();

        user.setUserName( request.getUserName() );
        user.setPassWord( request.getPassWord() );
        user.setFirstName( request.getFirstName() );
        user.setLastName( request.getLastName() );
        user.setDate( request.getDate() );

        return user;
    }

    @Override
    public UserResponse toUserresponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponse.UserResponseBuilder userResponse = UserResponse.builder();

        userResponse.id( user.getId() );
        userResponse.userName( user.getUserName() );
        userResponse.passWord( user.getPassWord() );
        userResponse.firstName( user.getFirstName() );
        userResponse.lastName( user.getLastName() );
        userResponse.date( user.getDate() );

        return userResponse.build();
    }

    @Override
    public void updateUser(User user, UserUpdateRequest request) {
        if ( request == null ) {
            return;
        }

        user.setPassWord( request.getPassWord() );
        user.setFirstName( request.getFirstName() );
        user.setLastName( request.getLastName() );
        user.setDate( request.getDate() );
    }
}
