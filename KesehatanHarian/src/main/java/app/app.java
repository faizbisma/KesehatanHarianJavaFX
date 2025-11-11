package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            FXMLLoader loader = new FXMLLoader();

            loader.setLocation(App.class.getResource("/view/KesehatanHarianView.fxml"));
            
            AnchorPane kesehatanLayout = (AnchorPane) loader.load();

            Scene scene = new Scene(kesehatanLayout);
            
            primaryStage.setTitle("Aplikasi Status Kesehatan Harian (MVC JavaFX)");
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (IOException e) {
            System.err.println("Gagal memuat FXML View. Pastikan file 'KesehatanHarianView.fxml' ada di folder resources/view/.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}