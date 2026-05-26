package sistemaintercampus.modelo;

public class Sede {
    private String idSede;
    private String nombre;
    private String coordenadasGPS;
    private double latitud;
    private double longitud;

    public Sede(String idSede, String nombre, double latitud, double longitud) {
        this.idSede = idSede;
        this.nombre = nombre;
        this.latitud = latitud;
        this.longitud = longitud;
        this.coordenadasGPS = latitud + "," + longitud;
    }

    public String getIdSede() {
        return idSede;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCoordenadas() {
        return coordenadasGPS;
    }

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
        this.coordenadasGPS = latitud + "," + longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
        this.coordenadasGPS = latitud + "," + longitud;
    }

    public String obtenerCoordenadas() {
        return coordenadasGPS;
    }

    @Override
    public String toString() {
        return "Sede{" +
                "idSede='" + idSede + '\'' +
                ", nombre='" + nombre + '\'' +
                ", coordenadasGPS='" + coordenadasGPS + '\'' +
                '}';
    }
}
