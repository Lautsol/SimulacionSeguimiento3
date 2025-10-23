package EstadoDelSistema;

public class EstadoDelSistema {

    ServidorSeguimiento servidor;
    ColaDeSolicitudesSeguimiento cola;

    public void inicializar() {
        servidor = new ServidorSeguimiento();
        cola = new ColaDeSolicitudesSeguimiento();
    }

    public void atenderSolicitud() {
        servidor.atenderSolicitud();
    }

    public void desocuparServidor() {
        servidor.finalizarAtencionSolicitud();
    }

    public boolean estaOcupadoElServidor() {
        return servidor.getOcupacion();
    }

    public void encolarSolicitud(SolicitudSeguimiento solicitud) {
        cola.encolarSolicitud(solicitud);
    }

    public SolicitudSeguimiento desencolarSolicitud() {
        return cola.solicitudPrioritaria();
    }

    public boolean haySolicitudesEnEspera() {
        return cola.getCantSolicitudesEsperando() > 0;
    }

    public void actualizarTiempoLibreServidor(Double tiempo) {
        servidor.incrementarTiempoTotalLibre(tiempo);
    }

    public void actualizarUltimaAtencionServidor(Double tiempo) {
        servidor.setTiempoFinUltimaAtencion(tiempo);
    }

    public void incrementarSolicitudesAtendidasServidor() {
        servidor.incrementarCantidadSolicitudessAtendidas();
    }

    public Integer obtenerSolicitudesAtendidasServidor() {
        return servidor.getCantidadDeSolicitudesAtendidas();
    }

    public Double obtenerTiempoLibreServidor() {
        return servidor.getTiempoTotalLibre();
    }
}
