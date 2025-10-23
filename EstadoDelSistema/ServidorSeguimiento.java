package EstadoDelSistema;

// import java.util.NoSuchElementException;
// import java.util.Optional;

public class ServidorSeguimiento { // Empleada 
	// Optional<SolicitudSeguimiento> solicitudEnProcesamiento; /* Solicitud que está siendo retenida en el servidor. */
	boolean ocupacion;
	private Double tiempoTotalOcupacion;
    private Double tiempoTotalLibre;
    private Double tiempoFinDeUltimaAtencion;
    private Integer cantidadDeSolicitudesAtendidas;

	public ServidorSeguimiento() {
		super();
		// solicitudEnProcesamiento = Optional.empty();
		ocupacion = false;
		tiempoTotalOcupacion = 0.0;
        tiempoTotalLibre = 0.0;
		tiempoFinDeUltimaAtencion = 0.0;
        cantidadDeSolicitudesAtendidas = 0;
	}

	public boolean estaOcupado() {
		// return solicitudEnProcesamiento.isPresent();
		return ocupacion;
	}

	public void atenderSolicitud() {
		// this.solicitudEnProcesamiento = Optional.of(solicitud);
		ocupacion = true;
	}

	/* public SolicitudSeguimiento finalizarAtencionSolicitud(){
		SolicitudSeguimiento solicitudQueSale = solicitudEnProcesamiento.orElseThrow(() -> new NoSuchElementException("No se estaba procesando una solicitud"));
		this.solicitudEnProcesamiento = Optional.empty();
		return solicitudQueSale;
	} */

	public void finalizarAtencionSolicitud() {
		ocupacion = false;
	}

	public void setTiempoFinUltimaAtencion(Double tiempo) {
        tiempoFinDeUltimaAtencion = tiempo;
    }

    public void incrementarTiempoTotalLibre(Double tiempoComienzoAtencion) {
        tiempoTotalLibre += (tiempoComienzoAtencion - tiempoFinDeUltimaAtencion);
    }

    public Double getTiempoTotalLibre() {
        return tiempoTotalLibre;
    }

    public void calcularTiempoTotalOcupacion(Double tiempoOcupado) {
        tiempoTotalOcupacion += tiempoOcupado;
    }

    public void incrementarCantidadSolicitudessAtendidas() {
        cantidadDeSolicitudesAtendidas++;
    }

    public Integer getCantidadDeSolicitudesAtendidas() {
        return cantidadDeSolicitudesAtendidas;
    }

	public boolean getOcupacion() {
		return ocupacion;
	}

}
