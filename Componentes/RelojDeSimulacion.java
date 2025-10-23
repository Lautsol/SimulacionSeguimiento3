package Componentes;

public class RelojDeSimulacion {

    private Double valor;

    public void inicializar() {
        valor = 0.0;
    }
    
    public Double getValor() {
        return valor;
    }

    public void actualizarValor(Double tiempoTranscurrido) {
        valor += tiempoTranscurrido;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
