/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package evaluacion.t1;

import java.util.Scanner;

/**
 *
 * @author ALEXANDER
 */
public class EvaluacionT1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ControladorPaciente c = new ControladorPaciente();
        Paciente p = new Paciente();
        int op;

        do{
            try {
                System.out.println("\nOPCIONES");
                System.out.println("1: Agregar paciente");
                System.out.println("2: Ver pacientes");
                System.out.println("3: Salir");
                System.out.print("Elija una opción: ");
                op = sc.nextInt();
                switch (op) {
                    case 1:
                        System.out.print("Ingrese su nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ingrese su DNI: ");
                        String DNI = sc.nextLine();
                        System.out.print("Ingrese su tipo de sangre: ");
                        String sangre = sc.nextLine();
                        System.out.print("Ingrese su correo: ");
                        String correo = sc.nextLine();
                      
                        p.setNombre(nombre);
                        p.setDni(DNI);
                        p.setTipoSangre(sangre);
                        p.setCorreo(correo);
                        c.agregarPaciente(p);
                        break;
                    case 2:
                        c.listarPacientes();
                        break;
                    case 3:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción inválida");
                        break;
                }
            }catch (Exception e) {
                System.out.println("Ocurrió un error: " + e.getMessage());
                sc.nextLine(); 
                op = 0;
            }
            
        }while(op != 3);
        
    }
}
