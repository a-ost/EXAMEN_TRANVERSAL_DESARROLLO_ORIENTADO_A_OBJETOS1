package cl.llanquihuetour.gestor.service;

import cl.llanquihuetour.gestor.model.Cliente;
import cl.llanquihuetour.gestor.model.Operador;
import cl.llanquihuetour.gestor.model.Personas;
import cl.llanquihuetour.gestor.model.Proveedor;

import javax.swing.text.AttributeSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Gestor {
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Operador> operadores = new ArrayList<>();
    private final List<Proveedor> proveedores = new ArrayList<>();
    private List<Proveedor> Proveedor;

    public void agregarCliente (List<Cliente> datos) {clientes.addAll(datos);}
    public List<Cliente> listarCliente (){return clientes;}

    public void agregarOperador (List<Operador> datos) {operadores.addAll(datos);}
    public List<Operador> listarOperador() {return operadores;}

    public void agregarProveedor (List<Proveedor>datos) {proveedores.addAll(datos);}
    public List<Proveedor> listarProveedor(){return proveedores;}

    public Personas buscarClientes (String rut) {
        String buscador = rut.trim().replace(".", "");
        for (Cliente c : clientes) {
            if (c.getRut().replace(".", "").equalsIgnoreCase(buscador)) return c;
        }
        return null;
    }

    public Personas buscarOperador (String rut) {
        String buscador = rut.trim().replace(".", "");
        for (Operador o : operadores) {
            if (o.getRut().replace(".", "").equalsIgnoreCase(buscador)) return o;
        }
        return null;
    }
    public Personas buscarProveedor (String rut) {
        String buscador = rut.trim().replace(".", "");
        for (Proveedor p: proveedores) {
            if (p.getRut().replace(".", "").equalsIgnoreCase(buscador)) return p;
        }
        return null;
    }

}

