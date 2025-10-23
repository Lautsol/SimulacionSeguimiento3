package Eventos;

import java.util.LinkedList;
import java.util.List;

public class ListaDeEventos {
	
	protected List<Evento> lista;
	protected Evento primerEvento;
	
	public ListaDeEventos(Evento primerEvento) {
		this.primerEvento = primerEvento;
	}

	public void inicializar() {
		lista = new LinkedList<Evento>();	
		agregar(primerEvento);
	}

	public Evento obtenerMasInminente() {
		if(!lista.isEmpty()) {			
			double menor = lista.get(0).getTiempoQueFaltaParaQueOcurra();
			int subindiceMenor=0;
			Evento masInminente = lista.get(0);
			
			for(int i=1;i<lista.size();i++) {
				if(lista.get(i).getTiempoQueFaltaParaQueOcurra()<menor) {
					subindiceMenor = i;
					menor = lista.get(i).getTiempoQueFaltaParaQueOcurra();
					masInminente = lista.get(i);
				}
			}
			lista.remove(subindiceMenor);
			this.actualizarListado(masInminente.getTiempoQueFaltaParaQueOcurra());
			return masInminente;
		}
		else {
			System.out.println("ERROR: BÚSQUEDA EN LISTA VACÍA.");
			return null;			
		}
	}

	private void actualizarListado(double tiempoTranscurrido) {
		if(!lista.isEmpty()) {			
			for(int i=0;i<lista.size();i++) lista.get(i).refreshTiempo(tiempoTranscurrido);
		}
	}

	public void agregar(Evento nuevoEvento) { 
		lista.add(nuevoEvento);
	}

}
