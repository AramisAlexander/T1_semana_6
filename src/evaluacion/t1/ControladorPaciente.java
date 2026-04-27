/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacion.t1;

import java.util.ArrayList;

/**
 *
 * @author ALEXANDER
 */
public class ControladorPaciente {
    
    ArrayList<Paciente> listaPacientes = new ArrayList();

    public void agregarPaciente(Paciente p) {
        listaPacientes.add(p);
        System.out.println("Paciente agregado");
    }

    public void listarPacientes() {
        for (int i = 0; i < listaPacientes.size(); i++) {
            
            listaPacientes.get(i).verDatos();
            
        }

    }
    
}
