package com.daily;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ExpenseDAO {

    public void addExpense(Expense expense) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "insert into expenses(title, amount, category, expense_date, payment_mode) values (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, expense.getTitle());
            ps.setDouble(2, expense.getAmount());
            ps.setString(3, expense.getCategory());
            ps.setString(4, expense.getExpenseDate());
            ps.setString(5, expense.getPaymentMode());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense added successfully.");
            } else {
                System.out.println("Expense not added.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAllExpenses() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "select * from expenses";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Amount: " + rs.getDouble("amount"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Expense Date: " + rs.getDate("expense_date"));
                System.out.println("Payment Mode: " + rs.getString("payment_mode"));
                System.out.println("----------------------------");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchExpenseByTitle(String title) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "select * from expenses where title = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, title);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Amount: " + rs.getDouble("amount"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Expense Date: " + rs.getDate("expense_date"));
                System.out.println("Payment Mode: " + rs.getString("payment_mode"));
                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No expense found with this title.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateExpenseAmount(int id, double newAmount) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "update expenses set amount = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, newAmount);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense amount updated successfully.");
            } else {
                System.out.println("Expense not found.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteExpense(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "delete from expenses where id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense deleted successfully.");
            } else {
                System.out.println("Expense not found.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
