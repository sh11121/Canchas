/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ejemplojdbc;

import controlador.ControladorCancha;
import modelo.CanchaDAO;
import vista.VistaCancha;

/**
 *
 * @author cript
 */
public class Ejemplojdbc {

    public static void main(String[] args) {
        System.out.println("jdbc");
        // 1. Instanciar la Vista
        VistaCancha vista = new VistaCancha();

        // 2. Instanciar el DAO (Modelo)
        CanchaDAO dao = new CanchaDAO();

        // 3. Instanciar el Controlador pasándole la vista y el DAO
        ControladorCancha controlador = new ControladorCancha(vista, dao);

        // 4. Iniciar el proceso de registro
        controlador.registrarNuevaCancha();
        controlador.consultarCancha();
        controlador.actualizarCancha();
        controlador.eliminarCancha();
    }
}
