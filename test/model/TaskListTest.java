package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class TaskListTest {
    @Test
    public void deveAdicionarTarefaNaLista() {

        TaskList<Task> lista = new TaskList<>();

        Task task = new Task();
        task.setTitle("Teste");

        lista.insertElement(task);

        assertEquals(1, lista.getList().size());
    }

    @Test
    public void deveRemoverTarefaDaLista() {

        TaskList<Task> lista = new TaskList<>();

        Task task = new Task();

        lista.insertElement(task);
        lista.removeElement(task);

        assertEquals(0, lista.getList().size());
    }
}
