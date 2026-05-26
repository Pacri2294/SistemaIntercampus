package sistemaintercampus.modelo;

import java.util.ArrayList;
import java.util.List;

public class Ruta {
    private int idRuta;
    private String nombreRuta;
    private double distanciaTotalKm;
    private List<Sede> sedes;

    public Ruta(int idRuta, String nombreRuta, double distanciaTotalKm) {
        this.idRuta = idRuta;
        this.nombreRuta = nombreRuta;
        this.distanciaTotalKm = distanciaTotalKm;
        sedes = new ArrayList<Sede>();
    }

    public int getIdRuta() {
        return idRuta;
    }

    public String getNombreRuta() {
        return nombreRuta;
    }

    public double getDistanciaTotalKm() {
        return distanciaTotalKm;
    }

    public List<Sede> obtenerSedes() {
        return sedes;
    }

    public void setNombreRuta(String nombreRuta) {
        this.nombreRuta = nombreRuta;
    }

    public void setDistanciaTotalKm(double distanciaTotalKm) {
        this.distanciaTotalKm = distanciaTotalKm;
    }

    public void agregarSede(Sede sede) {
        sedes.add(sede);
    }

    public double calcularDistancia() {
        return distanciaTotalKm;
    }

    @Override
    public String toString() {
        String texto = "Ruta{" +
                "idRuta=" + idRuta +
                ", nombreRuta='" + nombreRuta + '\'' +
                ", distanciaTotalKm=" + distanciaTotalKm +
                ", sedes=";
        for (Sede s : sedes) {
            texto += s.getNombre() + " ";
        }
        texto += '}';
        return texto;
    }
}
