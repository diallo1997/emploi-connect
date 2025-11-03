package sn.inw.gestioncv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import sn.inw.gestioncv.entities.ERole;
import sn.inw.gestioncv.entities.Role;
import sn.inw.gestioncv.entities.User;
import sn.inw.gestioncv.entities.request.LoginRequest;
import sn.inw.gestioncv.entities.request.SignupRequest;
import sn.inw.gestioncv.entities.response.MessageResponse;
import sn.inw.gestioncv.entities.response.UserInfoResponse;
import sn.inw.gestioncv.repository.RoleRepository;
import sn.inw.gestioncv.repository.UserRepository;
import sn.inw.gestioncv.security.UserDetailsImpl;
import sn.inw.gestioncv.security.jwt.JwtUtils;

import javax.validation.Valid;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
//@CrossOrigin(origins = "*", maxAge = 3600)
@CrossOrigin(origins = "http://localhost:8081", maxAge = 3600, allowCredentials = "true")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    UserRepository userRepository;
    @Autowired
    RoleRepository roleRepository;
    @Autowired
    PasswordEncoder encoder;
    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        // Set the authentication context
        SecurityContextHolder.getContext().setAuthentication(authentication);
        // Get user details from the authentication principal
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        // Generate an HttpOnly cookie for the JWT token
        ResponseCookie jwtCookie = jwtUtils.generateJwtCookie(userDetails);
        // Extract user roles from the UserDetails
        List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority()).collect(Collectors.toList());
        // Generate a JWT token
        // Return the user information along with the JWT cookie
        UserInfoResponse userInfoResponse = new UserInfoResponse(userDetails.getId(), userDetails.getUsername(), userDetails.getEmail(), roles);
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, jwtCookie.toString()).body(userInfoResponse);
    }


    @PostMapping("/signup")
    public ResponseEntity<?> register(@Valid @RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Erreur: le nom d'utilisateur est déjà pris!"));
        }
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Erreur: l'e-mail est déjà utilisé!"));
        }
        // Vérifiez que le rôle n'est pas vide
        Set<String> strRoles = signUpRequest.getRole();
        if (strRoles == null || strRoles.isEmpty()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Erreur: le rôle ne peut pas être vide!"));
        }
        // Vérifiez la validité des rôles
        for (String role : strRoles) {
            if (!isValidRole(role)) {
                return ResponseEntity.badRequest().body(new MessageResponse("Erreur: le rôle " + role + " est invalide."));
            }
        }
        // Create new user's account
        User user = new User(signUpRequest.getUsername(), signUpRequest.getEmail(), encoder.encode(signUpRequest.getPassword()));
        Set<Role> roles = new HashSet<>();

        strRoles.forEach(role -> {
            switch (role) {
                case "recruteur":
                    Role recruteurRole = roleRepository.findByName(ERole.ROLE_RECRUTEUR)
                            .orElseThrow(() -> new RuntimeException("Erreur: le rôle est introuvable."));
                    roles.add(recruteurRole);
                    break;
                case "candidat":
                    Role candidatRole = roleRepository.findByName(ERole.ROLE_CANDIDAT)
                            .orElseThrow(() -> new RuntimeException("Erreur: le rôle est introuvable."));
                    roles.add(candidatRole);
                    break;
                case "admin":
                    Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                            .orElseThrow(() -> new RuntimeException("Erreur: le rôle est introuvable."));
                    roles.add(adminRole);
                    break;
            }
        });

        user.setRoles(roles);
        userRepository.save(user);
        return ResponseEntity.ok(new MessageResponse("Utilisateur enregistré avec succès!"));
    }

    private boolean isValidRole(String role) {
        return role.equals("recruteur") || role.equals("candidat") || role.equals("admin");
    }


    @PostMapping("/signout")
    public ResponseEntity<?> logoutUser() {
        ResponseCookie cookie = jwtUtils.getCleanJwtCookie();
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(new MessageResponse("Vous avez été déconnecté !"));
    }

    @GetMapping("/user/roles")
    public ResponseEntity<List<String>> getUserRoles() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetailsImpl) {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            List<String> roles = userDetails.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(roles);
        } else {
            // Handle the case when the user is not authenticated or the principal is not a UserDetailsImpl
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Collections.emptyList());
        }
    }
}