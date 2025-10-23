package Componentes;

import EstadoDelSistema.EstadoDelSistema;
import Eventos.ListaDeEventos;

public class RutinaDeInicializacion {

    public void correr(EstadoDelSistema modelo, ListaDeEventos listaDeEventos, RelojDeSimulacion reloj, ContadorEstadistico contador) {
        modelo.inicializar();
        listaDeEventos.inicializar();
        reloj.inicializar();
        contador.inicializar();
    }
}
