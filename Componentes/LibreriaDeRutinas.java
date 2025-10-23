package Componentes;

import EstadoDelSistema.Producto;
import EstadoDelSistema.SolicitudSeguimiento;

public class LibreriaDeRutinas {

    public Double obtenerTiempoArribo() {
        Double Ri = Math.random();
        return (-4 * Math.log(1 - Ri));
    }

    public Producto obtenerProducto() {
        Double Ri = Math.random();
        Producto p;

        if(Ri < 0.7) p = Producto.BEBIDA_SALUDABLE;
        else p = Producto.PANADERIA;

        return p;
    }

    public Integer obtenerCantidadProducto(Producto p) {
        Double Ri = Math.random();
        Integer cantidad;

        if(p == Producto.BEBIDA_SALUDABLE) {
            if(Ri < 0.57) cantidad = 1;
            else if(Ri < 0.9) cantidad = 2;
            else cantidad = 3;
        }
        else {
            if(Ri < 0.27) cantidad = 1;
            else if (Ri < 0.52) cantidad = 2;
            else if (Ri < 0.87) cantidad = 3;
            else cantidad = 4;
        }

        return cantidad;
    }

    public Double obtenerTiempoServicio(SolicitudSeguimiento solicitud) {
        Double Ri = Math.random();
        Double tiempoServicio;

        if(solicitud.getProducto() == Producto.BEBIDA_SALUDABLE) {
            if(solicitud.getCantidadDeProductos() == 1) tiempoServicio = (-2.4 * Math.log(1 - Ri));
            else if(solicitud.getCantidadDeProductos() == 2) tiempoServicio = (-2.4 * Math.log(1 - Ri)) * (1 + 0.1);
            else tiempoServicio = (-2.4 * Math.log(1 - Ri)) * (1 + 0.13);
        }
        else {
            if(solicitud.getCantidadDeProductos() == 1) tiempoServicio = (-3.5 * Math.log(1 - Ri));
            else if(solicitud.getCantidadDeProductos() == 2) tiempoServicio = (-3.5 * Math.log(1 - Ri)) * (1 + 0.12);
            else if(solicitud.getCantidadDeProductos() == 3) tiempoServicio = (-3.5 * Math.log(1 - Ri)) * (1 + 0.15);
            else tiempoServicio = (-3.5 * Math.log(1 - Ri)) + (1 + 0.2);
        }

        return tiempoServicio;
    }

}
