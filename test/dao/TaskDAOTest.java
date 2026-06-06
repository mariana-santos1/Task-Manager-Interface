package dao;

import org.junit.*;
import java.sql.*;
import static org.junit.Assert.*;

public class TaskDAOTest {
    private Connection conn;

    @Before
    public void setUp() throws Exception {

        conn = DriverManager.getConnection(
            "jdbc:sqlite::memory:"
        );

        Statement createTableStmt = conn.createStatement();

        createTableStmt.execute(
            "CREATE TABLE tasks (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "title VARCHAR(255)," +
            "description TEXT," +
            "isChecked BOOLEAN DEFAULT FALSE)"
        );

        createTableStmt.close();
    }

    @After
    public void tearDown() throws Exception {
        if (conn != null) {
            conn.close();
        }
    }

    @Test
    public void deveInserirTarefaNoBanco()
            throws SQLException {

        PreparedStatement insertStmt =
                conn.prepareStatement(
                "INSERT INTO tasks(title,description,isChecked) VALUES(?,?,?)"
                );

        insertStmt.setString(1,"Teste");
        insertStmt.setString(2,"Descricao");
        insertStmt.setBoolean(3,false);

        insertStmt.executeUpdate();

        Statement queryStmt = conn.createStatement();

        ResultSet rs = queryStmt.executeQuery(
            "SELECT COUNT(*) AS total FROM tasks"
        );

        assertTrue(rs.next());
        assertEquals(1, rs.getInt("total"));

        rs.close();
        queryStmt.close();
        insertStmt.close();
    }
    
    @Test
    public void deveAtualizarTarefa() throws SQLException {

        Statement updateStmt = conn.createStatement();

        updateStmt.executeUpdate(
            "INSERT INTO tasks(title,description,isChecked) " +
            "VALUES('Teste','Descricao',false)"
        );

        updateStmt.executeUpdate(
            "UPDATE tasks SET title='NovoTitulo' WHERE id=1"
        );

        ResultSet rs =
            updateStmt.executeQuery(
                "SELECT title FROM tasks WHERE id=1"
            );

        assertTrue(rs.next());
        assertEquals("NovoTitulo", rs.getString("title"));

        rs.close();
        updateStmt.close();
    }
    
    @Test
    public void deveExcluirTarefa() throws SQLException {

        Statement deleteStmt = conn.createStatement();

        deleteStmt.executeUpdate(
            "INSERT INTO tasks(title,description,isChecked) " +
            "VALUES('Teste','Descricao',false)"
        );

        deleteStmt.executeUpdate(
            "DELETE FROM tasks WHERE id=1"
        );

        ResultSet rs =
            deleteStmt.executeQuery(
                "SELECT COUNT(*) AS total FROM tasks"
            );

        assertTrue(rs.next());
        assertEquals(0, rs.getInt("total"));

        rs.close();
        deleteStmt.close();
    }
    
    @Test
    public void deveMarcarTarefaComoConcluida() throws SQLException {

        Statement checkStmt = conn.createStatement();

        checkStmt.executeUpdate(
            "INSERT INTO tasks(title,description,isChecked) " +
            "VALUES('Teste','Descricao',false)"
        );

        checkStmt.executeUpdate(
            "UPDATE tasks SET isChecked = true WHERE id = 1"
        );

        ResultSet rs =
            checkStmt.executeQuery(
                "SELECT isChecked FROM tasks WHERE id = 1"
            );

        assertTrue(rs.next());
        assertTrue(rs.getBoolean("isChecked"));

        rs.close();
        checkStmt.close();
    }
}
