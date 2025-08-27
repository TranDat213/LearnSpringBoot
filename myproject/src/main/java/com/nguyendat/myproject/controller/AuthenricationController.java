package com.nguyendat.myproject.controller;

import com.nguyendat.myproject.dto.request.APIResponse;
import com.nguyendat.myproject.dto.request.AuthenticationRequest;
import com.nguyendat.myproject.dto.response.AuthenticationResponse;
import com.nguyendat.myproject.service.AuthenticationService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class AuthenricationController {
    AuthenticationService authenticationService;

    @PostMapping("/log-in")
    APIResponse<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request){
        boolean result=authenticationService.authericate(request);
        return APIResponse.<AuthenticationResponse>builder()
                .result(AuthenticationResponse.builder()
                        .authenicated(result)
                        .build())
                .build();
    }

}
