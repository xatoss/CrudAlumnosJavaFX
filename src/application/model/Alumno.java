package application.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Alumno {

	private IntegerProperty dni;
	private StringProperty nombre;
	private IntegerProperty edad;

	public Alumno(int dni, String nombre, int edad) {
		this.dni = new SimpleIntegerProperty(dni);
		this.nombre = new SimpleStringProperty(nombre);
		this.edad = new SimpleIntegerProperty(edad);
	}

	public int getDni() {
		return dni.get();
	}

	public void setDni(int dni) {
		this.dni.set(dni);
	}

	public IntegerProperty dniProperty() {
		return dni;
	}

	public String getNombre() {
		return nombre.get();
	}

	public void setNombre(String nombre) {
		this.nombre.set(nombre);
	}

	public StringProperty nombreProperty() {
		return nombre;
	}

	public int getEdad() {
		return edad.get();
	}

	public void setEdad(int edad) {
		this.edad.set(edad);
	}

	public IntegerProperty edadProperty() {
		return edad;
	}
}