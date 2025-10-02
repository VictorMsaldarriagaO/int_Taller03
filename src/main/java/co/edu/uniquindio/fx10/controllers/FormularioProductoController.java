package co.edu.uniquindio.fx10.controllers;

import co.edu.uniquindio.fx10.App;
import co.edu.uniquindio.fx10.models.Producto;
import co.edu.uniquindio.fx10.repositories.ProductoRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Controlador para el formulario de creación de productos.
 */
public class FormularioProductoController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;

    private ProductoRepository productoRepository;

    // Referencia al controlador ListadoProducto para poder regresar y actualizar la tabla.
    private ListadoProductoController listadoProductoController;
    private VBox contenedorPrincipal;

    @FXML
    public void initialize() {
        productoRepository = ProductoRepository.getInstancia();
    }

    /**
     * CLAVE: Recibe la referencia del ListadoProductoController.
     */
    public void setListadoProductoController(ListadoProductoController listadoProductoController) {
        this.listadoProductoController = listadoProductoController;
        // Obtenemos el contenedor principal del Dashboard a través del ListadoController
        this.contenedorPrincipal = listadoProductoController.dashboardController.getContenedorPrincipal();
    }

    /**
     * Maneja el evento de guardar producto
     */
    @FXML
    private void onGuardarProducto() {
        if (!validarCampos()) {
            return;
        }

        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());

            if (productoRepository.buscarPorCodigo(codigo) != null) {
                mostrarAlerta("Error", "Ya existe un producto con ese código", Alert.AlertType.ERROR);
                return;
            }

            Producto nuevoProducto = new Producto(codigo, nombre, descripcion, precio, stock);
            productoRepository.agregarProducto(nuevoProducto);

            mostrarAlerta("Éxito", "Producto creado correctamente", Alert.AlertType.INFORMATION);

            // Volver a la vista de listado
            volverAListado();

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "El precio y stock deben ser valores numéricos válidos", Alert.AlertType.ERROR);
        }
    }

    /**
     * Maneja el evento de cancelar (funciona como botón de regreso)
     */
    @FXML
    private void onCancelar() {
        volverAListado();
    }

    /**
     * Vuelve a la vista de listado de productos
     */
    private void volverAListado() {
        if (listadoProductoController == null || contenedorPrincipal == null) {
            mostrarAlerta("Error Interno", "No se pudo volver. Falta referencia al controlador de listado.", Alert.AlertType.ERROR);
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/ListadoProducto.fxml"));
            Parent listado = loader.load();

            // Reemplaza el contenido
            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(listado);

            // CLAVE: Llama al método de actualización del controlador de listado
            listadoProductoController.cargarProductos();

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo volver al listado", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    // ... (validarCampos y mostrarAlerta, omitidos por brevedad pero deben estar) ...
    private boolean validarCampos() {
        // Implementación de la validación
        return !(txtCodigo.getText().trim().isEmpty() ||
                txtNombre.getText().trim().isEmpty() ||
                txtDescripcion.getText().trim().isEmpty() ||
                txtPrecio.getText().trim().isEmpty() ||
                txtStock.getText().trim().isEmpty());
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}