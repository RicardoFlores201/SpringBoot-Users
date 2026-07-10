package com.testing.learning.users.controller;

import com.testing.learning.users.dto.ErrorResponseDTO;
import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.dto.UserRequestDTO;
import com.testing.learning.users.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "Operaciones para administrar usuarios")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Listar usuarios", description = "Obtiene todos los usuarios. Permite filtrar opcionalmente por país y followers.")
    public ResponseEntity<List<UserDTO>> findAll(@RequestParam(required = false) String country, @RequestParam(required = false) Integer followers) {
        return ResponseEntity.ok(userService.findAll(country, followers));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuario por Id", description = "Obtiene un usuario específico usando identificador UUID.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuario encontrado",
                    content = @Content(schema = @Schema(implementation = UserDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Solicitud inválida",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Usuario no encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    public ResponseEntity<UserDTO> findById(@PathVariable @Size(min=36, max=36) String id){
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "Buscar usuario por Username", description = "Obtiene un usuario usando su Username.")
    public ResponseEntity<UserDTO> findByUsername(@PathVariable String username){
        return ResponseEntity.ok(userService.findByUsername(username));
    }

    @PostMapping
    @Operation(summary = "Crear usuario", description = "Crea un usuario nuevo. El backend genera automáticamente el UUID y LastConnection.")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO){
        UserDTO userCreated = userService.createUser(userRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(userCreated);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar usuario completo", description = "Actualiza completamente los datos editables de un usuario existente.")
    public ResponseEntity<UserDTO> updateUser(@Valid @RequestBody UserRequestDTO userRequestDTO, @PathVariable String id){
        UserDTO userUpdated = userService.updateUser(userRequestDTO, id);
        return ResponseEntity.ok(userUpdated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario", description = "Elimina un usuario existente por id.")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
