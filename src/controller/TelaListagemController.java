package controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import app.SceneManager;
import model.Task;
import dao.TaskDAO;

public class TelaListagemController {
    @FXML
    private VBox containerTasks;
    
    @FXML
    private void irParaCadastro() throws IOException {
        SceneManager.changeScene("/view/TelaCadastro.fxml");
    }
    
    @FXML
    private void initialize() {
        
        for (Task task : TaskDAO.listar()) {
            adicionarTask(task);
        }
    }
    
    public void adicionarTask(Task task) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/TaskCard.fxml"));
            HBox card = loader.load();
            
            TaskCardController controller = loader.getController();
            controller.setTask(task);
            
            containerTasks.getChildren().add(card);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
