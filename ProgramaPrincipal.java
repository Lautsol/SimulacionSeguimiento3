import Componentes.ContadorEstadistico;
import Componentes.GeneradorDeReportes;
import Componentes.LibreriaDeRutinas;
import Componentes.RelojDeSimulacion;
import Componentes.RutinaDeInicializacion;
import Componentes.RutinaDeTiempo;
import EstadoDelSistema.EstadoDelSistema;
import Eventos.Evento;
import Eventos.EventoArribarACola;
import Eventos.ListaDeEventos;

public class ProgramaPrincipal {

	private static EstadoDelSistema modelo;		
	private static ContadorEstadistico contador;
	private static GeneradorDeReportes reporte;
	private static LibreriaDeRutinas libreria;
	private static ListaDeEventos eventos;
	
	public static void main(String[] args) {

		crearComponentesDependientes();
		
		//Creación de los componentes generales.
		RutinaDeInicializacion inicializacion = new RutinaDeInicializacion();
		RutinaDeTiempo manejoDeTiempo = new RutinaDeTiempo();
		RelojDeSimulacion reloj = new RelojDeSimulacion();

		System.out.println("------------------------------------------------------");
		System.out.println("****INICIANDO****");
		System.out.println("------------------------------------------------------");
		
		inicializacion.correr(modelo,eventos,reloj,contador);

		do { 
			
			System.out.println("------------------------------------------------------");
			System.out.println("*** PROGRAMA PRINCIPAL *** t = " + reloj.getValor());
			System.out.println("------------------------------------------------------");
						
			//Invocar a la rutina de tiempo.
			Evento eventoPorEjecutar = manejoDeTiempo.correr(eventos,reloj);
			
			//Invocar a la rutina de evento.
			eventoPorEjecutar.rutinaDeEvento(modelo,contador,eventos,libreria);
			
		} while(!terminoLaSimulacion(reloj,contador));
		
        obtenerDatosContador(contador,reloj,modelo);
		reporte.imprimirReportes(contador);

	}

	private static void crearComponentesDependientes() {
		modelo = new EstadoDelSistema();		
		contador = new ContadorEstadistico();
		reporte = new GeneradorDeReportes();
		libreria = new LibreriaDeRutinas();
		EventoArribarACola primerEvento = new EventoArribarACola(((LibreriaDeRutinas) libreria).obtenerTiempoArribo());				
		eventos = new ListaDeEventos(primerEvento);
	}

	private static boolean terminoLaSimulacion(RelojDeSimulacion reloj, ContadorEstadistico contadores) {
		int tiempoDeSimulacion = 480; // 8 hs = 480 min
		if(reloj.getValor() >= tiempoDeSimulacion) return true;
		return false;
	}

    private static void obtenerDatosContador(ContadorEstadistico contador, RelojDeSimulacion reloj, EstadoDelSistema modelo) {
        contador.calcularLongitudPromedioCola(reloj.getValor());
        contador.calcularTasaDeAtencionPorHoraServidor(modelo.obtenerSolicitudesAtendidasServidor(), reloj.getValor());
        contador.calcularPorcentajeTiempoLibreServidor(modelo.obtenerTiempoLibreServidor(), reloj.getValor());
    }

}