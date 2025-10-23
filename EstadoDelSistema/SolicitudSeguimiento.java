package EstadoDelSistema;

public class SolicitudSeguimiento{ // Cliente
    private Integer cantidadDeProductos;
    private Producto producto;
    private Double tiempoDeArribo;
    private Double beneficio;
    private Double tiempoInicioAtencion;
    private Double tiempoFinAtencion;
    
    public SolicitudSeguimiento(Double tiempoDeArribo, Producto producto, Integer cantidadDeProductos) {
        this.cantidadDeProductos = cantidadDeProductos;
        this.producto = producto;
        this.tiempoDeArribo = tiempoDeArribo;
    }
    public int getCantidadDeProductos() {
        return cantidadDeProductos;
    }

    public Producto getProducto() {
        return producto;
    }

    public Double getTiempoDeArribo() {
        return tiempoDeArribo;
    }

    public Double calcularBeneficio() {
        beneficio = producto.getBeneficioUnitario() * cantidadDeProductos;
        return beneficio;
    }

    public void setTiempoInicioAtencion(Double tiempo) {
        tiempoInicioAtencion = tiempo;
    }

    public void setTiempoFinAtencion(Double tiempo) {
        tiempoFinAtencion = tiempo;
    }

    public Double getBeneficio() {
        return beneficio;
    }

    public Double getTiempoInicioAtencion() {
        return tiempoInicioAtencion;
    }

    public Double getTiempoFinAtencion() {
        return tiempoFinAtencion;
    }
    
}