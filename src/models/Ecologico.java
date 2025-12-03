
package models;


public class Ecologico extends Producto{
    private String etiquetaEco;

    public Ecologico(String etiquetaEco, String tipo, String nombreComercial, double concentracion, String fechaVencimiento) {
        super(tipo, nombreComercial, concentracion, fechaVencimiento);
        this.etiquetaEco = etiquetaEco;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", etiquetaEco=").append(this.etiquetaEco);
        sb.append('}');
        return sb.toString();
    }

    public String getEtiquetaEco() {
        return this.etiquetaEco;
    }

    public void setEtiquetaEco(String etiquetaEco) {
        this.etiquetaEco = etiquetaEco;
    }
    
    
    
}
