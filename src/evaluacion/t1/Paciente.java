/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacion.t1;

/**
 *
 * @author ALEXANDER
 */
public class Paciente {
    
    private String nombre;
    private String dni;
    private String tipoSangre;
    private String correo;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    void verDatos(){
        System.out.println("El nombre es: " + this.nombre);
        System.out.println("El DNI es: " + this.dni);
        System.out.println("Su tipo de sangre es: " + this.tipoSangre);
        System.out.println("El DNI es: " + this.correo);
    }
    

    
}
