package com.sable.sable.security.service;

import com.sable.sable.model.User;
import com.sable.sable.repository.UserRepository;
import com.sable.sable.security.auth.AuthenticationRequest;
import com.sable.sable.security.auth.AuthenticationResponse;
import com.sable.sable.security.auth.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Service de gestion de l'authentification et de l'enregistrement des utilisateurs.
 * Utilise JWT pour la génération de tokens.
 */
@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /**
     * Enregistre un nouvel utilisateur dans le système.
     * Le mot de passe est encodé avant d'être sauvegardé.
     * Un token JWT est généré pour le nouvel utilisateur.
     * @param request Les informations d'enregistrement de l'utilisateur (nom d'utilisateur, mot de passe, rôles).
     * @return Une réponse d'authentification contenant le token JWT.
     */
    public AuthenticationResponse register(RegisterRequest request) {
        var user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(request.getRoles())
                .build();
        repository.save(user);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .accessToken(jwtToken)
                .build();
    }

    /**
     * Authentifie un utilisateur existant.
     * Vérifie les identifiants fournis et génère un token JWT si l'authentification est réussie.
     * @param request Les informations d'authentification de l'utilisateur (nom d'utilisateur, mot de passe).
     * @return Une réponse d'authentification contenant le token JWT.
     * @throws org.springframework.security.core.AuthenticationException si l'authentification échoue.
     */
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        var user = repository.findByUsername(request.getUsername())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .accessToken(jwtToken)
                .build();
    }
}