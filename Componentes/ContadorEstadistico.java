package Componentes;

public class ContadorEstadistico {

    private Double beneficiosTotales;
    private Integer cantidadDeSolicitudesAtendidas;
    private Double tiempoTotalDeSolicitudesEnKiosco; // va sumando los tiempos de los clientes en el kiosco una vez que salen del sistema
    private Double tasaDeAtencionPorHoraServidor;
    private Double porcentajeTiempoLibreServidor;
    private Integer cantidadBebidas;
    private Integer cantidadPanaderia;
    private double areaBajoCola;
    private double tiempoUltimoCambio;
    private int longitudColaActual;
    private Double longitudPromedioCola;

    public void inicializar() {
        beneficiosTotales = 0.0;
        cantidadDeSolicitudesAtendidas = 0;
        tiempoTotalDeSolicitudesEnKiosco = 0.0;
        cantidadBebidas = 0;
        cantidadPanaderia = 0;
        areaBajoCola = 0.0;
        tiempoUltimoCambio = 0.0;
        longitudColaActual = 0;
    }

    public void sumarBeneficios(Double beneficio) {
        beneficiosTotales += beneficio;
    }

    public Double getBeneficiosTotales() {
        return beneficiosTotales;
    }

    public void incrementarSolicitudesAtendidas() {
        cantidadDeSolicitudesAtendidas++;
    }

    public Integer getSolicitudesAtendidas() {
        return cantidadDeSolicitudesAtendidas;
    }

    public void sumarATiempoTotalDeSolicitudesEnKiosco(Double tiempoClienteEnKiosco) {
        tiempoTotalDeSolicitudesEnKiosco += tiempoClienteEnKiosco;
    }

    public Double calcularTiempoPromedioDeSolicitudesEnKiosco() {
        return tiempoTotalDeSolicitudesEnKiosco/cantidadDeSolicitudesAtendidas;
    }

    public void calcularTasaDeAtencionPorHoraServidor(Integer cantidadSolicitudesAtendidas, Double valorReloj) {
        tasaDeAtencionPorHoraServidor = cantidadDeSolicitudesAtendidas/(valorReloj/60);
    }

    public Double getTasaAtencionPorHoraServidor() {
        return tasaDeAtencionPorHoraServidor;
    }

    public void calcularPorcentajeTiempoLibreServidor(Double tiempoLibre, Double valorReloj) {
        porcentajeTiempoLibreServidor = (tiempoLibre * 100)/valorReloj;
    }

    public Double getPorcentajeTiempoLibreServidor() {
        return porcentajeTiempoLibreServidor;
    }

    public void incrementarBebidas(Integer cantidad) {
        cantidadBebidas += cantidad;
    }

    public Integer cantidadDeBebidasSaludablesVendidas() {
        return cantidadBebidas;
    }

    public void incrementarPanaderia(Integer cantidad) {
        cantidadPanaderia += cantidad;
    }
    
    public Integer cantidadDePanaderiaVendida() {
        return cantidadPanaderia;
    }

    // Llamar cada vez que cambia la cola (arribo o salida)
    public void actualizarCola(double tiempoActual) {
        // Acumulo área: (longitud anterior * tiempo que duró)
        areaBajoCola += longitudColaActual * (tiempoActual - tiempoUltimoCambio);
        // Actualizo momento del cambio
        tiempoUltimoCambio = tiempoActual;
    }

    // Cuando entra alguien a la cola
    public void incrementarCola(double tiempoActual) {
        actualizarCola(tiempoActual);
        longitudColaActual++;
    }

    // Cuando alguien sale de la cola
    public void decrementarCola(double tiempoActual) {
        actualizarCola(tiempoActual);
        longitudColaActual--;
    }

    // Al final de la simulación
    public void calcularLongitudPromedioCola(double tiempoTotalSimulacion) {
        // Asegurarse de sumar el último tramo
        areaBajoCola += longitudColaActual * (tiempoTotalSimulacion - tiempoUltimoCambio);
        longitudPromedioCola = areaBajoCola / tiempoTotalSimulacion;
    }

    public Double getLongitudPromedioCola() {
        return longitudPromedioCola;
    }

    public int getLongitudColaActual() {
        return longitudColaActual;
    }

    public double getAreaBajoCola() {
        return areaBajoCola;
    }

    

}


