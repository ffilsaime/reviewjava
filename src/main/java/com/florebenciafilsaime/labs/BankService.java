package com.florebenciafilsaime.labs;

import com.florebenciafilsaime.misc.BankAccount;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class BankService {

    private static Connection connection;
    private static BankService bankService = new BankService();
    private static final String FIND_ALL = "SELECT * FROM BANK_TABLE";

    public BankService(){
        ResourceBundle resourceBundle = ResourceBundle.getBundle("application");
        final String username = resourceBundle.getString("db.username");
        //final String password = resourceBundle.getString("db.password"); this is only good in Spring
        final String password = System.getProperty("mydb.password");
        //System.out.println(password);
        final String url = resourceBundle.getString("db.url");
        try (Connection connection = DriverManager.getConnection(url, username, password)){
            PreparedStatement ps = connection.prepareStatement(FIND_ALL);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                //branch code
                int balanceCd = rs.getInt("BRANCH_CODE");
                //account number

                //customer name
                //customer address
                //balance
            }
            System.out.println("Testing...");
        } catch (SQLDataException ex){
            System.err.println("Couldn't connect to database");
            ex.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("That went well...");

    }

    public List<BankAccount> getAllAccounts(){
        List<BankAccount> bankAccounts = new ArrayList<>();
        return bankAccounts;
    }

    public BankAccount getAnAccount(){

        return null;
    }

    public int addAnAccount(){

        return -1;
    }

    public int deleteAnAccount(){

        return -1;
    }

    public static void main(String[] args){

    }
}
