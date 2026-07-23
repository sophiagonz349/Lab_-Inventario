package controlador;

import java.util.List;
import java.util.Scanner;
import modelo.Activo;
import modelo.Hardware;
import modelo.Licencia;
import modelo.Periferico;
import persistencia.ActivoDAO;
import servicios.ServicioActivo;

public class Menu {

    private final Scanner sc = new Scanner(System.in);
    private final ActivoController controller;

    public Menu() {
        
        ServicioActivo servicio = new ServicioActivo(new ActivoDAO());
        this.controller = new ActivoController(servicio);
    }

    public void iniciar() {
        int opcion = 0;

        do {
            System.out.println("\n==============================");
            System.out.println("   LAB - INVENTARIO (UTPL)");
            System.out.println("==============================");
            System.out.println("1. Registrar activo");
            System.out.println("2. Listar activos");
            System.out.println("3. Actualizar activo");
            System.out.println("4. Eliminar activo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> registrar();
                case 2 -> listar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 5 -> System.out.println("Gracias por usar Lab-Inventario.");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }

    private void registrar() {
        System.out.println("\n--- REGISTRAR ACTIVO ---");
        System.out.println("Tipo: 1. Hardware | 2. Periférico | 3. Licencia");
        System.out.print("Seleccione tipo: ");
        int tipo = Integer.parseInt(sc.nextLine());

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        System.out.print("Valor base: ");
        double valor = Double.parseDouble(sc.nextLine());

        Activo activo = crearInstanciaActivo(0, tipo, nombre, marca, valor);

        if (activo != null) {
            controller.registrarActivo(activo);
        } else {
            System.out.println("Tipo de activo no válido.");
        }
    }

    private void listar() {
        System.out.println("\n--- LISTA DE ACTIVOS Y MANTENIMIENTO ---");
        List<Activo> lista = controller.listarActivos();

        if (lista.isEmpty()) {
            System.out.println("No existen activos registrados.");
            return;
        }

        for (Activo a : lista) {
            System.out.println("--------------------------------");
            System.out.println("ID: " + a.getId());
            System.out.println("Tipo: " + a.getClass().getSimpleName());
            System.out.println("Nombre: " + a.getNombre());
            System.out.println("Marca: " + a.getMarca());
            System.out.println("Valor: $" + a.getValor());
            System.out.println("Costo Mant. Preventivo: $" + a.calcularMantenimiento());
        }
    }

    private void actualizar() {
        System.out.println("\n--- ACTUALIZAR ACTIVO ---");
        System.out.print("ID del activo a modificar: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.println("Nuevo Tipo: 1. Hardware | 2. Periférico | 3. Licencia");
        System.out.print("Seleccione tipo: ");
        int tipo = Integer.parseInt(sc.nextLine());

        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Nueva marca: ");
        String marca = sc.nextLine();

        System.out.print("Nuevo valor: ");
        double valor = Double.parseDouble(sc.nextLine());

        Activo activo = crearInstanciaActivo(id, tipo, nombre, marca, valor);

        if (activo != null) {
            controller.actualizarActivo(activo);
        } else {
            System.out.println("Tipo de activo no válido.");
        }
    }

    private void eliminar() {
        System.out.println("\n--- ELIMINAR ACTIVO ---");
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());

        controller.eliminarActivo(id);
    }

    private Activo crearInstanciaActivo(int id, int tipo, String nombre, String marca, double valor) {
        return switch (tipo) {
            case 1 -> new Hardware(id, nombre, marca, valor);
            case 2 -> new Periferico(id, nombre, marca, valor);
            case 3 -> new Licencia(id, nombre, marca, valor);
            default -> null;
        };
    }
}