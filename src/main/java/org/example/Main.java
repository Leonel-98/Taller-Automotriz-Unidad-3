package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GestorTaller gestor =
                new GestorTaller();

        int opcion;

        do {

            System.out.println("\n===== TALLER AUTOMOTRIZ =====");
            System.out.println("1. Registrar Vehiculo");
            System.out.println("2. Ver Vehiculos");
            System.out.println("3. Ver Pendientes");
            System.out.println("4. Procesar Vehiculo");
            System.out.println("5. Ver Historial");
            System.out.println("6. Buscar por Placa");
            System.out.println("7. Estadisticas");
            System.out.println("8. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion){

                case 1:

                    System.out.print("Placa: ");
                    String placa = sc.nextLine();

                    System.out.print("Propietario: ");
                    String propietario = sc.nextLine();

                    System.out.print("Marca: ");
                    String marca = sc.nextLine();

                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();

                    System.out.print("Servicio: ");
                    String servicio = sc.nextLine();

                    Vehiculo v =
                            new Vehiculo(
                                    placa,
                                    propietario,
                                    marca,
                                    modelo,
                                    servicio,
                                    "PENDIENTE"
                            );

                    gestor.registrarVehiculo(v);
                    break;

                case 2:
                    gestor.mostrarVehiculos();
                    break;

                case 3:
                    gestor.mostrarPendientes();
                    break;

                case 4:
                    gestor.procesarVehiculo();
                    break;

                case 5:
                    gestor.mostrarHistorial();
                    break;

                case 6:
                    System.out.print("Placa: ");
                    gestor.buscarPorPlaca(
                            sc.nextLine());
                    break;

                case 7:
                    gestor.estadisticas();
                    break;
            }

        } while(opcion != 8);
    }
}