package org.example;

public class StudentReader extends Reader {
    public StudentReader(String readerId, String fullName, String type) {
        this.readerId = readerId;
        this.fullName = fullName;
        this.currentBorrowCount = 0;
    }

    @Override
    public String getInfo() {
        return "Sinh vien: " + fullName;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 5000; // Giả định phí phạt 5k/ngày
    }

    @Override
    public int getMaxBorrowLimit() {
        return 5;
    }

    @Override
    protected boolean checkSpecialCondition(Book book) {
        // Sinh viên không được mượn sách tham khảo hiếm (referenceOnly = true)
        return !book.isReferenceOnly();
    }

    @Override
    protected String getSpecialConditionMessage() {
        return "Sach tham khao chi doc tai cho — sinh vien khong duoc mang ve";
    }
}

