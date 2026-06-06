package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class GestorTaller {

    List<Vehiculo> vehiculos = new ArrayList<>();

    Queue<Vehiculo> pendientes = new LinkedList<>();

    Deque<Vehiculo> historial = new ArrayDeque<>();

    Map<String, Vehiculo> mapaVehiculos = new HashMap<>();
    public void registrarVehiculo(Vehiculo vehiculo) {

        if (mapaVehiculos.containsKey(vehiculo.getPlaca())) {
            throw new IllegalArgumentException("La placa ya existe");
        }

        vehiculos.add(vehiculo);

        pendientes.offer(vehiculo);

        mapaVehiculos.put(
                vehiculo.getPlaca(),
                vehiculo
        );

        System.out.println("Vehículo registrado.");
    }

    public void mostrarVehiculos() {

        vehiculos.forEach(System.out::println);
    }
    public void mostrarPendientes() {

        pendientes.forEach(System.out::println);

        System.out.println("Cantidad: " + pendientes.size());

        System.out.println("Siguiente: " + pendientes.peek());
    }
    public void procesarVehiculo() {

        Vehiculo procesado = pendientes.poll();

        if(procesado == null){
            System.out.println("No hay pendientes");
            return;
        }

        procesado.setEstado("PROCESADO");

        historial.push(procesado);

        System.out.println("Vehículo procesado");
    }
    public void mostrarHistorial() {

        historial.forEach(System.out::println);

        System.out.println("Último procesado: "
                + historial.peek());

        System.out.println("Total: "
                + historial.size());
    }
    public void buscarPorPlaca(String placa) {

        Vehiculo vehiculo = mapaVehiculos.get(placa);

        if(vehiculo == null){
            System.out.println("No encontrado");
        }else{
            System.out.println(vehiculo);
        }
    }
    public void buscarPorMarca(String marca) {

        vehiculos.stream()
                .filter(v ->
                        v.getMarca()
                                .equalsIgnoreCase(marca))
                .forEach(System.out::println);
    }
    public void filtrarPorEstado(String estado) {

        vehiculos.stream()
                .filter(v ->
                        v.getEstado()
                                .equalsIgnoreCase(estado))
                .forEach(System.out::println);
    }
    public void ordenarPorMarca() {

        vehiculos.stream()
                .sorted(
                        Comparator.comparing(
                                Vehiculo::getMarca))
                .forEach(System.out::println);
    }
    public void estadisticas() {

        Map<String, Long> datos =
                vehiculos.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Vehiculo::getEstado,
                                        Collectors.counting()
                                )
                        );

        datos.forEach((k,v) ->
                System.out.println(k + " = " + v));
    }
    public void agruparPorServicio() {

        Map<String,List<Vehiculo>> grupos =
                vehiculos.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Vehiculo::getTipoServicio
                                )
                        );

        grupos.forEach((servicio, lista)->{

            System.out.println("\nServicio: "
                    + servicio);

            lista.forEach(System.out::println);
        });
    }
    public void cancelarVehiculo(String placa){

        Vehiculo vehiculo =
                mapaVehiculos.get(placa);

        if(vehiculo == null){
            System.out.println("No existe");
            return;
        }

        vehiculo.setEstado("CANCELADO");

        pendientes.removeIf(
                v -> v.getPlaca()
                        .equalsIgnoreCase(placa)
        );
    }
    public void deshacerProcesamiento(){

        if(historial.isEmpty()){
            System.out.println("No hay historial");
            return;
        }

        Vehiculo ultimo =
                historial.pop();

        ultimo.setEstado("PENDIENTE");

        pendientes.offer(ultimo);

        System.out.println("Proceso deshecho");
    }
}