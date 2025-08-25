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

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/note")
@Tag(name = "Note Controller", description = "Note management operations")
public class NoteController {

    @Operation(summary = "Get note by ID")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Note found", content = @Content(schema = @Schema(implementation = Note.class))), @ApiResponse(responseCode = "404", description = "Note not found")})
    @GetMapping("/{id}")
    public ResponseEntity<Note> getNote(@Parameter(description = "Note ID") @PathVariable Long id) {
        return ResponseEntity.ok(new Note());
    }

    @Operation(summary = "Get all notes with pagination")
    @ApiResponse(responseCode = "200", description = "Notes retrieved", content = @Content(schema = @Schema(implementation = NoteListResponse.class)))
    @GetMapping
    public ResponseEntity<NoteListResponse> getNotes(@Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page, @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(new NoteListResponse());
    }

    @Operation(summary = "Create note")
    @ApiResponse(responseCode = "201", description = "Note created", content = @Content(schema = @Schema(implementation = Note.class)))
    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note) {
        return ResponseEntity.status(HttpStatus.CREATED).body(note);
    }

    @Operation(summary = "Update note")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Note updated", content = @Content(schema = @Schema(implementation = Note.class))), @ApiResponse(responseCode = "404", description = "Note not found")})
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@Parameter(description = "Note ID") @PathVariable Long id, @RequestBody Note note) {
        return ResponseEntity.ok(note);
    }

    @Operation(summary = "Delete note")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Note deleted"), @ApiResponse(responseCode = "404", description = "Note not found")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@Parameter(description = "Note ID") @PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Get notes by tag")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Notes found", content = @Content(schema = @Schema(implementation = NoteListResponse.class))), @ApiResponse(responseCode = "204", description = "No notes found for this tag"), @ApiResponse(responseCode = "404", description = "Tag not found")})
    @GetMapping(params = "tag")
    public ResponseEntity<NoteListResponse> getNotesByTag(@Parameter(description = "Tag ID") @RequestParam Long tag) {
        return ResponseEntity.ok(new NoteListResponse());
    }

    @Operation(summary = "Add tag to note")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Tag added to note"), @ApiResponse(responseCode = "404", description = "Note or tag not found")})
    @PutMapping("/{noteId}/tag/{tagId}")
    public ResponseEntity<Void> addTagToNote(@Parameter(description = "Note ID") @PathVariable Long noteId, @Parameter(description = "Tag ID") @PathVariable Long tagId) {
        return ResponseEntity.ok().build();
    }
}

class Note {
    @Schema(description = "Note ID", example = "1")
    private Long id;

    @Schema(description = "Note title", example = "first")
    private String title;

    @Schema(description = "Note content", example = "content of note")
    private String content;

    @Schema(description = "Creation date", example = "2024-01-25T14:54:00")
    private LocalDateTime createdAt;

    @Schema(description = "Deletion date", example = "2023-02-15T14:33:00")
    private LocalDateTime deletedAt;

    @Schema(description = "User ID", example = "3")
    private Long userId;

    @Schema(description = "List of tags", example = "[\"f\", \"important\", \"draft\"]")
    private List<String> tags;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}

class NoteListResponse {
    @Schema(description = "List of notes")
    private List<NotePreview> notes;

    @Schema(description = "Paging information")
    private Paging paging;

    public List<NotePreview> getNotes() {
        return notes;
    }

    public void setNotes(List<NotePreview> notes) {
        this.notes = notes;
    }

    public Paging getPaging() {
        return paging;
    }

    public void setPaging(Paging paging) {
        this.paging = paging;
    }
}

class NotePreview {
    @Schema(description = "Note ID", example = "1")
    private Long id;

    @Schema(description = "Note title", example = "first")
    private String title;

    @Schema(description = "Creation date", example = "2024-01-25T14:54:00")
    private LocalDateTime createdAt;

    @Schema(description = "List of tag IDs", example = "[1, 3, 4]")
    private List<Long> tags;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<Long> getTags() {
        return tags;
    }

    public void setTags(List<Long> tags) {
        this.tags = tags;
    }
}

class Paging {
    @Schema(description = "Current page number", example = "0")
    private int page;

    @Schema(description = "Page size", example = "5")
    private int size;

    @Schema(description = "Total number of items", example = "120")
    private long total;

    @Schema(description = "Total number of pages", example = "3")
    private int totalPages;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}