package ru.gb.springdemo.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gb.springdemo.model.Issue;
import ru.gb.springdemo.service.IssuerService;

import java.util.NoSuchElementException;

@RestController
@RequestMapping("/issue")
@Tag(name = "Issue Controller", description = "Operations with book issues")
public class IssuerController {

    private static final Logger log = LoggerFactory.getLogger(IssuerController.class);
    private final IssuerService service;

    public IssuerController(IssuerService service) {
        this.service = service;
    }

    @Operation(summary = "Get issue by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Issue found",
                    content = @Content(schema = @Schema(implementation = Issue.class))),
            @ApiResponse(responseCode = "404", description = "Issue not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssue(@Parameter(description = "ID of the issue") @PathVariable long id) {
        Issue issue = service.getIssueById(id);
        if (issue == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(issue);
    }

    @Operation(summary = "Return a book")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book returned"),
            @ApiResponse(responseCode = "404", description = "Issue not found")
    })
    @PutMapping("/{issueId}")
    public ResponseEntity<Void> returnBook(@Parameter(description = "ID of the issue") @PathVariable long issueId) {
        try {
            service.returnBook(issueId);
            return ResponseEntity.ok().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Issue a book to a reader")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book issued",
                    content = @Content(schema = @Schema(implementation = Issue.class))),
            @ApiResponse(responseCode = "404", description = "Book or reader not found"),
            @ApiResponse(responseCode = "409", description = "Reader has too many books")
    })
    @PostMapping
    public ResponseEntity<Issue> issueBook(@RequestBody IssueRequest request) {
        log.info("Получен запрос на выдачу: readerId = {}, bookId = {}", request.getReaderId(), request.getBookId());

        final Issue issue;
        try {
            issue = service.issue(request);
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(issue);
    }
}