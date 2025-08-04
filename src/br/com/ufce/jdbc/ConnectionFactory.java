package br.com.ufce.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5433/stidb", 
                "postgres", 
                "root"
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}