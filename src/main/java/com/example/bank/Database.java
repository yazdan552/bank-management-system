package com.example.bank;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {

    private static Connection connection;
    private static Statement statement;

    // متد اتصال به دیتابیس
    private static void connect() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:Bank.db");
            statement = connection.createStatement();
            System.out.println("✅ اتصال به دیتابیس برقرار شد.");
        } catch (Exception e) {
            System.out.println("❌ خطا در اتصال به دیتابیس: " + e.getMessage());
        }
    }

    // متد بستن اتصال
    public static void disconnect() {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
            System.out.println("✅ اتصال به دیتابیس بسته شد.");
        } catch (SQLException e) {
            System.out.println("❌ خطا در بستن اتصال: " + e.getMessage());
        }
    }

    //  جدول مشتریان
    public static void createClientsTable() {
        connect();
        String sql = """
            CREATE TABLE IF NOT EXISTS clients (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                firstname TEXT NOT NULL,
                lastname TEXT NOT NULL,
                national_code TEXT UNIQUE NOT NULL,
                phone_number TEXT,
                password TEXT NOT NULL,
                balance REAL DEFAULT 0,
                account_number TEXT UNIQUE NOT NULL
            );
        """;
        try {
            statement.executeUpdate(sql);
            System.out.println("✅ جدول مشتریان ساخته شد.");
        } catch (SQLException e) {
            System.out.println("❌ خطا در ساخت جدول: " + e.getMessage());
        }
        disconnect();
    }

    //  جدول تراکنش‌ها
    public static void createTransactionsTable() {
        connect();
        String sql = """
            CREATE TABLE IF NOT EXISTS transactions (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                from_account TEXT NOT NULL,
                to_account TEXT,
                amount REAL NOT NULL,
                type TEXT NOT NULL,
                date TEXT DEFAULT CURRENT_DATE
            );
        """;
        try {
            statement.executeUpdate(sql);
            System.out.println("✅ جدول تراکنش‌ها ساخته شد.");
        } catch (SQLException e) {
            System.out.println("❌ خطا در ساخت جدول تراکنش‌ها: " + e.getMessage());
        }
        disconnect();
    }

    //متدهای مشتریان

    public static boolean insertClient(Person person) {
        connect();
        String sql = """
            INSERT INTO clients (firstname, lastname, national_code, phone_number, password, balance, account_number)
            VALUES (?, ?, ?, ?, ?, ?, ?);
        """;
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, person.getFirstname());
            pstmt.setString(2, person.getLastname());
            pstmt.setString(3, person.getId());
            pstmt.setString(4, person.getPhonenumber());
            pstmt.setString(5, person.getPassword());
            pstmt.setDouble(6, person.getInitialAmount());
            pstmt.setString(7, person.getAccountNumber());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ مشتری با موفقیت ذخیره شد.");
            disconnect();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ خطا در ذخیره مشتری: " + e.getMessage());
            disconnect();
            return false;
        }
    }

    public static Person getClientByNationalCode(String nationalCode) {
        connect();
        String sql = "SELECT * FROM clients WHERE national_code = ?;";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, nationalCode);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Person person = new Person();
                person.setFirstname(rs.getString("firstname"));
                person.setLastname(rs.getString("lastname"));
                person.setId(rs.getString("national_code"));
                person.setPhonenumber(rs.getString("phone_number"));
                person.setPassword(rs.getString("password"));
                person.setInitialAmount(rs.getDouble("balance"));
                person.setAccountNumber(rs.getString("account_number"));
                disconnect();
                return person;
            }
        } catch (SQLException e) {
            System.out.println("❌ خطا در جستجوی مشتری: " + e.getMessage());
        }
        disconnect();
        return null;
    }

    public static double getBalance(String accountNumber) {
        connect();
        String sql = "SELECT balance FROM clients WHERE account_number = ?;";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                double balance = rs.getDouble("balance");
                disconnect();
                return balance;
            }
        } catch (SQLException e) {
            System.out.println("❌ خطا در دریافت موجودی: " + e.getMessage());
        }
        disconnect();
        return -1;
    }

    public static boolean updateBalance(String accountNumber, double newBalance) {
        connect();
        String sql = "UPDATE clients SET balance = ? WHERE account_number = ?;";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, accountNumber);
            int rows = pstmt.executeUpdate();
            disconnect();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ خطا در بروزرسانی موجودی: " + e.getMessage());
            disconnect();
            return false;
        }
    }

    public static List<Person> getAllClients() {
        connect();
        List<Person> clients = new ArrayList<>();
        String sql = "SELECT * FROM clients;";
        try {
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()) {
                Person person = new Person();
                person.setFirstname(rs.getString("firstname"));
                person.setLastname(rs.getString("lastname"));
                person.setId(rs.getString("national_code"));
                person.setPhonenumber(rs.getString("phone_number"));
                person.setPassword(rs.getString("password"));
                person.setInitialAmount(rs.getDouble("balance"));
                person.setAccountNumber(rs.getString("account_number"));
                clients.add(person);
            }
        } catch (SQLException e) {
            System.out.println("❌ خطا در دریافت مشتریان: " + e.getMessage());
        }
        disconnect();
        return clients;
    }

    // متدهای تراکنش‌ها
    public static boolean insertTransaction(Transaction transaction) {
        connect();
        String sql = """
            INSERT INTO transactions (from_account, to_account, amount, type)
            VALUES (?, ?, ?, ?);
        """;
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, transaction.getFromAccount());
            pstmt.setString(2, transaction.getToAccount());
            pstmt.setDouble(3, transaction.getAmount());
            pstmt.setString(4, transaction.getType());

            int rows = pstmt.executeUpdate();
            disconnect();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ خطا در ذخیره تراکنش: " + e.getMessage());
            disconnect();
            return false;
        }
    }

    public static List<Transaction> getTransactionsByAccount(String accountNumber) {
        connect();
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE from_account = ? OR to_account = ? ORDER BY id DESC;";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, accountNumber);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setFromAccount(rs.getString("from_account"));
                t.setToAccount(rs.getString("to_account"));
                t.setAmount(rs.getDouble("amount"));
                t.setType(rs.getString("type"));
                t.setDate(rs.getString("date"));
                transactions.add(t);
            }
        } catch (SQLException e) {
            System.out.println("❌ خطا در دریافت تراکنش‌ها: " + e.getMessage());
        }
        disconnect();
        return transactions;
    }

    public static List<Transaction> getAllTransactions() {
        connect();
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY id DESC;";
        try {
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setFromAccount(rs.getString("from_account"));
                t.setToAccount(rs.getString("to_account"));
                t.setAmount(rs.getDouble("amount"));
                t.setType(rs.getString("type"));
                t.setDate(rs.getString("date"));
                transactions.add(t);
            }
        } catch (SQLException e) {
            System.out.println("❌ خطا در دریافت همه تراکنش‌ها: " + e.getMessage());
        }
        disconnect();
        return transactions;
    }
}