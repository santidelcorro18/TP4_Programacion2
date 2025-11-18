/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author santino
 */
public class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario; 
    private static int totalEmpleados = 0; 

    
    Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario; 
        totalEmpleados++; 
    }
    
    Empleado(String nombre, String puesto) {
        id = totalEmpleados + 1;
        this.nombre = nombre;
        this.puesto = puesto;
        salario = 150.000; 
    }
    
    public void actualizarSalario(double porcentaje) {
        salario = salario + (salario * porcentaje/100);
    }
    
    public void actualizarSalario(int cantidad_fija) {
        salario = salario + cantidad_fija;   
    }
    
    public String toString() {
        return "Empleado numero " + id + " Nombre: " + nombre + " Puesto: " + puesto + " Salario: " + salario;
    }
    
    public static void mostrarTotalEmpleados() {
        System.out.print("El total de empleados es: " + totalEmpleados);
    }
    
    public int getid() {
        return id;
    }
    
    public String getnombre() {
        return nombre; 
    }
    
    public void setnombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getpuesto() {
        return puesto;
    }
    
    public void setpuesto(String puesto) {
        this.puesto = puesto;
    }
    
    public double getsalario() {
        return salario;
    }
    
    public void setsalario(double salario) {
        this.salario = salario;
    }
    
    
}
