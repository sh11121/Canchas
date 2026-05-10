/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author cript
 */


import modelo.Cancha;
import modelo.CanchaDAO;
import vista.VistaCancha;

public class ControladorCancha {
    private VistaCancha vista;
    private CanchaDAO modeloDAO;

    // El controlador recibe la vista y el DAO
    public ControladorCancha(VistaCancha vista, CanchaDAO modeloDAO) {
        this.vista = vista;
        this.modeloDAO = modeloDAO;
    }

    // Método que orquesta todo el proceso
    public void registrarNuevaCancha() {
        vista.mostrarMensaje("--- REGISTRO DE NUEVA CANCHA ---");
        
        // 1. Pedir datos a la vista
        String nombre = vista.pedirNombre();
        String deporte = vista.pedirDeporte();
        int capacidad = vista.pedirCapacidad();
        
        // 2. Crear el objeto modelo
        Cancha nuevaCancha = new Cancha(nombre, deporte, capacidad);
        
        // 3. Enviar al DAO para guardar
        boolean exito = modeloDAO.guardarCancha(nuevaCancha);
        
        // 4. Mostrar resultado en la vista
        if (exito) {
            vista.mostrarMensaje("¡La cancha ha sido registrada exitosamente en MySQL!");
        } else {
            vista.mostrarMensaje("Ocurrió un error al intentar registrar la cancha.");
        }
    }
}