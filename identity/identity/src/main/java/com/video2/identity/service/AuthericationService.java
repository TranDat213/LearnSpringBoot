package com.video2.identity.service;

import com.video2.identity.dto.request.AutherticationRequest;
import com.video2.identity.exception.AppException;
import com.video2.identity.exception.ErrorCode;
import com.video2.identity.reponsitory.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthericationService {
    UserRepository userRepository;

    public boolean authericate(AutherticationRequest request){
        var user=userRepository.findByUserName(request.getUserName())
                .orElseThrow(()-> new AppException(ErrorCode.USER_NOT_EXISTED));
        PasswordEncoder passwordEncoder=new BCryptPasswordEncoder(10);
        return passwordEncoder.matches(request.getPassword(),user.getPassWord());
    }
}
