package jake.sanchez.controller;

import jake.sanchez.model.Libro;
import jake.sanchez.model.LibroDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.Optional;

public class LibroController {
    @FXML private TableView<Libro> tablaLibros;
    @FXML private TableColumn<Libro, Integer> columnaId;
    @FXML private TableColumn<Libro, String> columnaTitulo;
    @FXML private TableColumn<Libro, String> columnaAutor;
    @FXML private TableColumn<Libro, String> columnaCategoria;
    @FXML private TableColumn<Libro, Integer> columnaAnio;
    @FXML private TableColumn<Libro, Integer> columnaStock;
    @FXML private TextField campoTitulo;
    @FXML private TextField campoAutor;
    @FXML private ComboBox<String> comboCategoria;
    @FXML private TextField campoAnio;
    @FXML private TextField campoStock;

    private final LibroDAO libroDAO = new LibroDAO();
    private final ObservableList<Libro> libros = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        columnaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        columnaTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        columnaAutor.setCellValueFactory(new PropertyValueFactory<>("autor"));
        columnaCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        columnaAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        columnaStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        tablaLibros.setItems(libros);
        comboCategoria.setItems(FXCollections.observableArrayList(
                "Novela", "Ciencia", "Historia", "Tecnología"
        ));

        tablaLibros.getSelectionModel().selectedItemProperty().addListener(
                (observable, anterior, seleccionado) -> mostrarLibro(seleccionado)
        );
        cargarTabla();
    }

    @FXML
    private void guardar() {
        Libro libro = leerFormulario();
        if (libro == null) {
            return;
        }

        try {
            libroDAO.insertar(libro);
            cargarTabla();
            limpiar();
            mostrarMensaje(Alert.AlertType.INFORMATION, "El libro se guardó correctamente.");
        } catch (SQLException e) {
            mostrarError("No se pudo guardar el libro.", e);
        }
    }

    @FXML
    private void actualizar() {
        Libro seleccionado = tablaLibros.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje(Alert.AlertType.WARNING, "Selecciona un libro de la tabla para actualizarlo.");
            return;
        }

        Libro libro = leerFormulario();
        if (libro == null) {
            return;
        }
        libro.setId(seleccionado.getId());

        try {
            libroDAO.actualizar(libro);
            cargarTabla();
            limpiar();
            mostrarMensaje(Alert.AlertType.INFORMATION, "El libro se actualizó correctamente.");
        } catch (SQLException e) {
            mostrarError("No se pudo actualizar el libro.", e);
        }
    }

    @FXML
    private void eliminar() {
        Libro seleccionado = tablaLibros.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje(Alert.AlertType.WARNING, "Selecciona un libro de la tabla para eliminarlo.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Deseas eliminar \"" + seleccionado.getTitulo() + "\"?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }

        try {
            libroDAO.eliminar(seleccionado.getId());
            cargarTabla();
            limpiar();
            mostrarMensaje(Alert.AlertType.INFORMATION, "El libro se eliminó correctamente.");
        } catch (SQLException e) {
            mostrarError("No se pudo eliminar el libro.", e);
        }
    }

    @FXML
    private void limpiar() {
        campoTitulo.clear();
        campoAutor.clear();
        comboCategoria.getSelectionModel().clearSelection();
        campoAnio.clear();
        campoStock.clear();
        tablaLibros.getSelectionModel().clearSelection();
    }

    @FXML
    private void cargarTabla() {
        try {
            libros.setAll(libroDAO.listar());
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar los libros. Verifica la conexión y la base de datos.", e);
        }
    }

    // Lee y valida los campos antes de crear el objeto que usará el DAO.
    private Libro leerFormulario() {
        String titulo = campoTitulo.getText().trim();
        String autor = campoAutor.getText().trim();
        String categoria = comboCategoria.getValue();
        String textoAnio = campoAnio.getText().trim();
        String textoStock = campoStock.getText().trim();

        if (titulo.isEmpty() || autor.isEmpty() || categoria == null
                || textoAnio.isEmpty() || textoStock.isEmpty()) {
            mostrarMensaje(Alert.AlertType.WARNING, "Completa todos los campos.");
            return null;
        }

        try {
            int anio = Integer.parseInt(textoAnio);
            int stock = Integer.parseInt(textoStock);
            return new Libro(0, titulo, autor, categoria, anio, stock);
        } catch (NumberFormatException e) {
            mostrarMensaje(Alert.AlertType.WARNING, "El año y el stock deben ser números enteros.");
            return null;
        }
    }

    private void mostrarLibro(Libro libro) {
        if (libro == null) {
            return;
        }
        campoTitulo.setText(libro.getTitulo());
        campoAutor.setText(libro.getAutor());
        comboCategoria.setValue(libro.getCategoria());
        campoAnio.setText(String.valueOf(libro.getAnio()));
        campoStock.setText(String.valueOf(libro.getStock()));
    }

    private void mostrarMensaje(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle("Gestión de Biblioteca");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarError(String mensaje, SQLException e) {
        mostrarMensaje(Alert.AlertType.ERROR, mensaje + "\nDetalle: " + e.getMessage());
    }
}
