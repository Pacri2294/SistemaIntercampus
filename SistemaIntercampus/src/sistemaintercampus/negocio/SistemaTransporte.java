package sistemaintercampus.negocio;

import sistemaintercampus.modelo.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaTransporte {
    private List<Bus> buses;
    private List<Ruta> rutas;
    private List<Sede> sedes;
    private List<Estudiante> estudiantes;
    private List<Administrador> administradores;
    private List<RutaViaje> viajes;

    public SistemaTransporte() {
        buses = new ArrayList<Bus>();
        rutas = new ArrayList<Ruta>();
        sedes = new ArrayList<Sede>();
        estudiantes = new ArrayList<Estudiante>();
        administradores = new ArrayList<Administrador>();
        viajes = new ArrayList<RutaViaje>();
    }

    public List<Bus> getBuses() {
        return buses;
    }

    public List<Ruta> getRutas() {
        return rutas;
    }

    public List<Sede> getSedes() {
        return sedes;
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public List<Administrador> getAdministradores() {
        return administradores;
    }

    public List<RutaViaje> getViajes() {
        return viajes;
    }

    public void cargarDatosIniciales() {
        Sede granados = new Sede("S1", "UDLA Granados", -0.1691, -78.4702);
        Sede park = new Sede("S2", "UDLA Park", -0.1590, -78.4680);
        Sede arena = new Sede("S3", "UDLA Arena", -0.1615, -78.4720);
        Sede jipijapa = new Sede("S4", "Estacion Jipijapa", -0.1580, -78.4840);

        sedes.add(granados);
        sedes.add(park);
        sedes.add(arena);
        sedes.add(jipijapa);

        Ruta r1 = new Ruta(1, "Granados - Park", 4.5);
        r1.agregarSede(granados);
        r1.agregarSede(park);

        Ruta r2 = new Ruta(2, "Park - Arena", 2.0);
        r2.agregarSede(park);
        r2.agregarSede(arena);

        Ruta r3 = new Ruta(3, "Park - Jipijapa", 5.2);
        r3.agregarSede(park);
        r3.agregarSede(jipijapa);

        rutas.add(r1);
        rutas.add(r2);
        rutas.add(r3);

        buses.add(new Bus("B1", "PBA-1234", 35, "EN RUTA", -0.1680, -78.4700));
        buses.add(new Bus("B2", "PBB-5678", 28, "DETENIDO", -0.1600, -78.4690));
        buses.add(new Bus("B3", "PBC-9012", 30, "FUERA DE SERVICIO", -0.1590, -78.4840));

        estudiantes.add(new Estudiante(1, "Carlos Perez", "carlos@udla.edu.ec", "A001", -0.1605, -78.4692));
        estudiantes.add(new Estudiante(2, "Maria Lopez", "maria@udla.edu.ec", "A002", -0.1585, -78.4838));

        administradores.add(new Administrador(10, "Admin Transporte", "admin@udla.edu.ec", "EMP001"));

        viajes.add(new RutaViaje(1, buses.get(0), rutas.get(0)));
        viajes.add(new RutaViaje(2, buses.get(1), rutas.get(1)));
    }

    // CRUD BUS
    public void agregarBus(String idBus, String placa, int capacidad, String estado,
                           double latitud, double longitud) {
        Bus b = buscarBus(idBus);
        if (b == null) {
            if (capacidad > 0 && validarEstadoBus(estado)) {
                buses.add(new Bus(idBus, placa, capacidad, estado, latitud, longitud));
                System.out.println("Bus registrado correctamente.");
            } else {
                System.out.println("Datos invalidos. Revise capacidad o estado del bus.");
            }
        } else {
            System.out.println("El bus ya existe.");
        }
    }

    public Bus buscarBus(String idBus) {
        for (int i = 0; i < buses.size(); i++) {
            if (buses.get(i).getIdBus().equalsIgnoreCase(idBus)) {
                return buses.get(i);
            }
        }
        return null;
    }

    public void actualizarBus(Bus b, String placa, int capacidad, String estado) {
        if (capacidad > 0 && validarEstadoBus(estado)) {
            b.setPlaca(placa);
            b.setCapacidad(capacidad);
            b.actualizarEstado(estado);
            System.out.println("Bus actualizado correctamente.");
        } else {
            System.out.println("No se pudo actualizar. Datos invalidos.");
        }
    }

    public void eliminarBus(Bus b) {
        boolean tieneViaje = false;
        for (RutaViaje v : viajes) {
            if (v.getBus().getIdBus().equalsIgnoreCase(b.getIdBus())) {
                tieneViaje = true;
            }
        }
        if (!tieneViaje) {
            buses.remove(b);
            System.out.println("Bus eliminado correctamente.");
        } else {
            System.out.println("No se puede eliminar. El bus tiene viajes registrados.");
        }
    }

    public void actualizarUbicacionBus(Bus b, double latitud, double longitud) {
        if (latitud != 0 && longitud != 0) {
            b.actualizarUbicacion(latitud, longitud);
            System.out.println("Ubicacion del bus actualizada correctamente.");
        } else {
            System.out.println("Coordenadas invalidas.");
        }
    }

    // CRUD RUTA
    public void agregarRuta(int idRuta, String nombreRuta, double distanciaTotalKm) {
        Ruta r = buscarRuta(idRuta);
        if (r == null) {
            if (distanciaTotalKm > 0) {
                rutas.add(new Ruta(idRuta, nombreRuta, distanciaTotalKm));
                System.out.println("Ruta registrada correctamente.");
            } else {
                System.out.println("La distancia debe ser mayor que cero.");
            }
        } else {
            System.out.println("La ruta ya existe.");
        }
    }

    public Ruta buscarRuta(int idRuta) {
        for (int i = 0; i < rutas.size(); i++) {
            if (rutas.get(i).getIdRuta() == idRuta) {
                return rutas.get(i);
            }
        }
        return null;
    }

    public void actualizarRuta(Ruta r, String nombreRuta, double distanciaTotalKm) {
        if (distanciaTotalKm > 0) {
            r.setNombreRuta(nombreRuta);
            r.setDistanciaTotalKm(distanciaTotalKm);
            System.out.println("Ruta actualizada correctamente.");
        } else {
            System.out.println("Distancia invalida.");
        }
    }

    public void eliminarRuta(Ruta r) {
        boolean tieneViaje = false;
        for (RutaViaje v : viajes) {
            if (v.getRuta().getIdRuta() == r.getIdRuta()) {
                tieneViaje = true;
            }
        }
        if (!tieneViaje) {
            rutas.remove(r);
            System.out.println("Ruta eliminada correctamente.");
        } else {
            System.out.println("No se puede eliminar. La ruta tiene viajes registrados.");
        }
    }

    public void agregarSedeRuta(Ruta r, Sede s) {
        r.agregarSede(s);
        System.out.println("Sede agregada a la ruta correctamente.");
    }

    // CRUD SEDE
    public void agregarSede(String idSede, String nombre, double latitud, double longitud) {
        Sede s = buscarSede(idSede);
        if (s == null) {
            sedes.add(new Sede(idSede, nombre, latitud, longitud));
            System.out.println("Sede registrada correctamente.");
        } else {
            System.out.println("La sede ya existe.");
        }
    }

    public Sede buscarSede(String idSede) {
        for (Sede s : sedes) {
            if (s.getIdSede().equalsIgnoreCase(idSede)) {
                return s;
            }
        }
        return null;
    }

    public void actualizarSede(Sede s, String nombre, double latitud, double longitud) {
        s.setNombre(nombre);
        s.setLatitud(latitud);
        s.setLongitud(longitud);
        System.out.println("Sede actualizada correctamente.");
    }

    public void eliminarSede(Sede s) {
        sedes.remove(s);
        System.out.println("Sede eliminada correctamente.");
    }

    // CRUD ESTUDIANTE
    public void agregarEstudiante(int idUsuario, String nombre, String correo, String matricula,
                                  double latitud, double longitud) {
        Estudiante e = buscarEstudiante(idUsuario);
        if (e == null) {
            estudiantes.add(new Estudiante(idUsuario, nombre, correo, matricula, latitud, longitud));
            System.out.println("Estudiante registrado correctamente.");
        } else {
            System.out.println("El estudiante ya existe.");
        }
    }

    public Estudiante buscarEstudiante(int idUsuario) {
        for (Estudiante e : estudiantes) {
            if (e.getIdUsuario() == idUsuario) {
                return e;
            }
        }
        return null;
    }

    public void actualizarEstudiante(Estudiante e, String nombre, String correo, String matricula,
                                     double latitud, double longitud) {
        e.setNombre(nombre);
        e.setCorreo(correo);
        e.setMatriculaBanner(matricula);
        e.actualizarUbicacion(latitud, longitud);
        System.out.println("Estudiante actualizado correctamente.");
    }

    public void eliminarEstudiante(Estudiante e) {
        estudiantes.remove(e);
        System.out.println("Estudiante eliminado correctamente.");
    }

    // CRUD VIAJE + LOGICA DE NEGOCIO
    public void agregarViaje(int idViaje, Bus bus, Ruta ruta) {
        RutaViaje v = buscarViaje(idViaje);
        if (v == null) {
            if (!bus.getEstado().equalsIgnoreCase("FUERA DE SERVICIO")) {
                viajes.add(new RutaViaje(idViaje, bus, ruta));
                System.out.println("Viaje registrado correctamente.");
            } else {
                System.out.println("No se puede crear viaje con un bus fuera de servicio.");
            }
        } else {
            System.out.println("El viaje ya existe.");
        }
    }

    public RutaViaje buscarViaje(int idViaje) {
        for (RutaViaje v : viajes) {
            if (v.getIdViaje() == idViaje) {
                return v;
            }
        }
        return null;
    }

    public void actualizarEstadoViaje(RutaViaje v, String estadoViaje) {
        if (estadoViaje.equalsIgnoreCase("PENDIENTE") ||
                estadoViaje.equalsIgnoreCase("EN CURSO") ||
                estadoViaje.equalsIgnoreCase("FINALIZADO")) {
            v.setEstadoViaje(estadoViaje.toUpperCase());
            System.out.println("Estado de viaje actualizado correctamente.");
        } else {
            System.out.println("Estado de viaje invalido.");
        }
    }

    public void eliminarViaje(RutaViaje v) {
        viajes.remove(v);
        System.out.println("Viaje eliminado correctamente.");
    }

    public int calcularTiempoViaje(RutaViaje v) {
        return v.calcularTiempoEstimado();
    }

    public String notificarLlegada(RutaViaje v) {
        return v.notificarLlegada();
    }

    public Bus consultarBusCercano(Estudiante estudiante) {
        Bus busCercano = null;
        double distanciaMenor = 999999;

        for (Bus b : buses) {
            if (!b.getEstado().equalsIgnoreCase("FUERA DE SERVICIO")) {
                double distancia = calcularDistanciaEntrePuntos(estudiante.getLatitudActual(), estudiante.getLongitudActual(),
                        b.getLatitudActual(), b.getLongitudActual());
                if (distancia < distanciaMenor) {
                    distanciaMenor = distancia;
                    busCercano = b;
                }
            }
        }
        return busCercano;
    }

    public double calcularDistanciaEntrePuntos(double lat1, double lon1, double lat2, double lon2) {
        double diferenciaLat = lat1 - lat2;
        double diferenciaLon = lon1 - lon2;
        return Math.sqrt((diferenciaLat * diferenciaLat) + (diferenciaLon * diferenciaLon)) * 111;
    }

    public boolean validarEstadoBus(String estado) {
        return estado.equalsIgnoreCase("EN RUTA") ||
                estado.equalsIgnoreCase("DETENIDO") ||
                estado.equalsIgnoreCase("FUERA DE SERVICIO");
    }

    public String mostrarBuses() {
        StringBuilder sb = new StringBuilder();
        for (Bus b : buses) {
            sb.append(b);
            sb.append("\n");
        }
        return sb.toString();
    }

    public String mostrarRutas() {
        StringBuilder sb = new StringBuilder();
        for (Ruta r : rutas) {
            sb.append(r);
            sb.append("\n");
        }
        return sb.toString();
    }

    public String mostrarSedes() {
        StringBuilder sb = new StringBuilder();
        for (Sede s : sedes) {
            sb.append(s);
            sb.append("\n");
        }
        return sb.toString();
    }

    public String mostrarEstudiantes() {
        StringBuilder sb = new StringBuilder();
        for (Estudiante e : estudiantes) {
            sb.append(e);
            sb.append("\n");
        }
        return sb.toString();
    }

    public String mostrarViajes() {
        StringBuilder sb = new StringBuilder();
        for (RutaViaje v : viajes) {
            sb.append(v);
            sb.append("\n");
        }
        return sb.toString();
    }

    public String mostrarColeccion(ArrayList lista) {
        StringBuilder sb = new StringBuilder();
        for (Object o : lista) {
            sb.append(o);
            sb.append("\n");
        }
        return sb.toString();
    }
}
