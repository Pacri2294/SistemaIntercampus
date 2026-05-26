package sistemaintercampus.modelo;

public class Bus {
    private String idBus;
    private String placa;
    private int capacidad;
    private String estado;
    private double latitudActual;
    private double longitudActual;

    public Bus(String idBus, String placa, int capacidad, String estado,
               double latitudActual, double longitudActual) {
        this.idBus = idBus;
        this.placa = placa;
        this.capacidad = capacidad;
        this.estado = estado;
        this.latitudActual = latitudActual;
        this.longitudActual = longitudActual;
    }

    public String getIdBus() {
        return idBus;
    }

    public String getPlaca() {
        return placa;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public double getLatitudActual() {
        return latitudActual;
    }

    public double getLongitudActual() {
        return longitudActual;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void actualizarUbicacion(double lat, double lon) {
        this.latitudActual = lat;
        this.longitudActual = lon;
    }

    @Override
    public String toString() {
        return "Bus{" +
                "idBus='" + idBus + '\'' +
                ", placa='" + placa + '\'' +
                ", capacidad=" + capacidad +
                ", estado='" + estado + '\'' +
                ", latitudActual=" + latitudActual +
                ", longitudActual=" + longitudActual +
                '}';
    }
}
