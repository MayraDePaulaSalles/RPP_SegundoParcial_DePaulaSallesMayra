
package models;


public class Quimico extends Producto{
    private String tipoAdvertencia;

    public Quimico(String tipoAdvertencia, String tipo, String nombreComercial, double concentracion, String fechaVencimiento) {
        super(tipo, nombreComercial, concentracion, fechaVencimiento);
        this.tipoAdvertencia = tipoAdvertencia;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", tipoAdvertencia=").append(this.tipoAdvertencia);
        sb.append('}');
        return sb.toString();
    }

    public String getTipoAdvertencia() {
        return this.tipoAdvertencia;
    }

    public void setTipoAdvertencia(String tipoAdvertencia) {
        this.tipoAdvertencia = tipoAdvertencia;
    }

    
    
    
}
