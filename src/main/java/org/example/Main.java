package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Thêm các loại độc giả hợp lệ
        Reader sv1 = new StudentReader("SV01", "Nguyen Van A", "SINH_VIEN");
        Reader sv2 = new SeniorReader("CC01", "Le Van C", "CC2024");
        library.addReader(sv1);
        library.addReader(sv2);

        // Khởi tạo thủ thư và sách
        Librarian lb = new Librarian("TT01", "Le Thi D", "0904", "Sang", library);
        Book book = new Book("B01", "Clean Code", "Robert Martin", 3, false);
        library.addBook(book);

        // 1. Test tính năng tính phí phạt
        System.out.println("=== Thang binh thuong ===");
        library.calculateTotalFee(7);

        library.setFeePolicy(new CharityFeePolicy());
        System.out.println("\n=== Thang tu thien ===");
        library.calculateTotalFee(7);

        library.setFeePolicy(new WaivedFeePolicy());
        System.out.println("\n=== Thang khai truong ===");
        library.calculateTotalFee(7);

        // 2. Test xử lý mượn sách qua thủ thư (Bài nâng cao)
        System.out.println("\n=== Thu thu thuc hien nghiep vu ===");
        lb.processLoan(sv1, book);
        lb.processLoan(sv2, book);


    }
}
