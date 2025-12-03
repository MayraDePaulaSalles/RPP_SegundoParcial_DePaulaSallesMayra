
package controllers;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Producto;


public class ViewController implements Initializable {

    @FXML
    private ListView<Producto> listViewProductos;
    
    @FXML
    private Button btnAgregar;
    
    @FXML
    private Button btnModificar;
    
    @FXML
    private Button btnEliminar;
    
     private List<Producto> listaProductos;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.listaProductos = new ArrayList<>(); 
    }  
    
    private void actualizarListView(){
        this.listViewProductos.getItems().clear();
        this.listViewProductos.getItems().addAll(this.listaProductos);
    }
    
    
    private void abrirFormulario(Producto ProdExistente){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/formulario.fxml"));
            Scene scene = new Scene(loader.load());
            
            FormularioController controller = loader.getController();
            controller.setProducto(ProdExistente);// si no es null, carga los datos del producto actual que quiero modificar.
            
            // Guardo el índice si es modificación
            int indice = listaProductos.indexOf(ProdExistente);
            
            Stage stage = new Stage();
            
            //mostrarlo de forma modal
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
            
            Producto resultado = controller.getProducto();
            if(resultado != null){
                if(ProdExistente == null){ // significa que es un alta, osea agrego un robot a la lista.
                    if(!listaProductos.contains(resultado)){
                        listaProductos.add(resultado);
                    }
                }else{
                    listaProductos.set(indice, resultado);
                }
                
                this.actualizarListView();
            }
            
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    
    @FXML
    private void agregar(ActionEvent a){
        this.abrirFormulario(null);
    }
    
    @FXML
    private void modificar(ActionEvent a){
        // me devuelve el objeto seleccionado y en caso que no se seleccione nada, devuelve null.
        Producto seleccionado = this.listViewProductos.getSelectionModel().getSelectedItem();
        
        if(seleccionado != null){
            this.abrirFormulario(seleccionado);
        }
    }
    
    @FXML
    private void eliminar(ActionEvent a){
        Producto seleccionado = this.listViewProductos.getSelectionModel().getSelectedItem();
        
        if(seleccionado != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar eliminacion");
            alert.setHeaderText("Esta seguro que desea eliminar el producto "+ seleccionado.getNombreComercial());
            alert.setContentText(seleccionado.toString());
            
            Optional<ButtonType> resultado = alert.showAndWait();
            
            // Verifico si hay un resultado y si es OK para eliminar al robot de ambas listas.
            if(resultado.isPresent() && resultado.get() == ButtonType.OK){
                this.listaProductos.remove(seleccionado);
                this.actualizarListView();
            }
        }
    }
    
    
    
}
