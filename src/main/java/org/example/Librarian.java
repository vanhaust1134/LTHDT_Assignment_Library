package org.example;

public class Librarian {
    private String employeeId;
    private String fullName;
    private String phone;
    private String shift;
    private Library library; // HAS-A Library (Composition)

    public Librarian(String employeeId, String fullName, String phone, String shift, Library library) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.phone = phone;
        this.shift = shift;
        this.library = library;
    }

    // Thủ thư xử lý loại độc giả qua đa hình
    public void processLoan(Reader reader, Book book) {
        System.out.println("[Thu thu " + fullName + "] " + "Xu ly cho muon:");
        BorrowResult result = reader.processBorrow(book); // Template Method + dynamic binding
        System.out.println(" Ket qua: " + result.getMessage());

        if (result.isSuccess()) {
            // Tạo phiếu mượn và lưu vào thư viện
            BorrowSlip slip = new BorrowSlip(reader, book, getCurrentDate());
            library.addBorrowSlip(slip);
        }
    }

    public void processReturn(BorrowSlip slip) {
        int daysLate = slip.calculateDaysLate(getCurrentDate());
        if (daysLate > 0) {
            // calculateLateFee qua dynamic binding: đúng loại Reader
            double fee = slip.getReader().calculateLateFee(daysLate);
            System.out.printf("Phat qua han %d ngay: %.0f VND%n", daysLate, fee);
        }
        slip.getBook().increaseStock();
        library.removeBorrowSlip(slip);
    }

    private String getCurrentDate() {
        return "2026-06-25";
    }
}

