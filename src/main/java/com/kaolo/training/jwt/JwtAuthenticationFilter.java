package com.kaolo.training.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtre HTTP qui intercepte chaque requête pour vérifier le token JWT.
 * S'exécute une seule fois par requête grâce à OncePerRequestFilter.
 *
 * Processus :
 * 1. Récupère l'en-tête Authorization
 * 2. Extrait et valide le token JWT
 * 3. Charge l'utilisateur et met à jour le contexte de sécurité Spring
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Récupération de l'en-tête Authorization
        final String authHeader = request.getHeader("Authorization");
        String email = null;
        String jwtToken = null;

        // Le token JWT commence toujours par "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            // On extrait le token en supprimant les 7 premiers caractères ("Bearer ")
            jwtToken = authHeader.substring(7);
            try {
                email = jwtUtil.extraireEmail(jwtToken);
            } catch (Exception e) {
                // Token malformé ou expiré - on continue sans authentifier
                logger.warn("Impossible d'extraire l'email du token JWT : " + e.getMessage());
            }
        }

        // Si un email a été extrait et qu'il n'y a pas encore d'authentification active
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Chargement de l'utilisateur depuis la base de données
            UserDetails userDetails = userDetailsService.loadUserByUsername(email);

            // Validation du token
            if (jwtUtil.validerToken(jwtToken, userDetails)) {
                // Création du token d'authentification Spring Security
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );
                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                // Mise à jour du contexte de sécurité - l'utilisateur est maintenant authentifié
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // On passe la requête au filtre suivant dans la chaîne
        filterChain.doFilter(request, response);
    }
}
