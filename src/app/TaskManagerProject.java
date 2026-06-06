package app;

import dao.DatabaseConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import javafx.application.Application;
import javafx.stage.Stage;

public class TaskManagerProject extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        SceneManager.setStage(stage);
        SceneManager.changeScene("/view/TelaListagem.fxml");
        stage.setTitle("Tela de Listagem");
        stage.show();
    }
    
    public static void main(String[] args) {
        try {
            Connection conexaoAoBanco = DatabaseConnection.conectarAoBancoDeDados();
            System.out.println("Banco conectado com sucesso!");
            
        } catch(SQLException error) {
            System.out.println("A conexão com o banco falhou: " + error);
        }
        launch(args);
    }
    
}
