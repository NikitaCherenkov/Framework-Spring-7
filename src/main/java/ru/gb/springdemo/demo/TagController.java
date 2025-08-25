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
@RequestMapping("/tag")
@Tag(name = "Tag Controller", description = "Tag management operations")
public class TagController {

    @Operation(summary = "Create tag")
    @ApiResponse(responseCode = "201", description = "Tag created", content = @Content(schema = @Schema(implementation = TagModel.class)))
    @PostMapping
    public ResponseEntity<TagModel> createTag(@RequestBody TagModel tag) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tag);
    }

    @Operation(summary = "Get tag by ID")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Tag found", content = @Content(schema = @Schema(implementation = TagModel.class))), @ApiResponse(responseCode = "404", description = "Tag not found")})
    @GetMapping("/{id}")
    public ResponseEntity<TagModel> getTag(@Parameter(description = "Tag ID") @PathVariable Long id) {
        return ResponseEntity.ok(new TagModel());
    }

    @Operation(summary = "Update tag")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Tag updated", content = @Content(schema = @Schema(implementation = TagModel.class))), @ApiResponse(responseCode = "404", description = "Tag not found")})
    @PutMapping("/{id}")
    public ResponseEntity<TagModel> updateTag(@Parameter(description = "Tag ID") @PathVariable Long id, @RequestBody TagModel tag) {
        return ResponseEntity.ok(tag);
    }

    @Operation(summary = "Delete tag")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Tag deleted"), @ApiResponse(responseCode = "404", description = "Tag not found")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@Parameter(description = "Tag ID") @PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}

class TagModel {
    @Schema(description = "Tag title", example = "important")
    private String title;

    @Schema(description = "Tag color", example = "#FFAAEF")
    private String color;

    @Schema(description = "Tag description", example = "description")
    private String description;

    @Schema(description = "User ID", example = "3")
    private Long userId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}