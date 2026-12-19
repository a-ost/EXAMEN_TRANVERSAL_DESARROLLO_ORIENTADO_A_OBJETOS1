package cl.llanquihuetour.gestor.model;

 import cl.llanquihuetour.gestor.model.*;

public class Cliente extends Personas {

    private String correo;
    private String fechas;

    public Cliente(String nombre, String rut, String telefono, String direccion, String correo, String fechas){
        super(nombre, rut, telefono, direccion);
        this.correo = correo;
        this.fechas = fechas;
    }

    public String getCorreo() {return correo;}
    public void setCorreo(String correo) {this.correo = correo;}

    public String getFechas() {return fechas;}
    public void setFechas(String fechas){this.fechas = fechas;}

    @Override
    public void mostrarResumen() {
        System.out.println("[Cliente] " + getNombre() + " | RUT: " + getRut() + " | Correo: " + correo + " | Fechas: " + fechas);


    }

    @Override
    public String toString() {
        return "Cliente{" + super.toString() +
                "correo='" + correo + '\'' +
                ", fechas='" + fechas + '\'' +
                '}';
    }
}

