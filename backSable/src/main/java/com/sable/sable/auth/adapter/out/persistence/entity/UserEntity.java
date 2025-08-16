package com.sable.sable.auth.adapter.out.persistence.entity;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Représente un utilisateur dans le système d'authentification.
 * Implémente {@link UserDetails} pour l'intégration avec Spring Security.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "_user")
public class UserEntity implements UserDetails {

    /**
     * L'identifiant unique de l'utilisateur.
     */
    @Id
    @GeneratedValue
    private Long id;
    /**
     * Le nom d'utilisateur (login) de l'utilisateur.
     */
    private String username;
    /**
     * Le mot de passe haché de l'utilisateur.
     */
    private String password;

    /**
     * La liste des rôles (autorisations) de l'utilisateur.
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @Builder.Default
    private List<String> roles = new java.util.ArrayList<>();

    /**
     * Retourne les autorités (rôles) accordées à l'utilisateur.
     * 
     * @return Une collection de GrantedAuthority représentant les rôles de
     *         l'utilisateur.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
    }

    /**
     * Retourne le mot de passe utilisé pour authentifier l'utilisateur.
     * 
     * @return Le mot de passe de l'utilisateur.
     */
    @Override
    public String getPassword() {
        return password;
    }

    /**
     * Retourne le nom d'utilisateur utilisé pour authentifier l'utilisateur.
     * 
     * @return Le nom d'utilisateur de l'utilisateur.
     */
    @Override
    public String getUsername() {
        return username;
    }

    /**
     * Indique si le compte de l'utilisateur a expiré.
     * 
     * @return true si le compte est valide (non expiré), false sinon.
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Indique si le compte de l'utilisateur est verrouillé.
     * 
     * @return true si le compte n'est pas verrouillé, false sinon.
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * Indique si les identifiants de l'utilisateur (mot de passe) ont expiré.
     * 
     * @return true si les identifiants sont valides (non expirés), false sinon.
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Indique si l'utilisateur est activé ou désactivé.
     * 
     * @return true si l'utilisateur est activé, false sinon.
     */
    @Override
    public boolean isEnabled() {
        return true;
    }
}