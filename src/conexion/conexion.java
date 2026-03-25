/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;
import java.sql.*;

/**
 *
 * @author camil
 */
public class conexion {
    public static final String url="jdbc:postgresql://localhost:5432/company";
  public static final String user="postgres"; 
  public static final String pass="12345";
          
          public Connection getConnection() throws SQLException{
          return DriverManager.getConnection(url,user,pass);
          }
      public void insertarDato(String nombre){
      String sql="INSERT INTO empleado(nombre) VALUES(?)";
      try (Connection conn=getConnection();
              PreparedStatement ps=conn.prepareStatement(sql);)
      {
      ps.setString(1, nombre);
      ps.executeUpdate();
      System.out.println("Datos guardados.");
      }
      catch (SQLException e){
      System.out.println(" Error: "+e);
      }
      }
    
      public void mostrarDatos(){
      String sql = "SELECT * FROM empleado";
      try(Connection conn=getConnection();
              PreparedStatement ps=conn.prepareStatement(sql)){
      ResultSet rs=ps.executeQuery();
      while(rs.next()){
      int id=rs.getInt(1);
      String nombre= rs.getString(2);
      System.out.println("ID "+id+" Nombre: "+nombre);
      }
      }
      catch(SQLException e){
          System.out.println(" Error mi perro: "+e);
      }
      }
      
      
      public void borrarDotas(int id){
          String sql = "DELETE FROM empleado WHERE id_e=?";
      try(Connection conn=getConnection();
              PreparedStatement ps=conn.prepareStatement(sql)){
      ps.setInt(1, id);
      ps.executeUpdate();
      System.out.println(" Datos borrados");
      }
      catch(SQLException e){
          System.out.println(" Error mi perro: "+e);
      }   
      }
      
      
      public void actualizarDatos(String nombre, int id){
String sql = "UPDATE empleado empleado SET nombre=? WHERE id_e=? ";
      try(Connection conn=getConnection();
              PreparedStatement ps=conn.prepareStatement(sql)){
      ps.setString(1, nombre);
      ps.setInt(2, id);
      ps.executeUpdate();
      System.out.println(" DELE GUAYA SOCIO. ");
      

      }
      catch(SQLException e){
          System.out.println(" Error mi perro: "+e);
      }
}
      
}
