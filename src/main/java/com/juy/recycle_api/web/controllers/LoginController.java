package com.juy.recycle_api.web.controllers;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import com.juy.recycle_api.domain.AccountCredentials;
import com.juy.recycle_api.service.JwtService;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class LoginController {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public LoginController(JwtService jwtService, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @PostMapping("/login")
    public ResponseEntity<?> getToken(@RequestBody AccountCredentials credentials) {

        System.out.println("ajfjeifjsijfijs : " + credentials.user());
        UsernamePasswordAuthenticationToken creds = new UsernamePasswordAuthenticationToken(credentials.user(),
                credentials.password());
        Authentication auth = authenticationManager.authenticate(creds);

        // Extraer los roles del objeto Authentication
        List<String> roles = auth.getAuthorities().stream()
                                 .map(grantedAuthority -> grantedAuthority.getAuthority())
                                 .collect(Collectors.toList());

        // Generar token con el nombre de usuario y los roles
        String jwts = jwtService.getToken(auth.getName(), roles);

        System.out.println("ajfj22222222 : " + auth.getAuthorities());

        String rol = auth.getAuthorities().toString();
        rol = rol.substring(6, rol.length()-1);

        System.out.println("ajfj33333333 : " + rol);

        Map<String, Object> body = new HashMap<>();
        body.put("rol", rol);

        // Construir la respuesta con el token generado
        return ResponseEntity.ok()
                             .header(HttpHeaders.AUTHORIZATION, "Bearer" + jwts)
                             .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, "Authorization")
                             .body(body);
    }
}
