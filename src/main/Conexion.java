
package main;
// Importa DriverManager
// Permite establecer la conexion con la base de datos.
import java.sql.DriverManager;

// Representa la conexion activa entre Java y MySQL
import java.sql.Connection;

// Permite manejar errores relacionados con la base de datos
import java.sql.SQLException;

// Declaracion de la clase Conexion
// Esta clase se encargara de conectar Java con MySQL
public class Conexion {
    // Variable que almacena el usuario de MySQL
    // Nuestro gestor tiene el usuario de root 
    private static String User = "root";
    // Variable que almacena la contraseña del usuario del MySQL
    private static String Password = "123456789";
    
    /*
    Variable que almacena la URL de conexion a la base de datos
    jdbc:mysql:// indica que se usara MySQL
    localhost indica que MySQL esta en la misma computadora
    3306 es el puerto por defecto de MySQL
    ejemplo1 es el nombre de la base de datos
    */
private static String Url = "jdbc:mysql://localhost:3306/ejemplo1";
/* Metodo publico llamado getConnection
Devuelve un objeto de tipo Connection
Este metodo intenta conectarse a la base de datos
*/
    
    public Connection getConnection(){
        // Se declara una variable llamada conx de tipo Connection
        // Se inicia con null porque todavia no existe una conexion
            Connection conx = null;
            
         // bloque try
         // Aqui se coloca el codigo que puede generar un error
        try{
            /*
            DriverManager intenta establecer la conexion con MySQL
            // Se envian tres datos:
            Url: direccion de la base de datos
            User: usuario de MySQL
            Password: contraseña configurada con Workbech
            */
            conx = (Connection)DriverManager.getConnection(Url, User, Password);
            // Si la conexion fue exitosa
                System.out.println("Conexion Establecida");
                // Bloque catch
                // Se ejecutara si ocurre un error al intentar conectarse a MySQL
        }catch(SQLException e){
            // Mustra un mensaje indicando que hubo error en la conexion
                System.out.println("Error en la Conexion");
        }
        // Devuelve la conexion
        // Si la conexion fue exitosa, devuelve el objeto conx.
        // Si hubo algun error, devuelve null.
        return conx;
    }
}
