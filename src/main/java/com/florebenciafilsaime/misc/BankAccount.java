package com.florebenciafilsaime.misc;

public class BankAccount {
    private final String branchCd;
    private final String accountNo;
    private final String customerNm;
    private final String customerAddress;
    private final double balance;

    public BankAccount(Builder builder){
        this.branchCd = builder.branchCd;
        this.accountNo = builder.accountNo;
        this.customerNm = builder.customerNm;
        this.customerAddress = builder.customerAddress;
        this.balance = builder.balance;
    }

    public String getBranchCd() {
        return branchCd;
    }

    public double getBalance() {
        return balance;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public String getCustomerNm() {
        return customerNm;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public static class Builder {
        private String branchCd;
        private String accountNo;
        private String customerNm;
        private String customerAddress;
        private double balance;

        public Builder branchCode(String code){
            this.branchCd = code;
            return this;
        }

        public Builder accountNumber(String number){
            this.accountNo = number;
            return this;
        }

        public Builder customerName(String name){
            this.customerNm = name;
            return this;
        }

        public Builder customerAddress(String address){
            this.customerAddress = address;
            return this;
        }

        public Builder balance(double amount){
            this.balance = amount;
            return this;
        }

        public BankAccount build(){
            return new BankAccount(this);
        }
    }

    @Override
    public String toString() {
        return "BankAccount{ branchCode=" + this.branchCd + ", accountNo=" + this.accountNo + ", custName=" +
                this.customerNm + ", custAddress=" + this.customerAddress + ", balance=" + this.balance + '}';
    }
}
