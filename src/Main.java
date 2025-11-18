/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author santino
 */
public class Main {
    public static void main(String[] args) {
        
        Empleado empleado1 = new Empleado(1, "Santino del Corro", "Programador", 150000);
        Empleado empleado2 = new Empleado("Federico Torres", "Programador Backend");
        Empleado empleado3 = new Empleado("Santino Rolon", "Programador Frontend");
        
        empleado1.actualizarSalario(20.0); 
        empleado2.actualizarSalario(10000);
        empleado3.actualizarSalario(35.0);
        
        System.out.print(empleado1.toString());
        System.out.print(empleado2.toString());
        System.out.print(empleado3.toString());
        
        Empleado.mostrarTotalEmpleados();
        
        empleado1.setpuesto("Cocinero");
        System.out.print(empleado1.getnombre() + " su nuevo puesto de trabajo es " + empleado1.getpuesto());
        
        Empleado.mostrarTotalEmpleados(); 
        
    }
    
}
