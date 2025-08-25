package ru.gb.springdemo.api;

import io.swagger.v3.oas.annotations.media.Schema;

public class IssueRequest {

    @Schema(description = "ID of the reader", example = "1")
    private long readerId;

    @Schema(description = "ID of the book", example = "1")
    private long bookId;

    public long getReaderId() {
        return readerId;
    }

    public void setReaderId(long readerId) {
        this.readerId = readerId;
    }

    public long getBookId() {
        return bookId;
    }

    public void setBookId(long bookId) {
        this.bookId = bookId;
    }
}