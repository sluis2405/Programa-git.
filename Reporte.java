import java.math.BigDecimal;

public class Reporte {
    

    private int idReporte;
    private int idUsuario;
    private BigDecimal totalVentas;
    private  boolean metaLograda;
    private String mes;


    public Reporte ( int idReporte, int idUsuario, BigDecimal totalVentas, boolean metaLograda, String mes) {


        this.idReporte= idReporte;
        this.idUsuario= idUsuario;
        this.totalVentas= totalVentas;
        this.metaLograda= metaLograda;
        this.mes= mes;

    }



    public int getIdReporte () { return idReporte;}
    public void setIdReporte ( int idReporte) { this.idReporte= idReporte;}

    public int getIdUsuario () {return idUsuario;}
    public void setIdUsuario ( int idUsuario) { this.idUsuario= idUsuario; }

    public BigDecimal getTotalVentas () { return totalVentas; }
    public void setTotalVentas ( BigDecimal totalVentas) { this.totalVentas= totalVentas; }

    public boolean getMetaLograda () { return metaLograda; }
    public void setMetaLograda ( boolean metaLograda) { this.metaLograda= metaLograda;}

    public String getMes () { return mes; }
    public void setMes ( String mes) { this.mes= mes;} 



}
