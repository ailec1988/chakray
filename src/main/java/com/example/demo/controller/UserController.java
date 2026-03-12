package com.example.demo.controller;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
@Tag(name = "Users", description = "API para gerenciar usuarios")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // -----------------------
    // GET /users
    // -----------------------
    @Operation(
        summary = "Listar usuarios",
        description = "Retorna todos los usuários. Si 'filter' esta presente, devuelve apenas usuarios filtrados. Puede ser ordenado por cualquier atributo via 'sortedBy'.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Lista de usuarios obtenida exitosamente",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = User.class)
                )
            )
        }
    )
    @GetMapping
    public ResponseEntity<List<User>> getUsers(
            @RequestParam(required = false) String filter,
            @RequestParam(required = false) String sortedBy) {
                try {
                     List<User> users;
                    if (filter != null) {
                        users = userService.getFilteredUsers(filter);
                    } else {
                        users = userService.getUsers(sortedBy);
                    }
                    return ResponseEntity.ok(users); // 200                        
                    } catch (Exception e) {
                        return ResponseEntity.status(400).body(null); // 400
                    }
       
    }

    // -----------------------
    // POST /users
    // -----------------------
    @Operation(
        summary = "Crear usuario",
        description = "Crea un nuevo usuario.",
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Usuario creado exitosamente",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = User.class)
                )
            )
        }
    )
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        try{
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(201).body(createdUser); // 201
        }
        catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    // -----------------------
    // PATCH /users/{id}
    // -----------------------
    @Operation(
        summary = "Actualizar usuario",
        description = "Actualiza atributos de un usuario específico por ID.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Usuario actualizado exitosamente",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = User.class)
                )
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Usuario no encontrado"
            )
        }
    )
    @PatchMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable String id,
            @RequestBody User updatedUser) {
        User user = userService.updateUser(id, updatedUser);
        if (user != null) {
            return ResponseEntity.ok(user); // 200
        } else {
            return ResponseEntity.notFound().build(); // 404
        }
    }

    // -----------------------
    // DELETE /users/{id}
    // -----------------------
    @Operation(
        summary = "Eliminar usuario",
        description = "Elimina un usuario por ID.",
        responses = {
            @ApiResponse(
                responseCode = "204",
                description = "Usuario eliminado exitosamente"
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Usuario no encontrado"
            )
        }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        boolean removed = userService.deleteUser(id);
        if (removed) {
            return ResponseEntity.noContent().build(); // 204
        } else {
            return ResponseEntity.notFound().build(); // 404
        }
    }
}
