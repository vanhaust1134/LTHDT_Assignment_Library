package org.example;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Reader> readers;
    private List<Book> books;
    private List<BorrowSlip> slips;
    private LateFeePolicy feePolicy;

    public Library() {
        readers = new ArrayList<>();
        books = new ArrayList<>();
        slips = new ArrayList<>();
        feePolicy = new StandardFeePolicy();
    }

    public void addReader(Reader r) { readers.add(r); }
    public void addBook(Book b) { books.add(b); }
    public void addBorrowSlip(BorrowSlip s) { slips.add(s); }
    public void removeBorrowSlip(BorrowSlip s) { slips.remove(s); }

    public void setFeePolicy(LateFeePolicy policy) {
        this.feePolicy = policy;
        System.out.println("Cap nhat chinh sach phi phat: " + policy.getPolicyName());
    }

    public double calculateTotalFee(int daysLate) {
        double total = 0;
        for (Reader r : readers) {
            double baseFee = r.calculateLateFee(daysLate);
            double adjustedFee = feePolicy.applyPolicy(baseFee);
            System.out.printf(" %-20s | Base: %6.0f | Sau CS: %6.0f VND%n", r.getFullName(), baseFee, adjustedFee);
            total += adjustedFee;
        }
        System.out.printf("Tong phi phat (%s): %.0f VND%n", feePolicy.getPolicyName(), total);
        return total;
    }

    /**
     * YÊU CẦU 3: PHÂN TÍCH COMPOSITION TRONG HỆ THỐNG HIỆN TẠI
     *
     * 1. Các quan hệ Composition (HAS-A):
     * - [Library] HAS-A [LateFeePolicy]: Lý do dùng Composition thay vì kế thừa là để cho phép
     *   thay đổi tính phí phạt linh hoạt trong thời gian chạy mà không cần
     *   phải sửa mã nguồn lớp Library hay tạo ra quá nhiều lớp con của Library.
     * - [Library] HAS-A [List<Reader>], [List<Book>], [List<BorrowSlip>]: Lý do vì Library quản lý
     *   vòng đời của các đối tượng này. Độc giả, sách, phiếu mượn là các thành phần hệ thống.
     * - [BorrowSlip] HAS-A [Reader] và [Book]: Phiếu mượn chứa thông tin liên kết giữa độc giả và
     *   sách, biểu diễn hành vi giao dịch chứ không mang tính kế thừa bản chất của hai lớp này.
     *
     * 2. Các quan hệ Inheritance (IS-A):
     * - [StudentReader] IS-A [Reader]: Kế thừa được vì sinh viên là một loại độc giả,
     *   chia sẻ chung các thông tin cơ bản và tuân theo quy trình mượn sách.
     * - [SeniorReader] IS-A [Reader]: Kế thừa được vì người cao tuổi cũng là một đối tượng độc giả,
     *   chỉ khác ở các hành vi định nghĩa lại sau khi mượn hoặc tính phí phạt.
     * - [StandardFeePolicy / CharityFeePolicy / WaivedFeePolicy] IS-A [LateFeePolicy]: Kế thừa
     *   được nhằm phục vụ tính đa hình, giúp lớp context gọi phương thức chung áp dụng chính sách.
     *
     *
     *
     * BÀI NÂNG CAO - YÊU CẦU 1: PHÂN TÍCH VI PHẠM CỦA LIBRARIAN
     * - Librarian KHÔNG CÓ quan hệ IS-A với Reader vì thủ thư không phải là một loại độc giả.
     * - Thiết kế cũ vi phạm nghiêm trọng nguyên tắc Liskov Substitution Principle.
     *   Lớp con đã làm thay đổi hoặc vô hiệu hóa hành vi mong đợi từ lớp cha.
     */
}
