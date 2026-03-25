/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;
import conexion.conexion;
import java.util.Scanner;
/**
 *
 * @author camil
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    conexion con=new conexion();
    Scanner sc=new Scanner(System.in);
    /*
    System.out.println(" Digite un nombre: ");
    String nombre=sc.nextLine();
    con.insertarDato(nombre);
    */
    
      /*  con.mostrarDatos();  SE MUESTRA*/

        
      /*  System.out.println(" Digite el ID a borrar: ");
        int id=sc.nextInt();
        con.borrarDotas(id);
        con.mostrarDatos();     BORRAR DATO */
      
      con.mostrarDatos();
      System.out.println(" Ingrese ID: ");
      int id=sc.nextInt();
      System.out.println(" Escribe nuevo nombre a actualizar: ");
      String nombre=sc.next();
      con.actualizarDatos(nombre, id);
      con.mostrarDatos();
      
    }
    
}
