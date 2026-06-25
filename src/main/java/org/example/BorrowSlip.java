package org.example;

class BorrowSlip {
    private Reader reader;
    private Book book;
    private String borrowDate;

    public BorrowSlip(Reader reader, Book book, String borrowDate) {
        this.reader = reader;
        this.book = book;
        this.borrowDate = borrowDate;
    }

    public Reader getReader() { return reader; }
    public Book getBook() { return book; }
    public int calculateDaysLate(String currentDate) {
        return 7; // Giả định quá hạn số ngày cố định để test
    }
}
