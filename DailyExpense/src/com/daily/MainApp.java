package com.daily;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseDAO dao = new ExpenseDAO();

        while (true) {
            System.out.println("\n===== Daily Expense Entry System =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense by Title");
            System.out.println("4. Update Expense Amount");
            System.out.println("5. Delete Expense");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter expense date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Enter payment mode: ");
                    String paymentMode = sc.nextLine();

                    Expense expense = new Expense(title, amount, category, date, paymentMode);
                    dao.addExpense(expense);
                    break;

                case 2:
                    dao.viewAllExpenses();
                    break;

                case 3:
                    System.out.print("Enter title to search: ");
                    String searchTitle = sc.nextLine();
                    dao.searchExpenseByTitle(searchTitle);
                    break;

                case 4:
                    System.out.print("Enter expense ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter new amount: ");
                    double newAmount = sc.nextDouble();

                    dao.updateExpenseAmount(id, newAmount);
                    break;

                case 5:
                    System.out.print("Enter expense ID to delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteExpense(deleteId);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}