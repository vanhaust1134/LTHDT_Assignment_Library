package org.example;

public interface LateFeePolicy {
    double applyPolicy(double baseFee);
    String getPolicyName();
}

class StandardFeePolicy implements LateFeePolicy {
    @Override
    public double applyPolicy(double baseFee) { return baseFee; }
    @Override
    public String getPolicyName() { return "Phi phat tieu chuan (100%)"; }
}

class CharityFeePolicy implements LateFeePolicy {
    @Override
    public double applyPolicy(double baseFee) { return baseFee * 0.5; }
    @Override
    public String getPolicyName() { return "Thang tu thien — giam 50%"; }
}

class WaivedFeePolicy implements LateFeePolicy {
    @Override
    public double applyPolicy(double baseFee) { return 0; }
    @Override
    public String getPolicyName() { return "Mien phi phat (thang khai truong)"; }
}

