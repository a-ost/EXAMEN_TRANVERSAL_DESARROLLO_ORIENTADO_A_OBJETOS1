package cl.llanquihuetour.gestor.model;

public class Operador extends Personas{
    private String servicio;
    private String tarifa;
    private String idiomas;

    public Operador (String nombre, String rut, String telefono, String direccion, String servicio, String tarifa ){
        super(nombre, rut, telefono, direccion);
        this.servicio = servicio;
        this.tarifa = tarifa;
        this.idiomas = idiomas;
    }

    public String getServicio(){return servicio;}
    public void setServicio(String servicio) {this.servicio = servicio;}

    public String getTarifa() {return tarifa;}
    public void setTarifa(String tarifa) {this.tarifa = tarifa;}

    public String getIdiomas(){return idiomas;}
    public void setIdiomas(String idiomas){this.idiomas = idiomas;}

    @Override
    public String toString() {
        return "Operador{" +
                "servicio='" + servicio + '\'' +
                ", tarifa='" + tarifa + '\'' +
                ", idiomas='" + idiomas + '\'' +
                '}';
    }
}
