package ru.gb.springdemo.api;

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
import ru.gb.springdemo.model.Issue;
import ru.gb.springdemo.model.Reader;
import ru.gb.springdemo.repository.ReaderRepository;
import ru.gb.springdemo.service.IssuerService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reader")
@Tag(name = "Reader Controller", description = "Operations with readers")
public class ReaderController {

    private final ReaderRepository readerRepository;
    private final IssuerService issuerService;

    public ReaderController(ReaderRepository readerRepository, IssuerService issuerService) {
        this.readerRepository = readerRepository;
        this.issuerService = issuerService;
    }

    @Operation(summary = "Get reader by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reader found",
                    content = @Content(schema = @Schema(implementation = Reader.class))),
            @ApiResponse(responseCode = "404", description = "Reader not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Reader> getReader(@Parameter(description = "ID of the reader") @PathVariable long id) {
        Optional<Reader> reader = readerRepository.findById(id);
        if (reader.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reader.get());
    }

    @Operation(summary = "Delete reader by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reader deleted"),
            @ApiResponse(responseCode = "404", description = "Reader not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReader(@Parameter(description = "ID of the reader") @PathVariable long id) {
        if (!readerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        readerRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Create a new reader")
    @ApiResponse(responseCode = "201", description = "Reader created",
            content = @Content(schema = @Schema(implementation = Reader.class)))
    @PostMapping
    public ResponseEntity<Reader> createReader(@RequestBody ReaderRequest request) {
        Reader reader = new Reader(request.getName());
        readerRepository.save(reader);
        return ResponseEntity.status(HttpStatus.CREATED).body(reader);
    }

    @Operation(summary = "Get all issues for a reader")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Issues found",
                    content = @Content(schema = @Schema(implementation = Issue.class))),
            @ApiResponse(responseCode = "404", description = "Reader not found")
    })
    @GetMapping("/{id}/issue")
    public ResponseEntity<List<Issue>> getReaderIssues(@Parameter(description = "ID of the reader") @PathVariable long id) {
        if (!readerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        List<Issue> issues = issuerService.getIssuesByReaderId(id);
        return ResponseEntity.ok(issues);
    }
}

class ReaderRequest {
    @Schema(description = "Name of the reader", example = "Иван Иванов")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}