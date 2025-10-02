package co.edu.uniquindio.fx10.controllers;

import co.edu.uniquindio.fx10.App;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Controlador para el Dashboard principal.
 * Actúa como la escena raíz que contiene las demás sub-escenas.
 */
public class DashboardController {

    @FXML
    private VBox contenedorPrincipal;

    /**
     * Provee el contenedor principal para que otros controladores puedan cambiar la vista.
     */
    public VBox getContenedorPrincipal() {
        return contenedorPrincipal;
    }

    /**
     * Maneja el evento de click para cargar la vista de ListadoProducto.
     */
    @FXML
    private void onVerProductos() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/ListadoProducto.fxml"));
            Parent listado = loader.load();

            // CLAVE: Obtiene el controlador de la nueva vista
            ListadoProductoController listadoController = loader.getController();

            // CLAVE: Pasa su propia instancia al nuevo controlador para permitir la navegación de regreso.
            listadoController.setDashboardController(this);

            // Reemplaza el contenido del contenedor principal
            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(listado);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar la vista de productos", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}