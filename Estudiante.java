/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemplo;

/**
 *
 * @author umg
 */
public class Estudiante extends Persona implements Becable {
private String carrera;
private boolean beca;
public Estudiante(String nombre, int edad, String carrera, boolean beca) {
super(nombre, edad);
this.carrera = carrera;
this.beca = beca;
}
@Override
public String mostrarInformacion() {
return "Estudiante: " + nombre + ", Edad: " + edad +
", Carrera: " + carrera +
", ¿Becado?: " + (beca ? "Sí" : "No");
}
@Override
public boolean tieneBeca() {
return beca;
}
}


