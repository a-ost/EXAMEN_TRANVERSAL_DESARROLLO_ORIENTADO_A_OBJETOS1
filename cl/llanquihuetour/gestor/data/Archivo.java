package cl.llanquihuetour.gestor.data;

import cl.llanquihuetour.gestor.model.Cliente;
import cl.llanquihuetour.gestor.model.Operador;
import cl.llanquihuetour.gestor.model.Proveedor;
import cl.llanquihuetour.gestor.util.RutInvalido;
import cl.llanquihuetour.gestor.service.Gestor;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Archivo {

    public List<Cliente> cargarCliente(Path ruta) throws IOException {
        List<Cliente> resultado = new ArrayList<>();
        List<String> filas = Files.readAllLines(ruta, StandardCharsets.UTF_8);
        for (int i = 1; i < filas.size(); i++){
            if (filas.get(i).isBlank()) continue;
            String [] d = filas.get(i).split(",");
            try {
                if (d.length != 6) throw new IllegalArgumentException("Colimnas incorrectas");
                String rut = validarRut(d[1].trim());
                resultado.add(new Cliente(d[0].trim(),rut, d[2].trim(), d[3].trim(), d[4].trim(), d[5].trim() ));
            }catch (IllegalArgumentException | RutInvalido error){
                System.out.println();

            }
        }
        return resultado;
    }
    public List<Operador> cargarOperador(Path ruta) throws IOException {
        List<Operador> resultado = new ArrayList<>();
        List<String> filas = Files.readAllLines(ruta, StandardCharsets.UTF_8);
        for (int i = 1; i < filas.size(); i++){
            if (filas.get(i).isBlank()) continue;
            String [] d = filas.get(i).split(",");
            try {
                if (d.length != 6) throw new IllegalArgumentException("Columnas incorrectas");
                String rut = validarRut(d[1].trim());
                resultado.add(new Operador(d[0].trim(),rut, d[2].trim(), d[3].trim(), d[4].trim(), d[5].trim() ));
            }catch (IllegalArgumentException | RutInvalido error){
                System.out.println();

            }
        }
        return resultado;
    }



    public List<Proveedor> cargarProveedor(Path ruta) throws IOException {
        List<Proveedor> resultado = new ArrayList<>();
        List<String> filas = Files.readAllLines(ruta, StandardCharsets.UTF_8);
        for (int i = 1; i < filas.size(); i++){
            if (filas.get(i).isBlank()) continue;
            String [] d = filas.get(i).split(",");
            try {
                if (d.length != 6) throw new IllegalArgumentException("Colimnas incorrectas");
                String rut = validarRut(d[1].trim());
                resultado.add(new Proveedor(d[0].trim(),rut, d[2].trim(), d[3].trim(), d[4].trim(), d[5].trim() ));
            }catch (IllegalArgumentException | RutInvalido error){
                System.out.println();

            }
        }
        return resultado;
    }

    public List<Cliente> leerClientesXlsx(String rutaExcel, String clientes) {
        return null;
    }

    public List<Operador> leerOperadoresXlsx(String rutaExcel, String operadores) {
        return null;
    }

    public List<Proveedor> leerProveedoresXlsx(String rutaExcel, String proveedores) {
        return null;
    }

    public List<Cliente> leerClientesCsv(String s) {
        return null;
    }
    private String validarRut(String trim) {
        return null;
    }
}
