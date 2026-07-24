package controlador;


import java.util.List;
import java.util.Scanner;

import modelo.Activo;
import modelo.Hardware;
import modelo.Licencia;
import modelo.Periferico;


public class Menu {


    private final Scanner sc = new Scanner(System.in);

    private final ActivoController controller;



    public Menu(ActivoController controller){

        this.controller = controller;

    }



    public void iniciar(){

        int opcion;


        do{

            System.out.println("\n==========================");
            System.out.println("   LAB - INVENTARIO UTPL");
            System.out.println("==========================");
            System.out.println("1. Registrar activo");
            System.out.println("2. Listar activos");
            System.out.println("3. Actualizar activo");
            System.out.println("4. Eliminar activo");
            System.out.println("5. Salir");


            System.out.print("Seleccione opción: ");


            opcion =
            Integer.parseInt(sc.nextLine());



            switch(opcion){

                case 1 -> registrar();

                case 2 -> listar();

                case 3 -> actualizar();

                case 4 -> eliminar();

                case 5 ->
                System.out.println("Fin del sistema");


                default ->
                System.out.println("Opción incorrecta");

            }



        }while(opcion != 5);


    }



    private void registrar(){


        System.out.println("\n--- Registrar Activo ---");


        System.out.println(
        "1 Hardware");
        System.out.println(
        "2 Periferico");
        System.out.println(
        "3 Licencia");


        System.out.print("Tipo: ");

        int tipo =
        Integer.parseInt(sc.nextLine());


        System.out.print("Nombre: ");

        String nombre =
        sc.nextLine();



        System.out.print("Marca: ");

        String marca =
        sc.nextLine();



        System.out.print("Valor: ");

        double valor =
        Double.parseDouble(sc.nextLine());



        Activo activo =
        crearActivo(
        0,
        tipo,
        nombre,
        marca,
        valor);



        if(activo != null){

            controller.registrarActivo(activo);

        }


    }




    private void listar(){


        List<Activo> lista =
        controller.listarActivos();



        for(Activo a: lista){


            System.out.println("--------------------");

            System.out.println(
            "ID: "+a.getId());


            System.out.println(
            "Tipo: "
            +a.getClass().getSimpleName());


            System.out.println(
            "Nombre: "
            +a.getNombre());


            System.out.println(
            "Marca: "
            +a.getMarca());


            System.out.println(
            "Valor: "
            +a.getValor());


            System.out.println(
            "Mantenimiento: "
            +a.calcularMantenimiento());


        }

    }




    private void actualizar(){


        System.out.print("ID: ");

        int id =
        Integer.parseInt(sc.nextLine());



        System.out.print("Nombre: ");

        String nombre =
        sc.nextLine();



        System.out.print("Marca: ");

        String marca =
        sc.nextLine();



        System.out.print("Valor: ");

        double valor =
        Double.parseDouble(sc.nextLine());



        Activo activo =
        new Hardware(
        id,
        nombre,
        marca,
        valor);



        controller.actualizarActivo(activo);


    }




    private void eliminar(){


        System.out.print("ID: ");

        int id =
        Integer.parseInt(sc.nextLine());



        controller.eliminarActivo(id);


    }




    private Activo crearActivo(
            int id,
            int tipo,
            String nombre,
            String marca,
            double valor){


        return switch(tipo){

            case 1 ->
            new Hardware(
            id,nombre,marca,valor);



            case 2 ->
            new Periferico(
            id,nombre,marca,valor);



            case 3 ->
            new Licencia(
            id,nombre,marca,valor);



            default ->
            null;


        };


    }

}