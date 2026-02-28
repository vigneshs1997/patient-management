package org.pm.stack.authservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.pm.stack.authservice.dto.LoginRequestDTO;
import org.pm.stack.authservice.dto.LoginResponseDTO;
import org.pm.stack.authservice.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService = authService;
    }
    @Operation(summary = "Generate token on user login") //for Swagger Documentation
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
      /*Spring converts RequestBody to LoginRequestDTO with the help of @RequestBody*/

        //Optional = Empty or String (converts tokenOptional Object to String)
        Optional<String> tokenOptional = authService.authenticate(loginRequestDTO);

        if(tokenOptional.isEmpty()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String token = tokenOptional.get(); //Get the Sting mentioned by generic, from the tokenOptional Object
        return ResponseEntity.ok(new LoginResponseDTO(token));//OK - returns 200 status code
    }
    @Operation(summary = "Validate Token")
    @GetMapping("/validate")
    public ResponseEntity<Void> validateToken(@RequestHeader("Authorization") String authHeader){
      // Authorization: (Bearer <token>)
        if(authHeader == null || !authHeader.startsWith("Bearer ")){ //Bearer means whoever has token autorized
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
               //The shorthand operator called Ternary used
        return authService.validateToken(authHeader.substring(7))//After (Bearer )
                ? ResponseEntity.ok().build()
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
