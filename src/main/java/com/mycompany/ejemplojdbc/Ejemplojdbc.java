/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ejemplojdbc;

import controlador.ControladorCancha;
import modelo.CanchaDAO;
import vista.VistaCancha;
import java.util.Scanner;

/**
 *
 * @author cript
 */
public class Ejemplojdbc {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VistaCancha vista = new VistaCancha();
        CanchaDAO dao = new CanchaDAO();
        ControladorCancha controlador = new ControladorCancha(vista, dao);
        int option;
        do {
            System.out.println("\nMEnu");
            System.out.println("1. Registrar cancha");
            System.out.println("2.Consultar canchas");
            System.out.println("3.Actualizar Cancha");
            System.out.println("4.Eliminar Cancha");
            System.out.println("0.salir");
            System.out.print("Elige una opcion:");
            option = Integer.parseInt(scanner.nextLine());
            switch (option) {
                case 1:
                    controlador.registrarNuevaCancha();
                    break;
                case 2:
                    controlador.consultarCancha();
                    break;
                case 3:
                    controlador.actualizarCancha();
                    break;
                case 4:
                    controlador.eliminarCancha();
                    break;
                case 0:
                    System.out.println("chao con adios");
                    break;
                default:
                    System.out.println("opcion no valida");
            }

        } while (option != 0);
    }
}
