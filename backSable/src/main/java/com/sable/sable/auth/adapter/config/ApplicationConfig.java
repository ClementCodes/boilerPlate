package com.sable.sable.auth.adapter.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.sable.sable.auth.adapter.out.persistence.repository.UserJpaRepository;
import com.sable.sable.auth.application.JwtService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Classe centrale de configuration pour Spring Security.
 * <p>
 * Cette classe établit la chaîne de filtres de sécurité, configure
 * l'authentification
 * (basée sur JWT), la gestion des utilisateurs via JPA, le hachage des mots de
 * passe
 * et les politiques de Cross-Origin Resource Sharing (CORS).
 * L'annotation {@link EnableWebSecurity} active le support de la sécurité web
 * de Spring.
 * </p>
 *
 * @author [Votre Nom ou Nom de l'équipe]
 * @version 1.0
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@Slf4j
public class ApplicationConfig {

 private final UserJpaRepository userJpaRepository;

 /**
  * Définit le bean {@link UserDetailsService}, le pont entre Spring Security et
  * la source de données des utilisateurs.
  * <p>
  * Lors d'une tentative de connexion, Spring Security utilise cette
  * implémentation pour charger les
  * détails de l'utilisateur (nom d'utilisateur, mot de passe, rôles) par son nom
  * d'utilisateur.
  * C'est ici que l'on connecte notre {@link UserJpaRepository} au mécanisme
  * d'authentification.
  * </p>
  *
  * @return Une implémentation de {@code UserDetailsService} qui recherche un
  *         utilisateur dans la base de données.
  * @throws UsernameNotFoundException si l'utilisateur n'est pas trouvé,
  *                                   conformément au contrat de l'interface.
  */
 @Bean
 public UserDetailsService userDetailsService() {
  return username -> {
   log.debug("Chargement de l'utilisateur : {}", username);
   return userJpaRepository.findByUsername(username)
     .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + username));
  };
 }

 /**
  * Crée le {@link AuthenticationProvider}, le composant responsable de la
  * logique de vérification des identifiants.
  * <p>
  * Nous utilisons {@link DaoAuthenticationProvider}, l'implémentation standard
  * de Spring Security.
  * Il orchestre la validation en :
  * 1. Utilisant le {@code UserDetailsService} pour récupérer l'utilisateur
  * correspondant au nom d'utilisateur fourni.
  * 2. Utilisant le {@code PasswordEncoder} pour comparer de manière sécurisée le
  * mot de passe fourni avec celui stocké.
  * </p>
  *
  * @param userDetailsService Le service pour charger les données de
  *                           l'utilisateur.
  * @param passwordEncoder    L'encodeur pour vérifier les mots de passe.
  * @return L'{@code AuthenticationProvider} configuré pour l'application.
  */
 @Bean
 public AuthenticationProvider authenticationProvider(
   UserDetailsService userDetailsService,
   PasswordEncoder passwordEncoder) {
  DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
  authProvider.setPasswordEncoder(passwordEncoder);
  return authProvider;
 }

 /**
  * Expose l'{@link AuthenticationManager} de Spring Security en tant que bean.
  * <p>
  * Cet objet est le coordinateur principal pour l'authentification. Il reçoit un
  * {@code AuthenticationToken}
  * (par exemple, avec un nom d'utilisateur et un mot de passe) et le délègue à
  * l'{@code AuthenticationProvider}
  * approprié pour traitement. Ce bean sera typiquement injecté dans notre
  * contrôleur d'authentification
  * pour gérer les requêtes de connexion.
  * </p>
  *
  * @param config L'objet de configuration d'authentification de Spring.
  * @return L'{@code AuthenticationManager} configuré.
  * @throws Exception si une erreur survient lors de la récupération du manager.
  */
 @Bean
 public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
  return config.getAuthenticationManager();
 }

 /**
  * Définit le {@link PasswordEncoder} à utiliser dans l'application pour le
  * hachage des mots de passe.
  * <p>
  * BCrypt est un choix standard et robuste car il est adaptatif (sa complexité
  * peut être augmentée
  * avec la puissance de calcul) et il intègre un "salt" unique pour chaque
  * hachage,
  * protégeant contre les attaques par tables arc-en-ciel.
  * Une force de 12 est un bon équilibre actuel entre sécurité et performance.
  * </p>
  *
  * @return Un bean {@code BCryptPasswordEncoder} avec une force de 12.
  */
 @Bean
 public PasswordEncoder passwordEncoder() {
  return new BCryptPasswordEncoder(12); // Force de chiffrement augmentée
 }

 /**
  * Crée le bean pour notre filtre personnalisé d'authentification JWT,
  * {@link JwtAuthenticationFilter}.
  * <p>
  * Ce filtre s'exécute une fois par requête. Son rôle est d'inspecter l'en-tête
  * {@code Authorization}
  * pour y trouver un token JWT. S'il trouve un token valide, il authentifie
  * l'utilisateur
  * dans le {@code SecurityContextHolder}, permettant ainsi l'accès aux
  * ressources sécurisées
  * pour la durée de la requête.
  * </p>
  *
  * @param jwtService Le service de gestion des tokens JWT.
  * @return Le filtre JWT configuré.
  */
 @Bean
 public JwtAuthenticationFilter jwtAuthFilter(JwtService jwtService) {
  return new JwtAuthenticationFilter(jwtService, userDetailsService());
 }

 /**
  * Configure la chaîne de filtres de sécurité ({@link SecurityFilterChain}) qui
  * définit les règles de protection pour les requêtes HTTP.
  * <p>
  * C'est le cœur de la configuration de sécurité web. L'ordre des configurations
  * est important.
  * On y définit quelles routes sont publiques, lesquelles sont protégées,
  * comment la session est gérée,
  * et quels filtres personnalisés sont appliqués.
  * </p>
  *
  * @param http                   L'objet principal de configuration de sécurité
  *                               HTTP.
  * @param jwtAuthFilter          Notre filtre personnalisé pour la validation
  *                               des tokens JWT.
  * @param authenticationProvider Le fournisseur d'authentification configuré.
  * @return La {@code SecurityFilterChain} construite.
  * @throws Exception en cas d'erreur de configuration.
  */
 @Bean
 public SecurityFilterChain filterChain(HttpSecurity http,
   JwtAuthenticationFilter jwtAuthFilter,
   AuthenticationProvider authenticationProvider) throws Exception {
  return http
    .csrf(AbstractHttpConfigurer::disable)
    .cors(withDefaults())
    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
    .authenticationProvider(authenticationProvider) // ✅ CORRECT - utilise le paramètre injecté
    .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
    .authorizeHttpRequests(auth -> auth
      .requestMatchers("/api/v1/auth/**").permitAll() // Votre pattern d'origine
      .requestMatchers("/actuator/health").permitAll()
      .anyRequest().authenticated())
    .exceptionHandling(ex -> ex
      .authenticationEntryPoint(new JwtAuthenticationEntryPoint())
      .accessDeniedHandler(new JwtAccessDeniedHandler()))
    .build();
 }

 /**
  * Définit la configuration CORS (Cross-Origin Resource Sharing) pour
  * l'application.
  * <p>
  * Cette configuration est cruciale pour permettre à une application front-end
  * (ex: Angular, React)
  * hébergée sur une origine différente (ex: http://localhost:4200) de
  * communiquer avec cette API
  * backend (ex: http://localhost:8080). Sans cela, les navigateurs bloqueraient
  * les requêtes
  * pour des raisons de sécurité (Same-Origin Policy).
  * </p>
  *
  * @return La source de configuration CORS.
  */
 @Bean
 public CorsConfigurationSource corsConfigurationSource() {
  CorsConfiguration configuration = new CorsConfiguration();
  configuration.setAllowedOrigins(Arrays.asList("http://localhost:4200")); // Votre frontend Angular
  configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
  configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
  configuration.setAllowCredentials(true);

  UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
  source.registerCorsConfiguration("/**", configuration);
  return source;
 }
}
