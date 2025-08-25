package ru.gb.springdemo.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Tag(name = "User Controller", description = "User management operations")
public class UserController {

    @Operation(summary = "Create user")
    @ApiResponse(responseCode = "201", description = "User created", content = @Content(schema = @Schema(implementation = User.class)))
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @Operation(summary = "Get user by ID")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "User found", content = @Content(schema = @Schema(implementation = User.class))), @ApiResponse(responseCode = "404", description = "User not found")})
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@Parameter(description = "User ID") @PathVariable Long id) {
        return ResponseEntity.ok(new User());
    }

    @Operation(summary = "Update user")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "User updated", content = @Content(schema = @Schema(implementation = User.class))), @ApiResponse(responseCode = "404", description = "User not found")})
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@Parameter(description = "User ID") @PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(user);
    }

    @Operation(summary = "Delete user")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "User deleted"), @ApiResponse(responseCode = "404", description = "User not found")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@Parameter(description = "User ID") @PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}

class User {
    @Schema(description = "User ID", example = "5")
    private Long id;

    @Schema(description = "User name", example = "FirstUser")
    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}