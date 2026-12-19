package cl.llanquihuetour.gestor.model;

public class Proveedor extends  Personas {
    private String tipoServicio;
    private int capacidad;
    private String precioJornada;

    public Proveedor (String nombre, String rut, String telefono, String direccion, String tipoServicio, String precioJornada){
        super(nombre, rut, telefono, direccion);
        this.tipoServicio = tipoServicio;
        this.precioJornada = precioJornada;
    }

    public String getTipoServicio(){return tipoServicio;}
    public void setTipoServicio(String tipoServicio) {this.tipoServicio = tipoServicio;}

    public String getPrecioJornada(){return precioJornada;}
    public void setPrecioJornada(String precioJornada) {this.precioJornada = precioJornada;}

    @Override
    public void mostrarResumen() {
        System.out.println("[Proveedor] " + getNombre() + " | RUT: " + getRut() + " | Tipo de servicio: " + tipoServicio + "Precio por jornada" + precioJornada);
        }

    @Override
    public String toString() {
        return "Proveedor{" + super.toString() +
                "tipoServicio='" + tipoServicio + '\'' +
                ", precioJornada='" + precioJornada + '\'' +
                '}';
    }
}
