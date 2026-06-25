package org.example;

public abstract class Reader {
    protected String readerId;
    protected String fullName;
    protected int currentBorrowCount;

    public abstract String getInfo();
    public abstract double calculateLateFee(int daysLate);
    public abstract int getMaxBorrowLimit();

    // Template Method: quy trình cho mượn chuẩn (4 bước cố định)
    public final BorrowResult processBorrow(Book book) {
        // Bước 1: kiểm tra độc giả còn quyền mượn không (cố định)
        if (!checkBorrowQuota()) {
            return new BorrowResult(false, "Da dat gioi han muon: " + getMaxBorrowLimit() + " cuon");
        }
        // Bước 2: kiểm tra điều kiện đặc thù của từng loại độc giả (abstract)
        if (!checkSpecialCondition(book)) {
            return new BorrowResult(false, getSpecialConditionMessage());
        }
        // Bước 3: trừ tồn kho sách (cố định)
        book.decreaseStock();
        currentBorrowCount++;
        // Bước 4: ghi nhận và thông báo (có thể override — Hook method)
        onBorrowSuccess(book);
        return new BorrowResult(true, "Muon thanh cong: " + book.getTitle());
    }

    private boolean checkBorrowQuota() {
        return currentBorrowCount < getMaxBorrowLimit();
    }

    protected abstract boolean checkSpecialCondition(Book book);
    protected abstract String getSpecialConditionMessage();

    protected void onBorrowSuccess(Book book) {
        System.out.println(getFullName() + " muon: " + book.getTitle());
    }

    public String getFullName() {
        return fullName;
    }
}
