package com.florebenciafilsaime.labs;

import com.florebenciafilsaime.misc.BankAccount;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class BankService {

    private Connection connection;
    private static String USER_NAME;
    private static String PASSWORD;
    private static String URL;

    private static final String FIND_ALL = "SELECT * FROM BANK_TABLE";

    public BankService(){
    }

    public static List<BankAccount> getAllAccounts(){
        List<BankAccount> bankAccounts = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD)){
            PreparedStatement ps = connection.prepareStatement(FIND_ALL);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                BankAccount account = new BankAccount.Builder().branchCode(rs.getString("BRANCH_CODE"))
                        .accountNumber(rs.getString("ACCOUNT_NUMBER"))
                        .customerName(rs.getString("CUST_NAME"))
                        .customerAddress(rs.getString("CUST_ADDRESS"))
                        .balance(rs.getDouble("BALANCE"))
                        .build();
                bankAccounts.add(account);
            }
            System.out.println("Testing...");
        } catch (SQLException e) {
            System.err.println("Couldn't connect to DB...");
        }
        return bankAccounts;
    }

    public static BankAccount getAnAccount(String branchCode, String accountNo){
        // A '?' is called a 'bind variable'. It is a placeholder that we can populate at runtime.
        BankAccount result = null;
        final String GET_ONE_SQL = "SELECT * FROM BANK_TABLE WHERE (BRANCH_CODE = ? AND ACCOUNT_NUMBER = ?)";
        try (Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD)){
            PreparedStatement ps = connection.prepareStatement(GET_ONE_SQL);
            ps.setString(1, branchCode); // columns start at 1 in JDBC!
            ps.setString(2, accountNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                result = new BankAccount.Builder().branchCode(rs.getString("BRANCH_CODE"))
                        .accountNumber(rs.getString("ACCOUNT_NUMBER"))
                        .customerName(rs.getString("CUST_NAME"))
                        .customerAddress(rs.getString("CUST_ADDRESS"))
                        .balance(rs.getDouble("BALANCE"))
                        .build();
            }
            System.out.println("Testing...");
        } catch (SQLException e) {
            System.err.println("Couldn't connect to DB...");
        }

        return result;
    }

    public static int addAnAccount(BankAccount newAccount){
        int nRows = -1;
        final String insertSQL = "INSERT INTO BANK_TABLE (BRANCH_CODE, ACCOUNT_NUMBER, CUST_NAME, CUST_ADDRESS, " +
                "BALANCE) VALUES (?,?,?,?,?)";
        try (Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD)) {
            PreparedStatement ps = connection.prepareStatement(insertSQL);
            ps.setString(1, newAccount.getBranchCd());
            ps.setString(2, newAccount.getAccountNo());
            ps.setString(3, newAccount.getCustomerNm());
            ps.setString(4, newAccount.getCustomerAddress());
            ps.setDouble(5, newAccount.getBalance());
            nRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Something went wrong with the connection...");
            System.err.println(e.getMessage());
        }
        return nRows;
    }

    public static int deleteAnAccount(String branchCode, String accountNo){
        int nRows = -1;
        final String insertSQL = "DELETE FROM BANK_TABLE WHERE (BRANCH_CODE = ? AND ACCOUNT_NUMBER=?)";
        try (Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD)) {
            PreparedStatement ps = connection.prepareStatement(insertSQL);
            ps.setString(1, branchCode);
            ps.setString(2, accountNo);
            nRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Something went wrong with the connection...");
            System.err.println(e.getMessage());
        }
        return nRows;
    }

    //todo need to make an update method

    public static void main(String[] args){
        ResourceBundle resourceBundle = ResourceBundle.getBundle("application");
        USER_NAME = resourceBundle.getString("db.username");
        PASSWORD = System.getProperty("mydb.password");
        //System.out.println(password);
        URL = resourceBundle.getString("db.url");

        List<BankAccount> result = getAllAccounts();
        System.out.println("All of the accounts: " + result);
        //BankAccount anAccount = getAnAccount("111111", "87654321");
//        BankAccount newbie = new BankAccount.Builder().branchCode("3333").accountNumber("456838")
//                .balance(3628.99).customerAddress("New York City").customerName("Julie Jumper").build();
//        System.out.println(addAnAccount(newbie) + "new bank account(s) have been added.");
//        System.out.println(deleteAnAccount("3333", "456838") + "new bank account(s) have been deleted.");
    }
}
