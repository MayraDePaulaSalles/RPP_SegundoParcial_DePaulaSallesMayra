
package controllers;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.CargaDeProductoVencidoException;
import models.Ecologico;
import models.Producto;
import models.Quimico;


public class FormularioController implements Initializable {

    @FXML
    private Button btnConfirmar;
    
    @FXML
    private Button btnCancelar;
    
    @FXML
    private TextField txtNombre;
    
    @FXML
    private TextField txtConcentracion;
    
    @FXML
    private TextField txtVencimiento;
    
    @FXML
    private TextField txtAdvertencia;
            
    @FXML
    private TextField txtEtiquetaEco; 
    
    @FXML
    private ComboBox<String> comboTipo;
    
    private Producto producto;
    
    
    private boolean confirmado;
    
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        comboTipo.getItems().addAll("Químico", "Ecológico");
        
        // ✔ Al inicio deshabilitamos ambos campos extra
        txtAdvertencia.setDisable(true);
        txtEtiquetaEco.setDisable(true);

        // ✔ Agregar listener al ComboBox
        comboTipo.setOnAction(e -> actualizarCampos());
    }   
    
    // ✔ Método para habilitar/deshabilitar campos según el tipo
    private void actualizarCampos() {
        String tipo = comboTipo.getValue();

        if (tipo == null) return;

        if (tipo.equals("Químico")) {
            txtAdvertencia.setDisable(false);
            txtEtiquetaEco.setDisable(true);
            txtEtiquetaEco.clear();
        } else if (tipo.equals("Ecológico")) {
            txtEtiquetaEco.setDisable(false);
            txtAdvertencia.setDisable(true);
            txtAdvertencia.clear();
        }
    }
    
    
    public Producto getProducto(){
        return this.confirmado ? this.producto : null;
    }
    
    
    // Metodo para mostrar los valores del prodructo antes de modificarlo
    public void setProducto(Producto producto){
        this.producto = producto;
        
        if(producto != null){
            this.txtConcentracion.setText(String.valueOf(producto.getConcentracion()));
            this.txtNombre.setText(producto.getNombreComercial());
            this.txtVencimiento.setText(producto.getFechaVencimiento());
            
            // falta setear el tipo en la comboBox
            if(producto instanceof Quimico){
                this.comboTipo.setValue("Químico");
                this.txtAdvertencia.setText(((Quimico) producto).getTipoAdvertencia());
                txtAdvertencia.setDisable(false);
                txtEtiquetaEco.setDisable(true);
            }
            
            if(producto instanceof Ecologico){
                this.comboTipo.setValue("Ecológico");
                this.txtEtiquetaEco.setText(((Ecologico) producto).getEtiquetaEco());
                txtEtiquetaEco.setDisable(false);
                txtAdvertencia.setDisable(true);
            }
        }
    }
    
    // Excepcion personalizada
    private void validadFechaProducto()throws CargaDeProductoVencidoException{
        String fechaString = txtVencimiento.getText();
        
        if(fechaString == null || fechaString.isEmpty()){
            throw new CargaDeProductoVencidoException("Debe ingresar una fecha.");
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        LocalDate fecha;
        
        try {
            fecha = LocalDate.parse(fechaString, formatter);
        }catch(DateTimeParseException e) {
            throw new CargaDeProductoVencidoException("El formato de fecha es invalido. Use dd/MM/yyyy");
        }
        
        if(!fecha.isAfter(LocalDate.now())){
            throw new CargaDeProductoVencidoException("El producto ya esta vencido");
        }
        
        
    }
    
   
    
    @FXML
    private void confirmar(){
        String tipoProducto = this.comboTipo.getValue();
        String nombre = this.txtNombre.getText();
        String concentracion = this.txtConcentracion.getText();
        String vencimiento = this.txtVencimiento.getText();
        String advertencia = this.txtAdvertencia.getText();
        String etiquetaEco = this.txtEtiquetaEco.getText();
        
        if(nombre.isEmpty() || concentracion.isEmpty() || vencimiento.isEmpty()){
            System.out.println("Campos obligatorios");
            return;
        }
        
        // valido la fecha
        try {
            validadFechaProducto();   
        } catch (CargaDeProductoVencidoException e) {
            System.out.println("ERROR. " + e.getMessage());
            return; // detener proceso si la fecha es inválida
        }
        
        
        if(producto == null){ // si es null creo un producto nuevo
            if(comboTipo.getValue().equals("Químico")){
               producto = new Quimico(advertencia, tipoProducto, nombre, Double.parseDouble(concentracion), vencimiento); 
            }else{
                producto = new Ecologico(etiquetaEco, tipoProducto, nombre, Double.parseDouble(concentracion), vencimiento);
            }    
        }else{ // si no es null modifico el existente
            // Si el tipo NO CAMBIÓ, modifico el producto actual 
            boolean tipoActualEsQuimico = producto instanceof Quimico;
            
            if(tipoActualEsQuimico && tipoProducto.equals("Químico")){ // solo se actualizan los datos del robot Domestico existente
                Quimico quimico = (Quimico) producto;
                producto.setNombreComercial(nombre);
                producto.setConcentracion(Double.parseDouble(concentracion));
                producto.setFechaVencimiento(vencimiento);
                quimico.setTipoAdvertencia(advertencia);
            }else
                if(!tipoActualEsQuimico && tipoProducto.equals("Ecológico")){ // solo se actualizan los datos del robot Industrial existente
                    Ecologico ecologico = (Ecologico) producto;
                    producto.setNombreComercial(nombre);
                    producto.setConcentracion(Double.parseDouble(concentracion));
                    producto.setFechaVencimiento(vencimiento);
                    ecologico.setEtiquetaEco(etiquetaEco);
                }else{
                    // si el tipo SI CAMBIÓ, creo un nuevo robot actual
                    if(tipoProducto.equals("Químico")){
                        producto = new Quimico(advertencia, tipoProducto, nombre, Double.parseDouble(concentracion), vencimiento);
                    }else{
                        producto = new Ecologico(etiquetaEco, tipoProducto, nombre, Double.parseDouble(concentracion), vencimiento);
                    }
                }     
        }
        
        this.confirmado = true;
        this.cerrarVentana();
        
    }
    
    
    @FXML
    private void cancelar(){
        this.cerrarVentana();
    }
    
    private void cerrarVentana(){
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }
    
    
}
