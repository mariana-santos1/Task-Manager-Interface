package repository;

import model.TaskList;
import model.Task;

public class TaskRepository {
    public static TaskList<Task> tasks = new TaskList<>();
    public static Task taskEmEdicao = null;
}
