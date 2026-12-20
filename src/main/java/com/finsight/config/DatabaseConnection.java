package com.finsight.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static Connection getConnection() throws SQLException{
        String url=System.getenv("FINSIGHT_DB_URL");
        String username=System.getenv("FINSIGHT_DB_USER");
        String password=System.getenv("FINSIGHT_DB_PASSWORD");

        return DriverManager.getConnection(url,username,password);
    }
}
