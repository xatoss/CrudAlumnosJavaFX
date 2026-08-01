package application.controller;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import java.sql.*;

import application.db.ConexionBD;
import application.model.Alumno;
import javafx.util.Duration;

public class MainController {

	@FXML
	private TextField txtDni;
	@FXML
	private TextField txtNombre;
	@FXML
	private TextField txtEdad;

	@FXML
	private TextField txtBuscar;
	
	@FXML Label statusBar;

	@FXML
	private Button btnInsertar;
	@FXML
	private Button btnModificar;
	@FXML
	private Button btnEliminar;
	@FXML
	private Button btnLimpiar;

	@FXML
	private TableView<Alumno> tabla;
	@FXML
	private TableColumn<Alumno, Integer> colDni;
	@FXML
	private TableColumn<Alumno, String> colNombre;
	@FXML
	private TableColumn<Alumno, Integer> colEdad;

	private ObservableList<Alumno> listaAlumnos = FXCollections.observableArrayList();

	@FXML
	public void initialize() {
		// Conectar columnas con atributos del modelo
		colDni.setCellValueFactory(c -> c.getValue().dniProperty().asObject());
		colNombre.setCellValueFactory(c -> c.getValue().nombreProperty());
		colEdad.setCellValueFactory(c -> c.getValue().edadProperty().asObject());

		// Asignar lista a la tabla
		tabla.setItems(listaAlumnos);

		FilteredList<Alumno> listaFiltrada = new FilteredList<Alumno>(listaAlumnos);

		tabla.setItems(listaFiltrada);
		// Cargar datos al arrancar
		cargarAlumnos();

		// Al seleccionar un alumno en la tabla, rellenar los campos
		tabla.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
			if (newVal != null) {
				txtDni.setText(String.valueOf(newVal.getDni()));
				txtNombre.setText(newVal.getNombre());
				txtEdad.setText(String.valueOf(newVal.getEdad()));
				txtDni.setEditable(false); // el campo DNI no se puede editar
			}
		});

		// aquí filtra la tabla con newVal (lo que el usuario escribe)
		txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {

			listaFiltrada.setPredicate(alumno -> {
				
				if(newVal.isEmpty()) {
					return true;
				}
				return alumno.getNombre().toLowerCase().contains(newVal.toLowerCase());

			});

		});
	}

	private void cargarAlumnos() {

		listaAlumnos.clear();
		String sql = "SELECT * FROM pruebadb";

		try (Connection conn = ConexionBD.getConexion();
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql)) {

			while (rs.next()) {
				int dni = rs.getInt("dni");
				String nombre = rs.getString("nombre");
				int edad = rs.getInt("edad");
				listaAlumnos.add(new Alumno(dni, nombre, edad));
			}
			mostrarEstado("Base de datos cargada");

		} catch (SQLException e) {
			System.out.println("Error al cargar alumnos: " + e.getMessage());
		}

	}

	@FXML
	private void insertarAlumno() {
		try {
			int dni = Integer.parseInt(txtDni.getText());
			String nombre = txtNombre.getText();
			int edad = Integer.parseInt(txtEdad.getText());

			String sql = "INSERT INTO pruebadb VALUES (?, ?, ?)";

			try (Connection conn = ConexionBD.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

				ps.setInt(1, dni);
				ps.setString(2, nombre);
				ps.setInt(3, edad);
				ps.executeUpdate();

				cargarAlumnos(); // refresca la tabla
				limpiarCampos(); // limpia los campos
				mostrarEstado("Alumno añadido correctamente");
;
			}

		} catch (NumberFormatException e) {
			System.out.println("DNI y edad deben ser números");
		} catch (SQLException e) {
			System.out.println("Error al insertar: " + e.getMessage());
		}
	}

	@FXML
	private void modificarAlumno() {
		Alumno seleccionado = tabla.getSelectionModel().getSelectedItem();

		if (seleccionado == null) {
			System.out.println("Selecciona un alumno de la tabla");
			return;
		}

		try {
			String nombre = txtNombre.getText();
			int edad = Integer.parseInt(txtEdad.getText());

			String sql = "UPDATE pruebadb SET nombre = ?, edad = ? WHERE dni = ?";

			try (Connection conn = ConexionBD.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

				ps.setString(1, nombre);
				ps.setInt(2, edad);
				ps.setInt(3, seleccionado.getDni());
				ps.executeUpdate();

				cargarAlumnos();
				limpiarCampos();
				mostrarEstado("Alumno modificado correctamente");

			}

		} catch (NumberFormatException e) {
			System.out.println("La edad debe ser un número");
		} catch (SQLException e) {
			System.out.println("Error al modificar: " + e.getMessage());
		}
	}

	@FXML
	private void eliminarAlumno() {
		Alumno seleccionado = tabla.getSelectionModel().getSelectedItem();

		if (seleccionado == null) {
			System.out.println("Selecciona un alumno de la tabla");
			return;
		}

		String sql = "DELETE FROM pruebadb WHERE dni = ?";

		try (Connection conn = ConexionBD.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, seleccionado.getDni());
			ps.executeUpdate();

			cargarAlumnos();
			limpiarCampos();
			mostrarEstado("Alumno borrado correctamente");


		} catch (SQLException e) {
			System.out.println("Error al eliminar: " + e.getMessage());
		}
	}
	@FXML
	public void exitProgram() {
		Platform.exit();
	}

	@FXML
	public void about() {
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Acerca de");
		alert.setHeaderText("Gestor de Alumnos");
		alert.setContentText("Programa hecho por xatoss ");
		alert.showAndWait();
	}
	
	@FXML
	public void mostrarEstado(String mensaje ) {
		statusBar.setText(mensaje); 
	    PauseTransition pausa = new PauseTransition(Duration.millis(3000));
	    pausa.setOnFinished(e -> statusBar.setText("")); 
	    pausa.play();
	}
	
	@FXML
	private void limpiarCampos() {
		txtDni.clear();
		txtNombre.clear();
		txtEdad.clear();
	}
}