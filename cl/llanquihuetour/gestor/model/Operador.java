package cl.llanquihuetour.gestor.model;

public class Operador extends Personas{
    private String servicio;
    private String tarifa;

    public Operador (String nombre, String rut, String telefono, String direccion, String servicio, String tarifa ){
        super(nombre, rut, telefono, direccion);
        this.servicio = servicio;
        this.tarifa = tarifa;
    }

    public String getServicio(){return servicio;}
    public void setServicio(String servicio) {this.servicio = servicio;}

    public String getTarifa() {return tarifa;}
    public void setTarifa(String tarifa) {this.tarifa = tarifa;}


    @Override
    public void mostrarResumen() {
        System.out.println("[Operadpr] " + getNombre() + " | RUT: " + getRut() + " | Servicio: " + servicio + " | Tarfia: " + tarifa);


    }
    @Override
    public String toString() {
        return "Operador{" +
                super.toString() +
                "servicio='" + servicio + '\'' +
                ", tarifa='" + tarifa + '\'' +
                '}';
    }
}
