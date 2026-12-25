package com.florebenciafilsaime.labs;

import com.florebenciafilsaime.misc.BankAccount;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class BankService {

    private Connection connection;
    private static final String USER_NAME;
    private static final String PASSWORD;
    private static final String URL;

    private static final String FIND_ALL = "SELECT * FROM BANK_TABLE";

    public BankService(){
        ResourceBundle resourceBundle = ResourceBundle.getBundle("application");
        USER_NAME = resourceBundle.getString("db.username");
        PASSWORD = System.getProperty("mydb.password");
        //System.out.println(password);
        URL = resourceBundle.getString("db.url");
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

    public int addAnAccount(){

        return -1;
    }

    public int deleteAnAccount(){

        return -1;
    }

    public static void main(String[] args){
        List<BankAccount> result = getAllAccounts();
        System.out.println("All of the accounts: " + result);
        //BankAccount anAccount = getAnAccount("111111", "87654321");
    }
}
