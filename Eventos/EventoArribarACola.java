package Eventos;

import Componentes.ContadorEstadistico;
import Componentes.LibreriaDeRutinas;
import EstadoDelSistema.EstadoDelSistema;
import EstadoDelSistema.Producto;
import EstadoDelSistema.SolicitudSeguimiento;

public class EventoArribarACola extends Evento {

    public EventoArribarACola(Double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadorEstadistico contador, ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        
        // Setear próximo arribo
        EventoArribarACola proximoEvento = new EventoArribarACola(libreria.obtenerTiempoArribo());
        // EventoArribarACola proximoEvento = new EventoArribarACola(10.0);
        eventos.agregar(proximoEvento);

        // Generar producto y cantidad y procesar arribo actual
        Producto productoSolicitud = libreria.obtenerProducto();
        Integer cantidad = libreria.obtenerCantidadProducto(productoSolicitud);
        SolicitudSeguimiento solicitudAProcesar = new SolicitudSeguimiento(getTiempoDeOcurrencia(), productoSolicitud, cantidad);
        // SolicitudSeguimiento solicitudAProcesar = new SolicitudSeguimiento(getTiempoDeOcurrencia(), Producto.BEBIDA_SALUDABLE, 2);
        
        if(modelo.estaOcupadoElServidor()) {
            contador.incrementarCola(getTiempoDeOcurrencia());
            System.out.println("Área bajo la cola = " + contador.getAreaBajoCola());
            modelo.encolarSolicitud(solicitudAProcesar);
        }
        else {
            modelo.atenderSolicitud();
            solicitudAProcesar.setTiempoInicioAtencion(getTiempoDeOcurrencia());
            modelo.actualizarTiempoLibreServidor(getTiempoDeOcurrencia());

            System.out.println("Producto en caja: " + solicitudAProcesar.getProducto());
            System.out.println("Cantidad de producto en caja: " + solicitudAProcesar.getCantidadDeProductos());

            // Programar evento de fin de atención
            EventoFinDeLaAtencion eventoFinDeAtencion = new EventoFinDeLaAtencion(libreria.obtenerTiempoServicio(solicitudAProcesar), solicitudAProcesar);
            // EventoFinDeLaAtencion eventoFinDeAtencion = new EventoFinDeLaAtencion(8.0, solicitudAProcesar);
            eventos.agregar(eventoFinDeAtencion);
        }

        System.out.println("Longitud de la cola = " + contador.getLongitudColaActual());

    }


}
