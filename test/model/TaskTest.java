package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class TaskTest {

    @Test
    public void deveCriarTarefaCorretamente() {

        Task task = new Task();

        task.setId(1);
        task.setTitle("Titulo da tarefa");
        task.setDescription("Descrição da tarefa");
        task.setConcluded(false);

        assertEquals(1, task.getId());
        assertEquals("Titulo da tarefa", task.getTitle());
        assertEquals("Descrição da tarefa", task.getDescription());
        assertFalse(task.isConcluded());
    }
    
    @Test
    public void deveMarcarTarefaComoConcluida() {
        Task task = new Task();
        task.setConcluded(true);
        assertTrue(task.isConcluded());
    }
}