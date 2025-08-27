package com.nguyendat.myproject.service;

import com.nguyendat.myproject.dto.request.AuthenticationRequest;
import com.nguyendat.myproject.exception.AppException;
import com.nguyendat.myproject.exception.ErrorCode;
import com.nguyendat.myproject.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)

public class AuthenticationService {
    UserRepository userRepository;

    public boolean authericate(AuthenticationRequest request){
        var user=userRepository.findByUserName(request.getUsername())
                .orElseThrow(()-> new AppException(ErrorCode.USER_NOT_EXISTED));
        PasswordEncoder passwordEncoder=new BCryptPasswordEncoder(10);
        return passwordEncoder.matches(request.getPassword(), user.getPassWord());
    }
}
