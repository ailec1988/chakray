package com.example.demo.controller;
import com.example.demo.service.AuthService;
import com.example.demo.dto.LoginRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "API para login de usuarios")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

   @Operation(
        summary = "Login",
        description = "Hace login de un usuario usando username (taxId) y password.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Login realizado exitosamente",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = String.class)
                )
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Credenciales inválidas"
            )
        }
    )
    @PostMapping("/login")
      public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        boolean success = authService.login(request.getUsername(), request.getPassword());
        if(success) {
            return ResponseEntity
                    .ok("Login realizado exitosamente"); // 200
        } else {
            return ResponseEntity
                    .status(401)
                    .body("Credenciales inválidas"); // 401
        }
    }    
}
