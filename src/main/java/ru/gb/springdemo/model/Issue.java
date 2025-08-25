package ru.gb.springdemo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "issues")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier of the issue", example = "1")
    private Long id;

    @Column(name = "book_id")
    @Schema(description = "ID of the book", example = "1")
    private Long bookId;

    @Column(name = "reader_id")
    @Schema(description = "ID of the reader", example = "1")
    private Long readerId;

    @Column(name = "issued_at")
    @Schema(description = "Date and time when the book was issued", example = "2024-01-15T10:00:00")
    private LocalDateTime issuedAt;

    @Column(name = "returned_at")
    @Schema(description = "Date and time when the book was returned", example = "2024-01-25T15:45:00")
    private LocalDateTime returnedAt;

    public Issue() {
    }

    public Issue(Long bookId, Long readerId) {
        this.bookId = bookId;
        this.readerId = readerId;
        this.issuedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public Long getReaderId() {
        return readerId;
    }

    public void setReaderId(Long readerId) {
        this.readerId = readerId;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }

    public LocalDateTime getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(LocalDateTime returnedAt) {
        this.returnedAt = returnedAt;
    }

    public boolean isReturned() {
        return returnedAt != null;
    }
}