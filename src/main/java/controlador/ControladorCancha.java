/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author cript
 */


import java.util.List;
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
    public void consultarCancha(){
    List<Cancha> canchas=modeloDAO.obtenerTodas();
    vista.mostrarCanchas(canchas);
    }
    public void actualizarCancha() {
        vista.mostrarMensaje("actualizar cancha");
        String nombre = vista.pedirNombre();
        int nuevaCapacidad = vista.pedirNuevaCapacidad();
        boolean exito = modeloDAO.atualzarCapacidad(nombre, nuevaCapacidad);
        if (exito) {
            vista.mostrarMensaje("cancha actualizada correctamente");
            
        } else {
            vista.mostrarMensaje("No se encontro al cancha");
        }
    }
    public void eliminarCancha() {
        vista.mostrarMensaje("elimiar cancha");
        String nombre = vista.pedirNombre();
        boolean exito = modeloDAO.eimianrCancha(nombre);
        if (exito) {
            vista.mostrarMensaje("cancha eliminada");
        } else {
            vista.mostrarMensaje("no se encontro la cancha");
        }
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