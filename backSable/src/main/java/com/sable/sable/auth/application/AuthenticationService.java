package com.sable.sable.auth.application;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sable.sable.auth.adapter.in.web.dto.AuthenticationRequest;
import com.sable.sable.auth.adapter.in.web.dto.AuthenticationResponse;
import com.sable.sable.auth.adapter.in.web.dto.RegisterRequest;
import com.sable.sable.auth.domain.model.User;
import com.sable.sable.auth.domain.port.in.AuthUseCase;
import com.sable.sable.auth.domain.port.out.UserRepositoryPort;

import lombok.RequiredArgsConstructor;

/**
 * Service de gestion de l'authentification et de l'enregistrement des
 * utilisateurs.
 * Utilise JWT pour la génération de tokens.
 */
@Service
@RequiredArgsConstructor
public class AuthenticationService implements AuthUseCase {
        private final UserRepositoryPort userRepositoryPort;
        private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;
        private final AuthenticationManager authenticationManager;

        /**
         * Enregistre un nouvel utilisateur dans le système.
         * Le mot de passe est encodé avant d'être sauvegardé.
         * Un token JWT est généré pour le nouvel utilisateur.
         * 
         * @param request Les informations d'enregistrement de l'utilisateur (nom
         *                d'utilisateur, mot de passe, rôles).
         * @return Une réponse d'authentification contenant le token JWT.
         */
        @Override
        public AuthenticationResponse register(RegisterRequest request) {
                var user = User.builder()
                                .username(request.getUsername())
                                .password(passwordEncoder.encode(request.getPassword()))
                                .roles(request.getRoles())
                                .build();
                userRepositoryPort.save(user);
                var jwtToken = jwtService.generateToken(user);
                return AuthenticationResponse.builder()
                                .accessToken(jwtToken)
                                .build();
        }

        /**
         * Authentifie un utilisateur existant.
         * Vérifie les identifiants fournis et génère un token JWT si l'authentification
         * est réussie.
         * 
         * @param request Les informations d'authentification de l'utilisateur (nom
         *                d'utilisateur, mot de passe).
         * @return Une réponse d'authentification contenant le token JWT.
         * @throws org.springframework.security.core.AuthenticationException si
         *                                                                   l'authentification
         *                                                                   échoue.
         */
        @Override
        public AuthenticationResponse authenticate(AuthenticationRequest request) {
                authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                                request.getUsername(),
                                                request.getPassword()));
                var user = userRepositoryPort.findByUsername(request.getUsername())
                                .orElseThrow();
                var jwtToken = jwtService.generateToken(user);
                return AuthenticationResponse.builder()
                                .accessToken(jwtToken)
                                .build();
        }
}