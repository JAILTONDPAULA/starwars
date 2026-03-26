package br.com.traumfabrik.starwars.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.traumfabrik.starwars.dto.LoginDTO;
import br.com.traumfabrik.starwars.dto.TokenDTO;
import br.com.traumfabrik.starwars.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    
    public final AuthenticationManager authenticationManager;
    public final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<TokenDTO> postMethodName(@RequestBody @Valid LoginDTO login) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login.email(), login.password())
        );
        String token = jwtService.generateToken(login.email());
        return ResponseEntity.ok(new TokenDTO(token));
    }
    

}
