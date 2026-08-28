
package modelo;

public class Reservacion {
    //atributos
    private String fechaEntrada;
    private int cantidadDias;
    private Cliente cliente;
    private Habitacion habitacion;
    private int cantidadReservaciones=0;
    //metodos

    public void setFechaEntrada(String fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public void setCantidadDias(int cantidadDias) {
        this.cantidadDias = cantidadDias;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public void setCantidadReservaciones(int cantidadReservaciones) {
        this.cantidadReservaciones = cantidadReservaciones;
    }

    public String getFechaEntrada() {
        return fechaEntrada;
    }

    public int getCantidadDias() {
        return cantidadDias;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public int getCantidadReservaciones() {
        return cantidadReservaciones;
    }
    
       
    public Reservacion(String fechaEntrada, int cantidadDias, Cliente cliente, Habitacion habitacion) {
        this.fechaEntrada = fechaEntrada;
        this.cantidadDias = cantidadDias;
        this.cliente=cliente;
        this.habitacion=habitacion;
        cantidadReservaciones++;
        
    }   
    
    
    public void mostrarInformacion(){
        System.out.println("Fecha:"+ fechaEntrada);
        System.out.println("Días:"+cantidadDias);
     cliente.mostrarInformacion();
     habitacion.mostrarInformacion();
        
    }
    
    
    
    
}


