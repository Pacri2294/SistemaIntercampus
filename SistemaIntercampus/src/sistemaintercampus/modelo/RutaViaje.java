package sistemaintercampus.modelo;

public class RutaViaje {
    private int idViaje;
    private int tiempoEstimadoLlegadaMinutos;
    private String estadoViaje;
    private Bus bus;
    private Ruta ruta;

    public RutaViaje(int idViaje, Bus bus, Ruta ruta) {
        this.idViaje = idViaje;
        this.bus = bus;
        this.ruta = ruta;
        this.estadoViaje = "PENDIENTE";
        this.tiempoEstimadoLlegadaMinutos = 0;
    }

    public int getIdViaje() {
        return idViaje;
    }

    public int getTiempoEstimadoLlegadaMinutos() {
        return tiempoEstimadoLlegadaMinutos;
    }

    public String getEstadoViaje() {
        return estadoViaje;
    }

    public Bus getBus() {
        return bus;
    }

    public Ruta getRuta() {
        return ruta;
    }

    public void setEstadoViaje(String estadoViaje) {
        this.estadoViaje = estadoViaje;
    }

    public int calcularTiempoEstimado() {
        double distancia = ruta.getDistanciaTotalKm();
        double velocidadPromedio = 30.0;

        if (bus.getEstado().equalsIgnoreCase("DETENIDO")) {
            tiempoEstimadoLlegadaMinutos = (int) ((distancia / 10.0) * 60) + 20;
        } else if (bus.getEstado().equalsIgnoreCase("FUERA DE SERVICIO")) {
            tiempoEstimadoLlegadaMinutos = -1;
        } else {
            tiempoEstimadoLlegadaMinutos = (int) ((distancia / velocidadPromedio) * 60);
        }

        return tiempoEstimadoLlegadaMinutos;
    }

    public void iniciarViaje() {
        if (!bus.getEstado().equalsIgnoreCase("FUERA DE SERVICIO")) {
            estadoViaje = "EN CURSO";
            bus.actualizarEstado("EN RUTA");
        } else {
            System.out.println("No se puede iniciar el viaje porque el bus esta fuera de servicio.");
        }
    }

    public String notificarLlegada() {
        calcularTiempoEstimado();
        if (tiempoEstimadoLlegadaMinutos == -1) {
            return "El bus " + bus.getPlaca() + " esta fuera de servicio.";
        } else if (tiempoEstimadoLlegadaMinutos <= 5) {
            return "El bus " + bus.getPlaca() + " esta proximo a llegar.";
        } else {
            return "El bus " + bus.getPlaca() + " llegara aproximadamente en " +
                    tiempoEstimadoLlegadaMinutos + " minutos.";
        }
    }

    @Override
    public String toString() {
        return "RutaViaje{" +
                "idViaje=" + idViaje +
                ", tiempoEstimadoLlegadaMinutos=" + tiempoEstimadoLlegadaMinutos +
                ", estadoViaje='" + estadoViaje + '\'' +
                ", bus=" + bus.getPlaca() +
                ", ruta=" + ruta.getNombreRuta() +
                '}';
    }
}
