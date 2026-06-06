package taskmanagerproject;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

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
        
        if (campoTitulo.getText().isBlank() &&
            campoDescricao.getText().isBlank()) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText("Tarefa vazia");
            alerta.setContentText(
                "Informe um título ou uma descrição para a tarefa."
            );
            alerta.showAndWait();
            return;
        }
        
        String titulo = campoTitulo.getText();
        String descricao = campoDescricao.getText();
        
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
        
        SceneManager.changeScene("TelaListagem.fxml");
    }
    
    @FXML
    private void cancelar() throws IOException {
        if (campoTitulo.getText().isBlank() && campoDescricao.getText().isBlank()) {

            SceneManager.changeScene("TelaListagem.fxml");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar Cancelamento");
        alerta.setHeaderText("Deseja realmente cancelar?");
        alerta.setContentText("As alterações não salvas serão perdidas!");

        Optional<ButtonType> resultado = alerta.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            TaskRepository.taskEmEdicao = null;
            SceneManager.changeScene("TelaListagem.fxml");
        }
    }
}
