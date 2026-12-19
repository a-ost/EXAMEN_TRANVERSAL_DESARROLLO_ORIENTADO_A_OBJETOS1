package cl.llanquihuetour.gestor.app;

import cl.llanquihuetour.gestor.data.Archivo;
import cl.llanquihuetour.gestor.model.Cliente;
import cl.llanquihuetour.gestor.model.Operador;
import cl.llanquihuetour.gestor.model.Personas;
import cl.llanquihuetour.gestor.model.Proveedor;
import cl.llanquihuetour.gestor.model.Registrable;
import cl.llanquihuetour.gestor.service.Gestor;
import cl.llanquihuetour.gestor.util.RutInvalido;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    private static final Path ARCHIVO_REPORTE = Path.of("datos", "resumen_eft.txt");

    public static void main(String[] args) {
        Gestor gestor = new Gestor();
        Archivo archivo = new Archivo();

        cargarDatosDesdeArchivos(gestor, archivo);

        List<Registrable> registros = construirListaPolimorfica(gestor);
        mostrarPolimorfismo(registros);

        ejecutarMenuConsola(gestor);
    }

    private static void cargarDatosDesdeArchivos(Gestor gestor, Archivo archivo) {
        Path clientesPath = Path.of("datos", "clientes.txt");
        Path operadoresPath = Path.of("datos", "operadores.txt");
        Path proveedoresPath = Path.of("datos", "proveedores.txt");

        boolean cargoExterno = false;
        try {
            if (Files.exists(clientesPath)) {
                gestor.agregarCliente(archivo.cargarCliente(clientesPath));
                cargoExterno = true;
            }
            if (Files.exists(operadoresPath)) {
                gestor.agregarOperador(archivo.cargarOperador(operadoresPath));
                cargoExterno = true;
            }
            if (Files.exists(proveedoresPath)) {
                gestor.agregarProveedor(archivo.cargarProveedor(proveedoresPath));
                cargoExterno = true;
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivos externos: " + e.getMessage());
        }

        if (!cargoExterno || gestor.listarCliente().isEmpty()) {
            cargarDatosBase(gestor);
        }
    }

    private static void cargarDatosBase(Gestor gestor) {
        try {
            Cliente c1 = new Cliente(
                    "Elton Perez", "11.111.111-1", "991112222",
                    "Av. Llanquihue 120, Llanquihue", "Eltonperez@gmail.com", "2026-12-20 a 2026-12-25"
            );
            Operador o1 = new Operador(
                    "Fabiola Puentes", "19.234.567-8", "993334444",
                    "Los Alerces 45, Frutillar", "Trekking Volcan", "$85.000"
            );
            Proveedor p1 = new Proveedor(
                    "Buses gatito", "76.123.456-9", "995556666",
                    "Ruta 226 Km 4, Llanquihue", "Transporte", "$240.000"
            );

            gestor.agregarCliente(List.of(c1));
            gestor.agregarOperador(List.of(o1));
            gestor.agregarProveedor(List.of(p1));
        } catch (IllegalArgumentException | RutInvalido e) {
            System.out.println("Error en datos base: " + e.getMessage());
        }
    }

    private static List<Registrable> construirListaPolimorfica(Gestor gestor) {
        List<Registrable> lista = new ArrayList<>();
        for (Personas p : gestor.listarCliente()) {
            if (p instanceof Registrable r) lista.add(r);
        }
        for (Personas p : gestor.listarOperador()) {
            if (p instanceof Registrable r) lista.add(r);
        }
        for (Personas p : gestor.listarProveedor()) {
            if (p instanceof Registrable r) lista.add(r);
        }
        return lista;
    }

    private static void mostrarPolimorfismo(List<Registrable> registros) {
        System.out.println("\n=== (Registrable) ===");
        for (Registrable r : registros) {
            r.mostrarResumen();
            if (r instanceof Cliente c) {
                System.out.println("  [Tipo: Cliente | Correo: " + c.getCorreo() + "]");
            } else if (r instanceof Operador o) {
                System.out.println("  [Tipo: Operador | Servicio: " + o.getServicio() + "]");
            } else if (r instanceof Proveedor p) {
                System.out.println("  [Tipo: Proveedor | Servicio: " + p.getTipoServicio() + "]");
            }
        }
    }

    private static void ejecutarMenuConsola(Gestor gestor) {
        try (Scanner sc = new Scanner(System.in)) {
            int opcion;
            do {
                System.out.println("\n--- MENU CONSOLA LLANQUIHUE TOUR ---");
                System.out.println("1. Listar clientes");
                System.out.println("2. Listar operadores");
                System.out.println("3. Listar proveedores");
                System.out.println("4. Registrar cliente");
                System.out.println("5. Registrar proveedor");
                System.out.println("6. Buscar por RUT");
                System.out.println("7. Exportar resumen a .txt");
                System.out.println("0. Salir");
                System.out.print("Opcion: ");

                String raw = sc.nextLine().trim();
                opcion = raw.matches("-?\\d+") ? Integer.parseInt(raw) : -1;

                switch (opcion) {
                    case 1 -> gestor.listarCliente().forEach(System.out::println);
                    case 2 -> gestor.listarOperador().forEach(System.out::println);
                    case 3 -> gestor.listarProveedor().forEach(System.out::println);
                    case 4 -> registrarClienteConsola(gestor, sc);
                    case 5 -> registrarProveedorConsola(gestor, sc);
                    case 6 -> {
                        System.out.print("Ingrese RUT: ");
                        Personas encontrada = buscarPorRut(gestor, sc.nextLine());
                        System.out.println(encontrada != null ? encontrada : "No encontrado.");
                    }
                    case 7 -> System.out.println(exportarResumenTxt(gestor));
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opcion invalida.");
                }
            } while (opcion != 0);
        }
    }

    private static void registrarClienteConsola(Gestor gestor, Scanner sc) {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("RUT: ");
            String rut = sc.nextLine();
            System.out.print("Telefono: ");
            String telefono = sc.nextLine();
            System.out.print("Direccion: ");
            String direccion = sc.nextLine();
            System.out.print("Correo: ");
            String correo = sc.nextLine();
            System.out.print("Fechas: ");
            String fechas = sc.nextLine();

            Cliente nuevo = new Cliente(nombre, rut, telefono, direccion, correo, fechas);
            gestor.agregarCliente(List.of(nuevo));
            System.out.println("Cliente registrado.");
        } catch (IllegalArgumentException | RutInvalido e) {
            System.out.println("Validacion: " + e.getMessage());
        }
    }

    private static void registrarProveedorConsola(Gestor gestor, Scanner sc) {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("RUT: ");
            String rut = sc.nextLine();
            System.out.print("Telefono: ");
            String telefono = sc.nextLine();
            System.out.print("Direccion: ");
            String direccion = sc.nextLine();
            System.out.print("Tipo de servicio: ");
            String tipo = sc.nextLine();
            System.out.print("Precio por jornada: ");
            String precio = sc.nextLine();

            Proveedor nuevo = new Proveedor(nombre, rut, telefono, direccion, tipo, precio);
            gestor.agregarProveedor(List.of(nuevo));
            System.out.println("Proveedor registrado.");
        } catch (IllegalArgumentException | RutInvalido e) {
            System.out.println("Validacion: " + e.getMessage());
        }
    }

    private static Personas buscarPorRut(Gestor gestor, String rut) {
        Personas p = gestor.buscarClientes(rut);
        if (p != null) return p;
        p = gestor.buscarOperador(rut);
        if (p != null) return p;
        return gestor.buscarProveedor(rut);
    }

    private static String exportarResumenTxt(Gestor gestor) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RESUMEN LLANQUIHUE TOUR ===\n");
        sb.append("Clientes: ").append(gestor.listarCliente().size()).append("\n");
        sb.append("Operadores: ").append(gestor.listarOperador().size()).append("\n");
        sb.append("Proveedores: ").append(gestor.listarProveedor().size()).append("\n");
        
        return sb.toString();
    }
}
