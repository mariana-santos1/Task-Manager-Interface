package validation;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class TaskValidationTest {
    @Test
    public void deveRejeitarTaskVazia() {
        assertFalse(
            TaskValidator.isValid("", "")
        );
    }

    @Test
    public void deveAceitarTaskComTitulo() {
        assertTrue(
            TaskValidator.isValid("Estudar Java", "")
        );
    }

    @Test
    public void deveAceitarTaskComDescricao() {
        assertTrue(
            TaskValidator.isValid("", "Ler capítulo 5")
        );
    }
}
