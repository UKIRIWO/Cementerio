package com.agg.cementerio.controllers;

import com.agg.cementerio.dto.LoginRequest;
import com.agg.cementerio.dto.RegisterClienteDTO;
import com.agg.cementerio.dto.RegisterGestorDTO;
import com.agg.cementerio.dto.TokenResponse;
import com.agg.cementerio.entities.Cliente;
import com.agg.cementerio.entities.Gestor;
import com.agg.cementerio.entities.User;
import com.agg.cementerio.services.JwtService;
import com.agg.cementerio.services.RegistrationService;
import com.agg.cementerio.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RegistrationService registrationService;

    public AuthController(UserService userService, AuthenticationManager authenticationManager, JwtService jwtService,
            RegistrationService registrationService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.registrationService = registrationService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody @Valid User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(user));
    }

    @PostMapping("/register/cliente")
    public ResponseEntity<Cliente> registerCliente(@RequestBody RegisterClienteDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registrationService.registrarCliente(dto));
    }

    @PostMapping("/register/gestor")
    public ResponseEntity<Gestor> registerGestor(@RequestBody RegisterGestorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registrationService.registrarGestor(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()));

            User user = (User) authentication.getPrincipal();
            String token = jwtService.generateToken(user);

            return ResponseEntity.ok(
                    new TokenResponse(
                            token,
                            user.getUsername(),
                            user.getRol().getNombre()));

        } catch (BadCredentialsException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciales incorrectas");
        }
    }
}
