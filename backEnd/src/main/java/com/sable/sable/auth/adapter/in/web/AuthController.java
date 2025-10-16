package com.sable.sable.auth.adapter.in.web;

import com.sable.sable.auth.domain.port.in.AuthUseCase;
import com.sable.sable.auth.adapter.in.web.dto.AuthenticationRequest;
import com.sable.sable.auth.adapter.in.web.dto.AuthenticationResponse;
import com.sable.sable.auth.adapter.in.web.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthUseCase authUseCase;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok(authUseCase.register(request));
    }
    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @RequestBody AuthenticationRequest request
    ) {
        return ResponseEntity.ok(authUseCase.authenticate(request));
    }
}
