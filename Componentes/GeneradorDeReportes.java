package Componentes;

public class GeneradorDeReportes {

    public void imprimirReportes(ContadorEstadistico contador) {
        System.out.println("------------ GENERADOR DE REPORTES ------------");
        System.out.println("Cantidad total de solicitudes atendidas: " + contador.getSolicitudesAtendidas());
        System.out.println("Beneficios totales obtenidos: " + contador.getBeneficiosTotales() + "$");
        System.out.println("Longitud promedio de solicitudes en cola: " + contador.getLongitudPromedioCola() + " solicitudes en cola por hora.");
        System.out.println("Tiempo promedio de solicitudes en kiosco: " + contador.calcularTiempoPromedioDeSolicitudesEnKiosco() + " minutos.");
        System.out.println("Tasa de atención del servidor: " + contador.getTasaAtencionPorHoraServidor() + " solicitudes por hora.");
        System.out.println("Porcentaje de tiempo libre del servidor: " + contador.getPorcentajeTiempoLibreServidor() + "%");
        System.out.println("------------------------------------------------");
        
    }
}
