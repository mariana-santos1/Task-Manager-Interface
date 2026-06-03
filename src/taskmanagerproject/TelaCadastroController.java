package taskmanagerproject;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class TelaCadastroController {
    @FXML
    private TextField campoTitulo;
    
    @FXML
    private TextArea campoDescricao;
    
    @FXML
    private Button botaoSalvar;
    
    @FXML
    private void initialize() {

    if(TaskRepository.taskEmEdicao != null){

        Task task = TaskRepository.taskEmEdicao;

        campoTitulo.setText(task.getTitle());
        campoDescricao.setText(task.getDescription());
        
        botaoSalvar.setText("Salvar Alterações");
    }
}
    
    @FXML
    public void salvarTask() throws IOException {
        String titulo = campoTitulo.getText();
        String descricao = campoDescricao.getText();
        
        if(TaskRepository.taskEmEdicao == null) {
            Task novaTask = new Task();
            novaTask = new Task();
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
        TaskRepository.taskEmEdicao = null;
        SceneManager.changeScene("TelaListagem.fxml");
    }
}
