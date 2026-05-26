package sistemaintercampus.modelo;

public class Estudiante extends Usuario {
    private String matriculaBanner;
    private double latitudActual;
    private double longitudActual;

    public Estudiante(int idUsuario, String nombre, String correo, String matriculaBanner,
                      double latitudActual, double longitudActual) {
        super(idUsuario, nombre, correo);
        this.matriculaBanner = matriculaBanner;
        this.latitudActual = latitudActual;
        this.longitudActual = longitudActual;
    }

    public String getMatriculaBanner() {
        return matriculaBanner;
    }

    public double getLatitudActual() {
        return latitudActual;
    }

    public double getLongitudActual() {
        return longitudActual;
    }

    public void setMatriculaBanner(String matriculaBanner) {
        this.matriculaBanner = matriculaBanner;
    }

    public void setLatitudActual(double latitudActual) {
        this.latitudActual = latitudActual;
    }

    public void setLongitudActual(double longitudActual) {
        this.longitudActual = longitudActual;
    }

    public void actualizarUbicacion(double latitud, double longitud) {
        this.latitudActual = latitud;
        this.longitudActual = longitud;
    }

    public void consultarBusCercano() {
        System.out.println("Consultando bus cercano para el estudiante " + getNombre());
    }

    public void verMapa() {
        System.out.println("Mostrando mapa simulado para " + getNombre());
    }

    public void recibirNotificacion(String mensaje) {
        System.out.println("Notificacion para " + getNombre() + ": " + mensaje);
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "idUsuario=" + getIdUsuario() +
                ", nombre='" + getNombre() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", matriculaBanner='" + matriculaBanner + '\'' +
                ", latitudActual=" + latitudActual +
                ", longitudActual=" + longitudActual +
                '}';
    }
}
