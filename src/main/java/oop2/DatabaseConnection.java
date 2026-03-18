package oop2;
import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/oop2_db";
    private static final String USER = "postgres";        // tvoj korisnik
    private static final String PASSWORD = "postgres"; // tvoj password

    public static Connection connect() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}