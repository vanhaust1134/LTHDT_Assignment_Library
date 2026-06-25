package org.example;

public class SeniorReader extends Reader {
    public SeniorReader(String readerId, String fullName, String type) {
        this.readerId = readerId;
        this.fullName = fullName;
        this.currentBorrowCount = 0;
    }

    @Override
    public String getInfo() {
        return "Nguoi cao tuoi: " + fullName;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return 0; // Người cao tuổi không bị tính phí phạt
    }

    @Override
    public int getMaxBorrowLimit() {
        return 10;
    }

    @Override
    protected boolean checkSpecialCondition(Book book) {
        return true;
    }

    @Override
    protected String getSpecialConditionMessage() {
        return "";
    }

    @Override
    protected void onBorrowSuccess(Book book) {
        super.onBorrowSuccess(book);
        System.out.println(" -> Da ghi nhan: Nguoi cao tuoi — khong thu phi phat");
    }
}

