package dao;

import java.sql.Connection;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;
import org.junit.Test;

public class DatabaseTest {
    @Test
    public void deveConectarAoBanco() {
        try (Connection conn = DatabaseConnection.conectarAoBancoDeDados()) {
            assertNotNull(conn);
            assertFalse(conn.isClosed());
        } catch (Exception e) {
            fail("Erro ao conectar ao banco: " + e.getMessage());
        }
    }
}
