import java.time.LocalDate;

public class Pedido {
    private int idPedido;
    private LocalDate fechaPedido;
    private String estadoPedido;
    private int idCliente;
    

    
    public Pedido (int idPedido, LocalDate fechaPedido, String estadoPedido, int idCliente ){

    this.idPedido= idPedido;
    this.fechaPedido= fechaPedido;
    this.estadoPedido= estadoPedido;
    this.idCliente= idCliente;
    }

    public int getIdPedido () {return idPedido; }
    public void setIdPedido (int idPedido ) { this.idPedido= idPedido;}

    public LocalDate getFechaPedido () {return fechaPedido; }
    public void setFechaPedido (LocalDate fechaPedido) {this.fechaPedido= fechaPedido;}


    public String getEstadoPedido () { return estadoPedido; } 
    public void setEstadoPedido (String estadoPedido) {this.estadoPedido= estadoPedido;}


    public int getIdCliente () { return idCliente;}
    public void setIdCliente (int idCliente) { this.idCliente= idCliente;}



    public void mostrar () {
    System.out.println("ID: " + idPedido);
                      System.out.println("FechaPedido: " + fechaPedido); 
                       System.out.println("EstadoPedido: " + estadoPedido);
                       System.out.println("iD: " + idCliente ); 

    }
                       



}
