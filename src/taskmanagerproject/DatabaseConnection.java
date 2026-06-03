package taskmanagerproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/taskmanager_db";
    private static final String USUARIO = "root";
    private static final String SENHA = "9m3q@Lh0";
    
    public static Connection conectarAoBancoDeDados() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

}
