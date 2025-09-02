import java.math.BigDecimal;

public class Producto {
    private int idProducto;
    private String nombre; 
    private String descripcion;
    private BigDecimal precio; 
    private int stock;
    private String categoria; 

    public Producto (int idProducto, String nombre, String descripcion, BigDecimal precio, int stock, String categoria ) {

    
    this.idProducto= idProducto;
    this.nombre= nombre;
    this.descripcion= descripcion;
    this.precio= precio;
    this.stock= stock;
    this.categoria= categoria; 


    }


public int getIdProducto () { return idProducto; }
public void setIdProducto ( int idProducto) { this.idProducto= idProducto;}

public String getNombre () { return nombre; }
public void setNombre ( String nombre) { this.nombre= nombre;}

public String getDescripcion () { return descripcion; }
public void setDescripcion (String descripcion) {  this.descripcion= descripcion; }

public BigDecimal getPrecio () {return precio; }
public void setPrecio (BigDecimal precio) { this.precio= precio;}

public int getStock () {return stock; }
public void setStock (int stock) { this.stock= stock;}

public String getCategoria () {return categoria; }
public void setCategoria (String categoria) { this.categoria= categoria;}




public void mostrar () {
    System.out.println("ID: " + idProducto);
                      System.out.println("Nombre: " + nombre);
                       System.out.println("Descripcion: " + descripcion);  
                      System.out.println("Precio: " + precio);
                      System.out.println("Stock: " + stock);
                       System.out.println("Categoria " + categoria);

}

}