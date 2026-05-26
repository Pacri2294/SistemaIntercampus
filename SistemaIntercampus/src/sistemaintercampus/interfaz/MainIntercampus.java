package sistemaintercampus.interfaz;

import sistemaintercampus.modelo.*;
import sistemaintercampus.negocio.SistemaTransporte;

import java.util.Scanner;

public class MainIntercampus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaTransporte st = new SistemaTransporte();
        st.cargarDatosIniciales();
        int op = 0;

        do {
            menu();
            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                op = -1;
            }

            switch (op) {
                case 1: {
                    System.out.print("Ingrese ID del bus: ");
                    String idBus = sc.nextLine();
                    System.out.print("Ingrese placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Ingrese capacidad: ");
                    int capacidad = Integer.parseInt(sc.nextLine());
                    System.out.print("Ingrese estado (EN RUTA / DETENIDO / FUERA DE SERVICIO): ");
                    String estado = sc.nextLine();
                    System.out.print("Ingrese latitud: ");
                    double latitud = Double.parseDouble(sc.nextLine());
                    System.out.print("Ingrese longitud: ");
                    double longitud = Double.parseDouble(sc.nextLine());
                    st.agregarBus(idBus, placa, capacidad, estado, latitud, longitud);
                } break;

                case 2: {
                    System.out.println(st.mostrarBuses());
                } break;

                case 3: {
                    System.out.print("Ingrese ID del bus a buscar: ");
                    String idBus = sc.nextLine();
                    Bus b = st.buscarBus(idBus);
                    if (b != null) {
                        System.out.println("Bus encontrado:");
                        System.out.println(b);
                    } else {
                        System.out.println("Bus no encontrado.");
                    }
                } break;

                case 4: {
                    System.out.print("Ingrese ID del bus a actualizar: ");
                    String idBus = sc.nextLine();
                    Bus b = st.buscarBus(idBus);
                    if (b != null) {
                        System.out.print("Ingrese nueva placa: ");
                        String placa = sc.nextLine();
                        System.out.print("Ingrese nueva capacidad: ");
                        int capacidad = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese nuevo estado (EN RUTA / DETENIDO / FUERA DE SERVICIO): ");
                        String estado = sc.nextLine();
                        st.actualizarBus(b, placa, capacidad, estado);
                    } else {
                        System.out.println("El bus no existe.");
                    }
                } break;

                case 5: {
                    System.out.print("Ingrese ID del bus a eliminar: ");
                    String idBus = sc.nextLine();
                    Bus b = st.buscarBus(idBus);
                    if (b != null) {
                        st.eliminarBus(b);
                    } else {
                        System.out.println("El bus no existe.");
                    }
                } break;

                case 6: {
                    System.out.print("Ingrese ID de la ruta: ");
                    int idRuta = Integer.parseInt(sc.nextLine());
                    System.out.print("Ingrese nombre de la ruta: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese distancia total en km: ");
                    double distancia = Double.parseDouble(sc.nextLine());
                    st.agregarRuta(idRuta, nombre, distancia);
                } break;

                case 7: {
                    System.out.println(st.mostrarRutas());
                } break;

                case 8: {
                    System.out.print("Ingrese ID de la ruta a buscar: ");
                    int idRuta = Integer.parseInt(sc.nextLine());
                    Ruta r = st.buscarRuta(idRuta);
                    if (r != null) {
                        System.out.println("Ruta encontrada:");
                        System.out.println(r);
                    } else {
                        System.out.println("Ruta no encontrada.");
                    }
                } break;

                case 9: {
                    System.out.print("Ingrese ID de la ruta a actualizar: ");
                    int idRuta = Integer.parseInt(sc.nextLine());
                    Ruta r = st.buscarRuta(idRuta);
                    if (r != null) {
                        System.out.print("Ingrese nuevo nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ingrese nueva distancia en km: ");
                        double distancia = Double.parseDouble(sc.nextLine());
                        st.actualizarRuta(r, nombre, distancia);
                    } else {
                        System.out.println("La ruta no existe.");
                    }
                } break;

                case 10: {
                    System.out.print("Ingrese ID de la ruta a eliminar: ");
                    int idRuta = Integer.parseInt(sc.nextLine());
                    Ruta r = st.buscarRuta(idRuta);
                    if (r != null) {
                        st.eliminarRuta(r);
                    } else {
                        System.out.println("La ruta no existe.");
                    }
                } break;

                case 11: {
                    System.out.print("Ingrese ID de sede: ");
                    String idSede = sc.nextLine();
                    System.out.print("Ingrese nombre de sede: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese latitud: ");
                    double latitud = Double.parseDouble(sc.nextLine());
                    System.out.print("Ingrese longitud: ");
                    double longitud = Double.parseDouble(sc.nextLine());
                    st.agregarSede(idSede, nombre, latitud, longitud);
                } break;

                case 12: {
                    System.out.println(st.mostrarSedes());
                } break;

                case 13: {
                    System.out.print("Ingrese ID estudiante: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese correo: ");
                    String correo = sc.nextLine();
                    System.out.print("Ingrese matricula Banner: ");
                    String matricula = sc.nextLine();
                    System.out.print("Ingrese latitud actual: ");
                    double latitud = Double.parseDouble(sc.nextLine());
                    System.out.print("Ingrese longitud actual: ");
                    double longitud = Double.parseDouble(sc.nextLine());
                    st.agregarEstudiante(id, nombre, correo, matricula, latitud, longitud);
                } break;

                case 14: {
                    System.out.println(st.mostrarEstudiantes());
                } break;

                case 15: {
                    System.out.print("Ingrese ID estudiante a actualizar: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Estudiante e = st.buscarEstudiante(id);
                    if (e != null) {
                        System.out.print("Ingrese nuevo nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ingrese nuevo correo: ");
                        String correo = sc.nextLine();
                        System.out.print("Ingrese nueva matricula: ");
                        String matricula = sc.nextLine();
                        System.out.print("Ingrese nueva latitud: ");
                        double latitud = Double.parseDouble(sc.nextLine());
                        System.out.print("Ingrese nueva longitud: ");
                        double longitud = Double.parseDouble(sc.nextLine());
                        st.actualizarEstudiante(e, nombre, correo, matricula, latitud, longitud);
                    } else {
                        System.out.println("El estudiante no existe.");
                    }
                } break;

                case 16: {
                    System.out.print("Ingrese ID estudiante a eliminar: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Estudiante e = st.buscarEstudiante(id);
                    if (e != null) {
                        st.eliminarEstudiante(e);
                    } else {
                        System.out.println("El estudiante no existe.");
                    }
                } break;

                case 17: {
                    System.out.print("Ingrese ID viaje: ");
                    int idViaje = Integer.parseInt(sc.nextLine());
                    System.out.print("Ingrese ID bus: ");
                    String idBus = sc.nextLine();
                    System.out.print("Ingrese ID ruta: ");
                    int idRuta = Integer.parseInt(sc.nextLine());
                    Bus b = st.buscarBus(idBus);
                    Ruta r = st.buscarRuta(idRuta);
                    if (b != null && r != null) {
                        st.agregarViaje(idViaje, b, r);
                    } else {
                        System.out.println("No se puede crear viaje. Bus o ruta inexistente.");
                    }
                } break;

                case 18: {
                    System.out.println(st.mostrarViajes());
                } break;

                case 19: {
                    System.out.print("Ingrese ID viaje: ");
                    int idViaje = Integer.parseInt(sc.nextLine());
                    RutaViaje v = st.buscarViaje(idViaje);
                    if (v != null) {
                        int tiempo = st.calcularTiempoViaje(v);
                        if (tiempo == -1) {
                            System.out.println("El bus esta fuera de servicio. No hay tiempo estimado.");
                        } else {
                            System.out.println("Tiempo estimado de llegada: " + tiempo + " minutos.");
                        }
                    } else {
                        System.out.println("Viaje no encontrado.");
                    }
                } break;

                case 20: {
                    System.out.print("Ingrese ID viaje: ");
                    int idViaje = Integer.parseInt(sc.nextLine());
                    RutaViaje v = st.buscarViaje(idViaje);
                    if (v != null) {
                        v.iniciarViaje();
                        System.out.println("Estado del viaje: " + v.getEstadoViaje());
                    } else {
                        System.out.println("Viaje no encontrado.");
                    }
                } break;

                case 21: {
                    System.out.print("Ingrese ID viaje: ");
                    int idViaje = Integer.parseInt(sc.nextLine());
                    RutaViaje v = st.buscarViaje(idViaje);
                    if (v != null) {
                        System.out.println(st.notificarLlegada(v));
                    } else {
                        System.out.println("Viaje no encontrado.");
                    }
                } break;

                case 22: {
                    System.out.print("Ingrese ID estudiante: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Estudiante e = st.buscarEstudiante(id);
                    if (e != null) {
                        Bus cercano = st.consultarBusCercano(e);
                        if (cercano != null) {
                            System.out.println("Bus cercano encontrado:");
                            System.out.println(cercano);
                        } else {
                            System.out.println("No hay buses disponibles cercanos.");
                        }
                    } else {
                        System.out.println("Estudiante no encontrado.");
                    }
                } break;

                case 23: {
                    System.out.print("Ingrese ID del bus: ");
                    String idBus = sc.nextLine();
                    Bus b = st.buscarBus(idBus);
                    if (b != null) {
                        System.out.print("Ingrese nueva latitud: ");
                        double latitud = Double.parseDouble(sc.nextLine());
                        System.out.print("Ingrese nueva longitud: ");
                        double longitud = Double.parseDouble(sc.nextLine());
                        st.actualizarUbicacionBus(b, latitud, longitud);
                    } else {
                        System.out.println("Bus no encontrado.");
                    }
                } break;

                case 24: {
                    System.out.print("Ingrese ID viaje a eliminar: ");
                    int idViaje = Integer.parseInt(sc.nextLine());
                    RutaViaje v = st.buscarViaje(idViaje);
                    if (v != null) {
                        st.eliminarViaje(v);
                    } else {
                        System.out.println("Viaje no encontrado.");
                    }
                } break;

                case 0: {
                    System.out.println("Saliendo del sistema...");
                } break;

                default: {
                    System.out.println("Opcion invalida.");
                }
            }
        } while (op != 0);
    }

    public static void menu() {
        System.out.println("\n*********** SISTEMA INTERCAMPUS UDLA ***********");
        System.out.println("1. Registrar bus");
        System.out.println("2. Mostrar buses");
        System.out.println("3. Buscar bus");
        System.out.println("4. Actualizar bus");
        System.out.println("5. Eliminar bus");
        System.out.println("6. Registrar ruta");
        System.out.println("7. Mostrar rutas");
        System.out.println("8. Buscar ruta");
        System.out.println("9. Actualizar ruta");
        System.out.println("10. Eliminar ruta");
        System.out.println("11. Registrar sede");
        System.out.println("12. Mostrar sedes");
        System.out.println("13. Registrar estudiante");
        System.out.println("14. Mostrar estudiantes");
        System.out.println("15. Actualizar estudiante");
        System.out.println("16. Eliminar estudiante");
        System.out.println("17. Registrar viaje");
        System.out.println("18. Mostrar viajes");
        System.out.println("19. Calcular tiempo estimado");
        System.out.println("20. Iniciar viaje");
        System.out.println("21. Notificar llegada");
        System.out.println("22. Consultar bus cercano");
        System.out.println("23. Actualizar ubicacion de bus");
        System.out.println("24. Eliminar viaje");
        System.out.println("0. Salir");
        System.out.print("Ingrese una opcion: ");
    }
}
