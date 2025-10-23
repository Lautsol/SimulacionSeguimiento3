package Eventos;
import EstadoDelSistema.EstadoDelSistema;
import Componentes.*;

public abstract class Evento {
	
	private double tiempoQueFaltaParaQueOcurra;
	private double tiempoDeOcurrencia;
	
	public Evento(double saltoDeTiempo) {
		super();
		this.setTiempoQueFaltaParaQueOcurra(saltoDeTiempo);
	}

	public double getTiempoDeOcurrencia() {
		return tiempoDeOcurrencia;
	}
	
	public double getTiempoQueFaltaParaQueOcurra() {
		return tiempoQueFaltaParaQueOcurra;
	}
	
	public void refreshTiempo(double elapsedTime) {
		this.tiempoQueFaltaParaQueOcurra -= elapsedTime;	
	}
	
	public void setTiempoDeOcurrencia(double tiempoDeReloj) {
		this.tiempoDeOcurrencia = tiempoDeReloj;
	}
	
	private void setTiempoQueFaltaParaQueOcurra(double saltoDeTiempo) {
		this.tiempoQueFaltaParaQueOcurra = saltoDeTiempo;
	}

	public abstract void rutinaDeEvento(EstadoDelSistema modelo, ContadorEstadistico contador, ListaDeEventos eventos, LibreriaDeRutinas libreria);

}
