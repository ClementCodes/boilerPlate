package com.sable.sable.auth.domain.port.in;

import com.sable.sable.auth.adapter.in.web.dto.AuthenticationRequest;
import com.sable.sable.auth.adapter.in.web.dto.AuthenticationResponse;
import com.sable.sable.auth.adapter.in.web.dto.RegisterRequest;

public interface AuthUseCase {
    AuthenticationResponse register(RegisterRequest request);
    AuthenticationResponse authenticate(AuthenticationRequest request);
}
