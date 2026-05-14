import java.util.Scanner;

public class Hotel {

    static ListaEnlazada listaHuespedes     = new ListaEnlazada();
    static ListaEnlazada listaHabitaciones  = new ListaEnlazada();
    static ListaEnlazada listaServicios     = new ListaEnlazada();
    static ListaEnlazada listaCheckIns      = new ListaEnlazada();
    static ListaEnlazada historialCheckOuts = new ListaEnlazada();

    static Cola colaAtencion  = new Cola();
    static Cola colaMasajes   = new Cola();

    static Pila pilaServicios = new Pila();

    // 0=Efectivo  1=Debito  2=Credito
    static int[]    cantidadPorMedio = new int[3];
    static double[] montoPorMedio    = new double[3];

    static int totalEnColaAtencion = 0;
    static int vecesUsadaMasajes   = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        cargarDatosIniciales();
        int opcion;
        do {
            System.out.println("");
            System.out.println("========== HOTEL CADENA ==========");
            System.out.println("1. Registrar huesped");
            System.out.println("2. Registrar habitacion");
            System.out.println("3. Ver huespedes");
            System.out.println("4. Ver habitaciones");
            System.out.println("5. Llegar huesped (encolar atencion)");
            System.out.println("6. Atender siguiente huesped (check-in)");
            System.out.println("7. Agregar servicio a huesped");
            System.out.println("8. Check-out (retirar huesped)");
            System.out.println("9. Solicitar servicio de masajes");
            System.out.println("10. Atender masaje (siguiente en cola)");
            System.out.println("11. Ver estadisticas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    registrarHuesped();
                    break;
                case 2:
                    registrarHabitacion();
                    break;
                case 3:
                    verHuespedes();
                    break;
                case 4:
                    verHabitaciones();
                    break;
                case 5:
                    llegarHuesped();
                    break;
                case 6:
                    atenderSiguiente();
                    break;
                case 7:
                    agregarServicio();
                    break;
                case 8:
                    checkOut();
                    break;
                case 9:
                    usarMasaje();
                    break;
                case 10:
                    atenderMasaje();
                    break;
                case 11:
                    mostrarEstadisticas();
                    break;
                case 0:
                    System.out.println("Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    static void cargarDatosIniciales() {
        listaHabitaciones.agregar(new Habitacion(101, "Sencilla"));
        listaHabitaciones.agregar(new Habitacion(102, "Sencilla"));
        listaHabitaciones.agregar(new Habitacion(201, "Doble"));
        listaHabitaciones.agregar(new Habitacion(202, "Doble"));
        listaHabitaciones.agregar(new Habitacion(301, "Familiar"));

        listaServicios.agregar(new Servicio(1, "Restaurante - Desayuno", 10000, 1));
        listaServicios.agregar(new Servicio(2, "Restaurante - Almuerzo", 12000, 1));
        listaServicios.agregar(new Servicio(3, "Restaurante - Cena", 14000, 1));
        listaServicios.agregar(new Servicio(4, "Lavanderia", 2000, 1));
        listaServicios.agregar(new Servicio(5, "Masaje", 25000, 1));
        listaServicios.agregar(new Servicio(6, "Caja Fuerte", 15000, 1));
        listaServicios.agregar(new Servicio(7, "Alquiler Vehiculo", 30000, 1));
    }

    static void registrarHuesped() {
        System.out.print("Documento: ");
        String doc = sc.nextLine().trim();
        if (buscarHuesped(doc) != null) {
            System.out.println("Ya existe un huesped con ese documento.");
            return;
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Genero (M/F): ");
        String g = sc.nextLine().trim().toUpperCase();
        String genero = g.equals("M") ? "Masculino" : "Femenino";
        listaHuespedes.agregar(new Huesped(doc, nombre, edad, genero));
        System.out.println("Huesped registrado: " + nombre);
    }

    static void registrarHabitacion() {
        System.out.print("Numero de habitacion: ");
        int num = sc.nextInt();
        sc.nextLine();
        System.out.println("Tipo: 1.Sencilla  2.Doble  3.Familiar");
        System.out.print("Opcion: ");
        int t = sc.nextInt();
        sc.nextLine();
        String tipo = t == 1 ? "Sencilla" : t == 2 ? "Doble" : "Familiar";
        listaHabitaciones.agregar(new Habitacion(num, tipo));
        System.out.println("Habitacion " + num + " (" + tipo + ") registrada.");
    }

    static void verHuespedes() {
        System.out.println("");
        System.out.println("--- HUESPEDES REGISTRADOS ---");
        if (listaHuespedes.estaVacia()) {
            System.out.println("No hay huespedes");
            return;
        }
        Nodo actual = listaHuespedes.cabeza;
        while (actual != null) {
            System.out.println("  " + actual.dato);
            actual = actual.siguiente;
        }
    }

    static void verHabitaciones() {
        System.out.println("");
        System.out.println("--- HABITACIONES ---");
        Nodo actual = listaHabitaciones.cabeza;
        while (actual != null) {
            System.out.println("  " + actual.dato);
            actual = actual.siguiente;
        }
    }

    static void llegarHuesped() {
        System.out.println("");
        System.out.print("Documento del huesped que llega: ");
        String doc = sc.nextLine().trim();
        Huesped h = buscarHuesped(doc);
        if (h == null) {
            System.out.println("Huesped no encontrado, registrelo primero.");
            return;
        }
        colaAtencion.encolar(h);
        totalEnColaAtencion++;
        System.out.println(h.nombre + " en cola de atencion, su posicion es: " + colaAtencion.getCantidad());
    }

    static void atenderSiguiente() {
        if (colaAtencion.estaVacia()) {
            System.out.println("No hay huespedes en cola de atencion.");
            return;
        }
        Huesped h = (Huesped) colaAtencion.desencolar();
        System.out.println("Atendiendo a: " + h.nombre);

        Habitacion hab = elegirHabitacion();
        if (hab == null) return;

        System.out.print("Numero de noches: ");
        int noches = sc.nextInt();
        sc.nextLine();

        hab.estado = "Ocupada";
        CheckIn ci = new CheckIn(h, hab, noches);
        listaCheckIns.agregar(ci);
        System.out.println("Check-in realizado. Hab#" + hab.numero + " (" + hab.tipo + ") por " + noches + " noche(s).");
    }

    static void agregarServicio() {
        System.out.print("Documento del huesped: ");
        String doc = sc.nextLine().trim();
        CheckIn ci = buscarCheckIn(doc);
        if (ci == null) {
            System.out.println("No hay check-in activo para ese huesped.");
            return;
        }

        mostrarCatalogoServicios();
        System.out.print("Codigo del servicio: ");
        int cod = sc.nextInt();
        sc.nextLine();

        if (cod == 5) {
            System.out.println("El masaje se gestiona por la opcion 9 (cola de masajes).");
            return;
        }

        Servicio sBase = buscarServicio(cod);
        if (sBase == null) {
            System.out.println("Servicio no encontrado.");
            return;
        }

        int cantidad = 1;
        if (cod >= 1 && cod <= 3) {
            System.out.print("Cantidad de platos: ");
            cantidad = sc.nextInt();
            sc.nextLine();
        } else if (cod == 4) {
            System.out.print("Cantidad de prendas: ");
            cantidad = sc.nextInt();
            sc.nextLine();
        } else if (cod == 7) {
            System.out.print("Cantidad de dias: ");
            cantidad = sc.nextInt();
            sc.nextLine();
        }

        Servicio nuevo = new Servicio(sBase.codigo, sBase.nombre, sBase.precio, cantidad);
        ci.servicios.agregar(nuevo);

        for (int i = 0; i < cantidad; i++) {
            pilaServicios.apilar(nuevo.codigo);
        }

        System.out.println("Servicio agregado: " + nuevo.nombre + " x" + cantidad + " = $" + (long) nuevo.getTotal());
    }

    static void checkOut() {
        System.out.print("Documento del huesped: ");
        String doc = sc.nextLine().trim();
        CheckIn ci = buscarCheckIn(doc);
        if (ci == null) {
            System.out.println("No hay check-in activo para ese huesped.");
            return;
        }

        double subtotal = ci.calcularSubtotal();
        double descPct = ci.getDescuento();
        double descMonto = subtotal * descPct;
        double total = subtotal - descMonto;

        System.out.println("\n===== RESUMEN DE CUENTA =====");
        System.out.println("Huesped   : " + ci.huesped.nombre + " (edad: " + ci.huesped.edad + ")");
        System.out.println("Habitacion: " + ci.habitacion.tipo + " #" + ci.habitacion.numero + " x" + ci.noches + " noche(s)");
        System.out.println("Subtotal habitacion: $" + (long)(ci.habitacion.getPrecioPorNoche() * ci.noches));

        Nodo n = ci.servicios.cabeza;
        if (n != null) {
            System.out.println("Servicios:");
            while (n != null) {
                System.out.println("  " + ((Servicio) n.dato).toString());
                n = n.siguiente;
            }
        }

        System.out.println("Subtotal          : $" + (long) subtotal);
        System.out.println("Descuento (" + (int)(descPct * 100) + "%)  : -$" + (long) descMonto);
        System.out.println("TOTAL A PAGAR     : $" + (long) total);

        System.out.println("Medio de pago: 1.Efectivo  2.Debito  3.Credito");
        System.out.print("Opcion: ");
        int medio = sc.nextInt();
        sc.nextLine();
        if (medio < 1 || medio > 3){
            medio = 1;
        }

        String[] medios = {"Efectivo", "Debito", "Credito"};
        ci.medioPago   = medios[medio - 1];
        ci.totalPagado = total;

        cantidadPorMedio[medio - 1]++;
        montoPorMedio[medio - 1] += total;

        ci.habitacion.estado = "Disponible";
        listaCheckIns.eliminar(ci);
        historialCheckOuts.agregar(ci);

        System.out.println("Pago registrado con " + ci.medioPago + ". Habitacion liberada. Hasta pronto!");
    }

    static void usarMasaje() {
        System.out.print("Documento del huesped: ");
        String doc = sc.nextLine().trim();
        CheckIn ci = buscarCheckIn(doc);
        if (ci == null) {
            System.out.println("El huesped no tiene check-in activo.");
            return;
        }
        if (estaEnColaMasajes(doc)) {
            System.out.println("Ese huesped ya esta en la cola de masajes.");
            return;
        }
        if (colaMasajes.getCantidad() >= 5) {
            System.out.println("Cola de masajes llena (maximo 5 en espera). Intente mas tarde.");
            return;
        }
        colaMasajes.encolar(ci);
        System.out.println(ci.huesped.nombre + " en cola de masajes, su posicion es: " + colaMasajes.getCantidad());
    }

    static void atenderMasaje() {
        if (colaMasajes.estaVacia()) {
            System.out.println("No hay nadie en la cola de masajes.");
            return;
        }
        CheckIn ci = (CheckIn) colaMasajes.desencolar();

        Servicio masaje = new Servicio(5, "Masaje", 25000, 1);
        ci.servicios.agregar(masaje);
        pilaServicios.apilar(5);
        vecesUsadaMasajes++;

        System.out.println("Masaje atendido: " + ci.huesped.nombre + " | Costo: $25000");

        if (!colaMasajes.estaVacia()) {
            System.out.println("Siguiente en cola: " + ((CheckIn) colaMasajes.verFrente()).huesped.nombre);
        } else {
            System.out.println("La cola de masajes esta vacia.");
        }
    }

    static void mostrarEstadisticas() {
        // Calcular datos (quedan en 0 si aun no hay check-outs)
        int totalHuespedes = historialCheckOuts.getCantidad();

        int    mascCount = 0, femCount = 0;
        double mascMonto = 0, femMonto = 0;
        double totalRecaudado  = 0;
        double totalDescuentos = 0;

        double[] montoPorServicio = new double[8];
        double[] montoPorRango    = new double[3];
        int[]    cantPorRango     = new int[3];

        CheckIn maxPago = null, minPago = null;

        Nodo actual = historialCheckOuts.cabeza;
        while (actual != null) {
            CheckIn ci      = (CheckIn) actual.dato;
            double subtotal = ci.calcularSubtotal();
            double desc     = subtotal * ci.getDescuento();
            double pagado   = ci.totalPagado;

            totalRecaudado  += pagado;
            totalDescuentos += desc;

            if (ci.huesped.genero.equals("Masculino")) {
                mascCount++;
                mascMonto += pagado;
            } else {
                femCount++;
                femMonto += pagado;
            }

            int edad = ci.huesped.edad;
            if (edad < 5) {
                montoPorRango[0] += pagado; cantPorRango[0]++;
            } else if (edad > 60) {
                montoPorRango[1] += pagado; cantPorRango[1]++;
            } else {
                montoPorRango[2] += pagado; cantPorRango[2]++;
            }

            Nodo sn = ci.servicios.cabeza;
            while (sn != null) {
                Servicio s = (Servicio) sn.dato;
                if (s.codigo >= 1 && s.codigo <= 7) montoPorServicio[s.codigo] += s.getTotal();
                sn = sn.siguiente;
            }

            if (maxPago == null || pagado > maxPago.totalPagado) maxPago = ci;
            if (minPago == null || pagado < minPago.totalPagado) minPago = ci;

            actual = actual.siguiente;
        }

        int[] usosServicio = contarServiciosDesdePila();

        String[] nombresServ = {"", "Desayuno", "Almuerzo", "Cena", "Lavanderia", "Masaje", "Caja Fuerte", "Alq. Vehiculo"};
        String[] medios      = {"Efectivo", "Debito", "Credito"};
        String[] rangos      = {"Menor 5 anios (15%)", "Mayor 60 anios (25%)", "Entre 5-60 (5%)"};

        int sub;
        do {
            System.out.println("");
            System.out.println("===== ESTADISTICAS =====");
            System.out.println("1. General");
            System.out.println("2. Por genero");
            System.out.println("3. Por medio de pago");
            System.out.println("4. Por servicio");
            System.out.println("5. Por rango de edad");
            System.out.println("6. Masajes y colas");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            sub = sc.nextInt();
            sc.nextLine();

            switch (sub) {
                case 1:
                    System.out.println("");
                    System.out.println("--- GENERAL ---");
                    System.out.println("Huespedes alojados    : " + totalHuespedes);
                    System.out.println("Huespedes en sistema  : " + listaHuespedes.getCantidad());
                    System.out.println("Total recaudado       : $" + (long) totalRecaudado);
                    System.out.println("Total descuentos      : $" + (long) totalDescuentos);
                    if (maxPago != null)
                        System.out.println("Huesped que mas pago  : " + maxPago.huesped.nombre + " - $" + (long) maxPago.totalPagado);
                    if (minPago != null)
                        System.out.println("Huesped que menos pago: " + minPago.huesped.nombre + " - $" + (long) minPago.totalPagado);
                    if (totalHuespedes == 0)
                        System.out.println("(Sin check-outs aun)");
                    break;

                case 2:
                    System.out.println("");
                    System.out.println("--- POR GENERO ---");
                    if (totalHuespedes == 0) {
                        System.out.println("Sin check-outs registrados aun.");
                    } else {
                        System.out.println("Masculino: " + mascCount + " huespedes (" + (int)(mascCount * 100.0 / totalHuespedes) + "%) | $" + (long) mascMonto);
                        System.out.println("Femenino : " + femCount  + " huespedes (" + (int)(femCount  * 100.0 / totalHuespedes) + "%) | $" + (long) femMonto);
                    }
                    break;

                case 3:
                    System.out.println("");
                    System.out.println("--- POR MEDIO DE PAGO ---");
                    if (totalHuespedes == 0) {
                        System.out.println("Sin check-outs registrados aun.");
                    } else {
                        for (int i = 0; i < 3; i++) {
                            int pctCant  = (int)(cantidadPorMedio[i] * 100.0 / totalHuespedes);
                            int pctMonto = totalRecaudado > 0 ? (int)(montoPorMedio[i] * 100.0 / totalRecaudado) : 0;
                            System.out.println(medios[i] + ": " + cantidadPorMedio[i] + " huespedes (" + pctCant + "%) | $" + (long) montoPorMedio[i] + " (" + pctMonto + "%)");
                        }
                    }
                    break;

                case 4:
                    System.out.println("");
                    System.out.println("--- POR SERVICIO (desde la pila) ---");
                    if (totalHuespedes == 0) {
                        System.out.println("Sin check-outs registrados aun.");
                    } else {
                        for (int i = 1; i <= 7; i++) {
                            int pct = totalRecaudado > 0 ? (int)(montoPorServicio[i] * 100.0 / totalRecaudado) : 0;
                            System.out.println(nombresServ[i] + ": " + usosServicio[i] + " usos | $" + (long) montoPorServicio[i] + " (" + pct + "%)");
                        }
                    }
                    break;

                case 5:
                    System.out.println("");
                    System.out.println("--- POR RANGO DE EDAD ---");
                    if (totalHuespedes == 0) {
                        System.out.println("Sin check-outs registrados aun.");
                    } else {
                        for (int i = 0; i < 3; i++) {
                            int pct = (int)(cantPorRango[i] * 100.0 / totalHuespedes);
                            System.out.println(rangos[i] + ": " + cantPorRango[i] + " huespedes (" + pct + "%) | $" + (long) montoPorRango[i]);
                        }
                    }
                    break;

                case 6:
                    System.out.println("");
                    System.out.println("--- MASAJES Y COLAS ---");
                    System.out.println("En cola de masajes ahora   : " + colaMasajes.getCantidad());
                    System.out.println("En cola de atencion ahora  : " + colaAtencion.getCantidad());
                    System.out.println("Total que usaron masajes   : " + vecesUsadaMasajes);
                    if (totalHuespedes > 0) {
                        System.out.println("Promedio masajes/huesped   : " + (vecesUsadaMasajes * 100 / totalHuespedes) / 100.0);
                        System.out.println("Promedio cola atencion     : " + (totalEnColaAtencion * 100 / totalHuespedes) / 100.0);
                    }
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal.");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }
        } while (sub != 0);
    }

    // Cuenta usos por servicio recorriendo la pila con una pila temporal
    static int[] contarServiciosDesdePila() {
        int[] conteo  = new int[8];
        Pila temporal = new Pila();

        while (!pilaServicios.estaVacia()) {
            int cod = (Integer) pilaServicios.desapilar();
            if (cod >= 1 && cod <= 7) conteo[cod]++;
            temporal.apilar(cod);
        }
        while (!temporal.estaVacia()) {
            pilaServicios.apilar(temporal.desapilar());
        }
        return conteo;
    }

    // Verifica si el huesped ya esta en la cola de masajes
    static boolean estaEnColaMasajes(String doc) {
        Cola temporal  = new Cola();
        boolean estaba = false;

        while (!colaMasajes.estaVacia()) {
            CheckIn ci = (CheckIn) colaMasajes.desencolar();
            if (ci.huesped.documento.equals(doc)) estaba = true;
            temporal.encolar(ci);
        }
        while (!temporal.estaVacia()) {
            colaMasajes.encolar(temporal.desencolar());
        }
        return estaba;
    }

    static Huesped buscarHuesped(String doc) {
        Nodo actual = listaHuespedes.cabeza;
        while (actual != null) {
            Huesped h = (Huesped) actual.dato;
            if (h.documento.equals(doc)) return h;
            actual = actual.siguiente;
        }
        return null;
    }

    static CheckIn buscarCheckIn(String doc) {
        Nodo actual = listaCheckIns.cabeza;
        while (actual != null) {
            CheckIn ci = (CheckIn) actual.dato;
            if (ci.huesped.documento.equals(doc)) return ci;
            actual = actual.siguiente;
        }
        return null;
    }

    static Servicio buscarServicio(int cod) {
        Nodo actual = listaServicios.cabeza;
        while (actual != null) {
            Servicio s = (Servicio) actual.dato;
            if (s.codigo == cod) return s;
            actual = actual.siguiente;
        }
        return null;
    }

    static Habitacion elegirHabitacion() {
        System.out.println("Habitaciones disponibles:");
        boolean hayDisponible = false;
        Nodo actual = listaHabitaciones.cabeza;
        while (actual != null) {
            Habitacion h = (Habitacion) actual.dato;
            if (h.estado.equals("Disponible")) {
                System.out.println("  " + h);
                hayDisponible = true;
            }
            actual = actual.siguiente;
        }
        if (!hayDisponible) {
            System.out.println("No hay habitaciones disponibles.");
            return null;
        }
        System.out.print("Numero de habitacion a asignar: ");
        int num = sc.nextInt();
        sc.nextLine();
        actual = listaHabitaciones.cabeza;
        while (actual != null) {
            Habitacion h = (Habitacion) actual.dato;
            if (h.numero == num && h.estado.equals("Disponible")){
                return h;
            }
            actual = actual.siguiente;
        }
        System.out.println("Habitacion no disponible o no existe.");
        return null;
    }

    static void mostrarCatalogoServicios() {
        System.out.println("--- Servicios disponibles ---");
        Nodo actual = listaServicios.cabeza;
        while (actual != null) {
            Servicio s = (Servicio) actual.dato;
            System.out.println("  " + s.codigo + ". " + s.nombre + " - $" + (long) s.precio);
            actual = actual.siguiente;
        }
    }
}
