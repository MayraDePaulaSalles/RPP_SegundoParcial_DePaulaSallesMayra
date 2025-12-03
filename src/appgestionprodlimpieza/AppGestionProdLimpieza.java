
package appgestionprodlimpieza;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppGestionProdLimpieza extends Application {

    
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.setTitle("App Gestion de Producutos de Limpieza");
        
        stage.show();
    }
    
    
    public static void main(String[] args) {
        Application.launch(args);
    }

    
    
}
