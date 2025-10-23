package Eventos;

import Componentes.ContadorEstadistico;
import Componentes.LibreriaDeRutinas;
import EstadoDelSistema.EstadoDelSistema;
import EstadoDelSistema.Producto;
import EstadoDelSistema.SolicitudSeguimiento;

public class EventoFinDeLaAtencion extends Evento {

    private SolicitudSeguimiento solicitud;

    public EventoFinDeLaAtencion(Double saltoDeTiempo, SolicitudSeguimiento solicitudProcesada) {
        super(saltoDeTiempo);
        solicitud = solicitudProcesada;
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadorEstadistico contador, ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        
        modelo.actualizarUltimaAtencionServidor(getTiempoDeOcurrencia());
        solicitud.setTiempoFinAtencion(getTiempoDeOcurrencia());
        solicitud.calcularBeneficio();
        contador.sumarBeneficios(solicitud.getBeneficio());
        contador.incrementarSolicitudesAtendidas();
        contador.sumarATiempoTotalDeSolicitudesEnKiosco(solicitud.getTiempoFinAtencion() - solicitud.getTiempoDeArribo());
        modelo.incrementarSolicitudesAtendidasServidor();
        if(solicitud.getProducto() == Producto.BEBIDA_SALUDABLE) contador.incrementarBebidas(solicitud.getCantidadDeProductos());
        else contador.incrementarPanaderia(solicitud.getCantidadDeProductos());

        if(modelo.haySolicitudesEnEspera()) {
            contador.decrementarCola(getTiempoDeOcurrencia());
            System.out.println("Área bajo la cola = " + contador.getAreaBajoCola());
            SolicitudSeguimiento solicitudAProcesar = modelo.desencolarSolicitud();
            solicitudAProcesar.setTiempoInicioAtencion(getTiempoDeOcurrencia());
            EventoFinDeLaAtencion eventoFinDeLaAtencion = new EventoFinDeLaAtencion(libreria.obtenerTiempoServicio(solicitudAProcesar), solicitudAProcesar);
            // EventoFinDeLaAtencion eventoFinDeLaAtencion = new EventoFinDeLaAtencion(8.0, solicitudAProcesar);
            eventos.agregar(eventoFinDeLaAtencion);
        }
        else {
            modelo.desocuparServidor();
        }

        System.out.println("Cantidad de bebidas saludables vendidas: " + contador.cantidadDeBebidasSaludablesVendidas());
        System.out.println("Cantidad de productos de panadería vendidos: " + contador.cantidadDePanaderiaVendida());
        System.out.println("Cantidad de solicitudes atendidas: " + contador.getSolicitudesAtendidas());
        System.out.println("Longitud de la cola = " + contador.getLongitudColaActual());

    }
}
