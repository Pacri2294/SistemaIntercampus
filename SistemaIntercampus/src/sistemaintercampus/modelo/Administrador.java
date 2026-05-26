package sistemaintercampus.modelo;

public class Administrador extends Usuario {
    private String numeroEmpleado;

    public Administrador(int idUsuario, String nombre, String correo, String numeroEmpleado) {
        super(idUsuario, nombre, correo);
        this.numeroEmpleado = numeroEmpleado;
    }

    public String getNumeroEmpleado() {
        return numeroEmpleado;
    }

    public void setNumeroEmpleado(String numeroEmpleado) {
        this.numeroEmpleado = numeroEmpleado;
    }

    public void registrarBus(String placa, int capacidad) {
        System.out.println("Administrador registra bus: " + placa + " capacidad: " + capacidad);
    }

    public void registrarRuta(String nombre, String origen, String destino) {
        System.out.println("Administrador registra ruta: " + nombre + " de " + origen + " a " + destino);
    }

    @Override
    public String toString() {
        return "Administrador{" +
                "idUsuario=" + getIdUsuario() +
                ", nombre='" + getNombre() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", numeroEmpleado='" + numeroEmpleado + '\'' +
                '}';
    }
}
