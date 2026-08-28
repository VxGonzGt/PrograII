
package app;
import modelo.*;

public class Principal {

    public static void main(String[] args) {
        
        Hotel hotel1=new Hotel("Hotel Mirador Colonial",4);
        Habitacion habitacion1=new Habitacion(301,300,"habitacion301.jpg");
        Habitacion habitacion2=new Habitacion(302,350,"habitacion302.jpg");
        hotel1.agregarHabitacion(habitacion1);
        hotel1.agregarHabitacion(habitacion2);
        
        //cliente//set solo para modificar los datos del cliente
        Cliente cliente1=new Cliente("Carlos Merida","San Marcos","556859587");
        cliente1.setNombre("Pedro Molina");
        cliente1.setDireccion("San Pedro");
        cliente1.setTelefono("77602036");
        
        
        //crear reservacion //set para modificar los datos de la reservacion
        Reservacion reservacion1=new Reservacion("08/08/2026",2,cliente1,habitacion1);
        reservacion1.setFechaEntrada("09/08/2026");
        reservacion1.setCantidadDias(3);
        reservacion1.setCliente(cliente1);
        reservacion1.setHabitacion(habitacion1);
       
        
        System.out.println("INFORMACION DE HOTEL");
        System.out.println("---------------------");
        hotel1.mostrarInformacion();
        reservacion1.mostrarInformacion();
        
     
    }
    
}
