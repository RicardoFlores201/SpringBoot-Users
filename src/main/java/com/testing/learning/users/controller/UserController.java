package com.testing.learning.users.controller;

import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.service.UserService;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*Esta clase es un controlador REST y sus funciones devuelven datos en JSON
    Es una combinación entre @Controller -> Esta clase recibe peticiones web
    y @Response Body -> Indica que lo que se devuelva va directo al body de la respuesta
 */
@RestController

//RequestMapping define una ruta base para el controlador -> Cualquier método dentro de la clase va a partir de la ruta
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> findAll(@RequestParam(required = false) String country) {
        if (country != null && !country.isBlank()) {
            List<UserDTO> users = userService.findAllByCountry(country);
            return ResponseEntity.ok(users);
        }

        List<UserDTO> users = userService.findAll();
        return ResponseEntity.ok(users);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> findById(@PathVariable(required = true) @Size(min=36, max=36) String id){
        UserDTO userDTO = userService.findById(id);
        return ResponseEntity.ok(userDTO);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserDTO> findByUsername(@PathVariable String username){
        return ResponseEntity.ok(userService.findByUsername(username));
    }

}
