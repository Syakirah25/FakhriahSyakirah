package com.student.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
 private static final String URL = "jdbc:mysql://localhost:3306/student_mvc_db";
 private static final String USER = "root";
 private static final String PASSWORD = ""; // Default empty password in XAMPP
Shortcut in Apache NetBeans In real-world work, programmers rarely type import lines 
manually:
1. Just go ahead and type the code using Connection, DriverManager, or
SQLException.
2. If red underlines (errors) appear, press Ctrl + Shift + I (Fix Imports) on your 
keyboard.
3. NetBeans will automatically add all the required import java.sql.* lines for you.
(Extra tip: If you don't want to list them one by one, you can also use import java.sql.*; to 
bring in all SQL classes at once in a single line).
 public static Connection getConnection() throws SQLException {
 try {
 Class.forName("com.mysql.cj.jdbc.Driver");
 return DriverManager.getConnection(URL, USER, PASSWORD);
 } catch (ClassNotFoundException e) {
 throw new SQLException("MySQL JDBC Driver not found. Check Libraries!", e);
 }
 }
}
