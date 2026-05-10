/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author cript
 */


import java.util.Scanner;
import java.util.List;
import modelo.Cancha;

public class VistaCancha {
    private Scanner scanner;

    public VistaCancha() {
        scanner = new Scanner(System.in);
    }
    public void mostrarCanchas(List<Cancha> canchas) {
        System.out.println("canchas registradas");
        if (canchas.isEmpty()) {
            System.out.println("No hay canchas registradas");
        } else {
            for (Cancha c : canchas) {
                System.out.println("nombre" + c.getNombre() + "deporte" + c.getDeporte() + "Capacidad" + c.getCapacidad());
            }
        }
    }
    public int pedirNuevaCapacidad(){
    System.out.print("ingrese la nueva capacidad:");
    return Integer.parseInt(scanner.nextLine());
    }

    public String pedirNombre() {
        System.out.print("Ingrese el nombre de la cancha: ");
        return scanner.nextLine();
    }

    public String pedirDeporte() {
        System.out.print("Ingrese el deporte (ej. Fútbol, Tenis): ");
        return scanner.nextLine();
    }

    public int pedirCapacidad() {
        System.out.print("Ingrese la capacidad (número de jugadores): ");
        return Integer.parseInt(scanner.nextLine());
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(">>> " + mensaje);
    }
}