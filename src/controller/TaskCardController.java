package controller;

import java.io.IOException;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import app.SceneManager;
import model.Task;
import dao.TaskDAO;
import repository.TaskRepository;

public class TaskCardController {
    @FXML
    private Label tituloLabel;
    
    @FXML
    private Label descricaoLabel;
    
    @FXML
    private HBox taskCard;
    
    @FXML
    private CheckBox checkBoxTask;
    
    private Task task;
    
    public void setTask(Task task){
        this.task = task;
        
        tituloLabel.setText(task.getTitle());
        descricaoLabel.setText(task.getDescription());
        checkBoxTask.setSelected(task.isConcluded());
    }
    
    @FXML
    private void excluirTask() {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar Exclusão");
        alerta.setHeaderText("Deseja realmente excluir nota?");
        alerta.setContentText("A nota será excluída permanentemente!");

        Optional<ButtonType> resultado = alerta.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            TaskDAO.excluir(task.getId());
            VBox containerTasks = (VBox) taskCard.getParent();
            containerTasks.getChildren().remove(taskCard);
        }
    }
    
    @FXML
    private void alterarStatusTask() {
        boolean novoStatus = checkBoxTask.isSelected();
        
        task.setConcluded(novoStatus);
        TaskDAO.atualizarStatus(task.getId(), novoStatus);
    }
    
    @FXML
    private void editarTask() throws IOException {
        TaskRepository.taskEmEdicao = task;
        SceneManager.changeScene("/view/TelaCadastro.fxml");
    }
}
