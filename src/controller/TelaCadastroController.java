package controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import app.SceneManager;
import model.Task;
import dao.TaskDAO;
import repository.TaskRepository;
import validation.TaskValidator;

public class TelaCadastroController {
    @FXML
    private TextField campoTitulo;
    
    @FXML
    private TextArea campoDescricao;
    
    @FXML 
    private Label labelSalvarNota;
    
    @FXML
    private Button botaoSalvar;
    
    @FXML
    private void initialize() {

    if(TaskRepository.taskEmEdicao != null){

        Task task = TaskRepository.taskEmEdicao;

        campoTitulo.setText(task.getTitle());
        campoDescricao.setText(task.getDescription());
        
        labelSalvarNota.setText("Alterações ainda não salvas");
        botaoSalvar.setText("Salvar Alterações");
    }
}
    
    @FXML
    public void salvarTask() throws IOException {
        
        String titulo = campoTitulo.getText();
        String descricao = campoDescricao.getText();
        
        if (!TaskValidator.isValid(titulo, descricao)) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText("Tarefa vazia");
            alerta.setContentText(
                "Informe um título ou uma descrição para a tarefa."
            );
            alerta.showAndWait();
            return;
        }
        
        if(TaskRepository.taskEmEdicao == null) {
            Task novaTask = new Task();
            novaTask.setTitle(titulo);
            novaTask.setDescription(descricao);
            
            TaskDAO.salvar(novaTask);
        } else {
            Task task = TaskRepository.taskEmEdicao;
            
            task.setTitle(titulo);
            task.setDescription(descricao);
            
            
            TaskDAO.atualizarTask(
                task.getId(),titulo, descricao
            );
            
            TaskRepository.taskEmEdicao = null;
        }
        
        SceneManager.changeScene("/view/TelaListagem.fxml");
    }
    
    @FXML
    private void cancelar() throws IOException {
        if (!TaskValidator.isValid(
            campoTitulo.getText(),
            campoDescricao.getText())) {

            SceneManager.changeScene("/view/TelaListagem.fxml");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar Cancelamento");
        alerta.setHeaderText("Deseja realmente cancelar?");
        alerta.setContentText("As alterações não salvas serão perdidas!");

        Optional<ButtonType> resultado = alerta.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            TaskRepository.taskEmEdicao = null;
            SceneManager.changeScene("/view/TelaListagem.fxml");
        }
    }
}
