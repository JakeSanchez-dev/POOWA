package jake.sanchez;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/view/LibroView.fxml"));
        Scene scene = new Scene(loader.load(), 1100, 650);
        scene.getStylesheets().add(Main.class.getResource("/css/estilos.css").toExternalForm());

        stage.setTitle("Gestión de Biblioteca");
        stage.setMinWidth(900);
        stage.setMinHeight(580);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
