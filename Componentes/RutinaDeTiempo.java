package Componentes;

import Eventos.Evento;
import Eventos.ListaDeEventos;

public class RutinaDeTiempo {

    public Evento correr(ListaDeEventos listaDeEventos, RelojDeSimulacion reloj) {
        Evento eventoMasCercano = listaDeEventos.obtenerMasInminente();
        reloj.actualizarValor(eventoMasCercano.getTiempoQueFaltaParaQueOcurra());
        eventoMasCercano.setTiempoDeOcurrencia(reloj.getValor());

        return eventoMasCercano;
    }
}
