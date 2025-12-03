
package models;


public abstract class Producto {
    private String tipo;
    private String nombreComercial;
    private double concentracion;
    private String fechaVencimiento;

    public Producto(String tipo, String nombreComercial, double concentracion, String fechaVencimiento) {
        this.tipo = tipo;
        this.nombreComercial = nombreComercial;
        this.concentracion = concentracion;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    

    public String getNombreComercial() {
        return this.nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public double getConcentracion() {
        return this.concentracion;
    }

    public void setConcentracion(double concentracion) {
        this.concentracion = concentracion;
    }

    public String getFechaVencimiento() {
        return this.fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Producto{");
        sb.append("tipo=").append(tipo);
        sb.append(", nombreComercial=").append(nombreComercial);
        sb.append(", concentracion=").append(concentracion);
        sb.append(", fechaVencimiento=").append(fechaVencimiento);
        sb.append('}');
        return sb.toString();
    }

    
    
    @Override
    public boolean equals(Object obj){
        // Compruebo si son el mismo objeto
        if(this == obj){
            return true;
        }
        // Compruebo si el objeto recibido es nulo o de una clase distinta
        if(obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        // Convierto el objeto recibido a Robot
        Producto otroProducto = (Producto) obj;
        
        // Comparo por nro de serie
        return this.nombreComercial.equals(otroProducto.nombreComercial) && 
                this.concentracion == otroProducto.concentracion && this.fechaVencimiento.equals(otroProducto.fechaVencimiento);
        
    }
    
    
    
}
