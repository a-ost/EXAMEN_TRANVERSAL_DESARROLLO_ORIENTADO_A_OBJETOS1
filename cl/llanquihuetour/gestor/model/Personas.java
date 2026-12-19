package cl.llanquihuetour.gestor.model;

public class Personas implements Registrable {
    private String nombre = "";
    private String rut = "";
    private String telefono = "";
    private String direccion = "" ;

    public Personas(String nombre, String rut, String telefono, String direccion){
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;
        this.direccion = direccion;

    }

    public Personas() {
    }

    public String getNombre (){return nombre; }
    public void setNombre (String nombre) { this.nombre = nombre;}

    public String getRut (){return rut;}
    public void setRut (String rut) {this.rut = rut;}

    public String getTelefono () {return telefono;}
    public void setTelefono (String telefono) { this.telefono = telefono;}

    public String getDireccion (){return direccion;}
    public void setDireccion (String direccion) {this.direccion = direccion;}

    @Override
    public String toString() {
        return "Personas{" +
                "nombre='" + nombre + '\'' +
                ", rut='" + rut + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }

    @Override
    public void mostrarResumen() {
        System.out.println("[Persona] " + getNombre() + " | RUT: " + getRut() + " | Telefono: " + telefono + "| Direccion: " + direccion);
    }


}

