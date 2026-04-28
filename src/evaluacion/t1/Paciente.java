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
    private String tipo_doc;
    private String numero_identificacion;
    private String fecha_nacimiento;
    private String alergia;
    private String tipoSangre;
    private String correo;
    private String celular;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo_doc() {
        return tipo_doc;
    }

    public void setTipo_doc(String tipo_doc) {
        this.tipo_doc = tipo_doc;
    }

    public String getNumero_identificacion() {
        return numero_identificacion;
    }

    public void setNumero_identificacion(String numero_identificacion) {
        
        this.numero_identificacion = numero_identificacion;
    }

    public String getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(String fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public String getAlergia() {
        return alergia;
    }

    public void setAlergia(String alergia) {
        this.alergia = alergia;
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

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

  
    
    void verDatos(){
        System.out.println("El nombre es: " + this.nombre);
        System.out.println("El tipo de documento es: " + this.tipo_doc);
        System.out.println("El numero de identificacion es: " + this.numero_identificacion);
        System.out.println("Su tipo de sangre es: " + this.tipoSangre);
        System.out.println("El DNI es: " + this.correo);
    }
    void validarTipoDocumento()
    {
         if (tipo_doc == null || numero_identificacion == null){
             System.out.println("Datos incompletos.");
         }
         if((tipo_doc.equals("DNI") && numero_identificacion.length() == 8) ||
            (tipo_doc.equals("CE") && numero_identificacion.length() == 9)){
             System.out.println("Valido");   
         }else {
        System.out.println(" inválido.");
        }
             
        
        
    }
    void actualizarContacto()
    {
        if (celular != null && celular.length() == 9) {
        System.out.println("Celular válido.");
        } else {
        System.out.println("Celular inválido. Debe tener 9 dígitos.");
        }

        if (correo != null && correo.length() > 10) {
        System.out.println("Correo válido.");
        } else {
        System.out.println("Correo inválido.");
        }
    }
    void emitirAlertas(){
        if (alergia != null) {
        System.out.println("ALERTA: El paciente es alérgico a: " + alergia);
        } else {
        System.out.println("Sin alergias registradas.");
        }
    }
    

    
}
