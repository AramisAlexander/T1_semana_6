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

 public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    ControladorPaciente c = new ControladorPaciente();
    int op;

    do {
        try {
            System.out.println("\nOPCIONES");
            System.out.println("1: Agregar paciente");
            System.out.println("2: Ver pacientes");
            System.out.println("3: Salir");
            System.out.print("Elija una opción: ");
            op = sc.nextInt();
            sc.nextLine(); 

            switch (op) {
                case 1:
                    Paciente p = new Paciente(); 

                    System.out.print("Ingrese su nombre: ");
                    p.setNombre(sc.nextLine());

                    System.out.print("Ingrese tipo de documento (DNI/CE): ");
                    p.setTipo_doc(sc.nextLine());

                    System.out.print("Ingrese número de documento: ");
                    p.setNumero_identificacion(sc.nextLine());

                    System.out.print("Ingrese tipo de sangre: ");
                    p.setTipoSangre(sc.nextLine());

                    System.out.print("Ingrese correo: ");
                    p.setCorreo(sc.nextLine());

                    System.out.print("Ingrese celular: ");
                    p.setCelular(sc.nextLine());

                    System.out.print("Ingrese alergia: ");
                    p.setAlergia(sc.nextLine());

                    // 🔹 Validaciones
                    p.validarTipoDocumento();
                    p.actualizarContacto();
                    p.emitirAlertas();

                    // 🔹 Guardar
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
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            sc.nextLine(); 
            op = 0;
        }

    } while (op != 3);
}
}
