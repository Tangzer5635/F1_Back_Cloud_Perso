package net.ent.etnc.formule1.controllers;

import jakarta.validation.Valid;
import net.ent.etnc.formule1.dto.LoginRequest;
import net.ent.etnc.formule1.dto.LoginResponse;
import net.ent.etnc.formule1.dto.UtilisateurResponse;
import net.ent.etnc.formule1.models.Utilisateur;
import net.ent.etnc.formule1.services.JwtService;
import net.ent.etnc.formule1.services.UtilisateurService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UtilisateurService utilisateurService;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager authenticationManager,
            UtilisateurService utilisateurService,
            JwtService jwtService
    ) {
        this.authenticationManager = authenticationManager;
        this.utilisateurService = utilisateurService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        // Lève BadCredentialsException si le couple est faux :
        // le GlobalExceptionHandler la traduit en 401.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        Utilisateur utilisateur = utilisateurService.parUsername(request.username());

        String role = utilisateur.getRole().name();

        return new LoginResponse(
                jwtService.generateToken(utilisateur.getUsername(), role),
                utilisateur.getUsername(),
                role,
                jwtService.expirationDepuisMaintenant()
        );
    }

    /** Permet au front de vérifier qu'un jeton stocké est toujours valide. */
    @GetMapping("/moi")
    public UtilisateurResponse moi(Authentication authentication) {

        Utilisateur utilisateur = utilisateurService.parUsername(authentication.getName());

        return new UtilisateurResponse(
                utilisateur.getUsername(),
                utilisateur.getRole().name()
        );
    }
}
