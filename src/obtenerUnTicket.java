void main() {

    LocalDateTime inicioTicket, finTicket;
    final int SEGUNDOS_TRAMO_1 = 900, SEGUNDOS_TRAMO_2 = 1790, SEGUNDOS_TRAMO_3 = 3571, SEGUNDOS_TRAMO_4 = 5352,
            SEGUNDOS_TRAMO_5 = 7200;
    int duracionTicket = 0, horasDuracion = 0, minutosDuracion = 0, segundosDuracion = 0;
    boolean residente = false, confirmarResidente = false, confirmarCompra = false;
    final int INICIO_MANIANAS = 9, FIN_MANIANAS = 14, INICIO_TARDES = 17, FIN_TARDES = 21;
    double dineroIntroducido, precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5;
    String respuestaResidente, respuestaCompra, horaInicioFormateada, identificadorTicket;

    // Inicializamos la hora a la que se saca el ticket, la formateamos y limpiamos la pantalla.

    inicioTicket = LocalDateTime.now();
    DateTimeFormatter formatoInicioTicket = DateTimeFormatter.ofPattern("HH:mm:ss"); // formato de la fecha
    horaInicioFormateada = inicioTicket.format(formatoInicioTicket); // Aplicamos el formato creado

    for (int i = 0; i < 100; i++) {
        IO.println("");
    }

    // Preguntamos si el usuario es residente.

    confirmarResidente = false; // Lo reiniciamos para que el bucle no termine tras un input inválido.

    do {
        respuestaResidente = IO.readln("¿Eres residente? (S/N) ");

        if (respuestaResidente.equalsIgnoreCase("S")) {
            residente = true;
            confirmarResidente = true;
        } else if (respuestaResidente.equalsIgnoreCase("N")) {
            residente = false;
            confirmarResidente = true;
        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
            for (int i = 0; i < 100; i++) {
                IO.println("");
            }
        }
    } while (!confirmarResidente);

    // Limpiamos la pantalla y establecemos las tarifas según si el usuario es residente o no.

    for (int i = 0; i < 100; i++) {
        IO.println("");
    }

    precioTramo1 = (residente ? 0.10 : 0.25);
    precioTramo2 = (residente ? 0.20 : 0.45);
    precioTramo3 = (residente ? 0.40 : 0.85);
    precioTramo4 = (residente ? 0.60 : 1.25);
    precioTramo5 = (residente ? 0.80 : 1.70);

    // Mostramos las tarifas, pedimos al usuario que introduzca una cantidad de dinero y la comparamos
    // con los precios de cada tramo.

    do {
        IO.println("""
            
                    +============================================================+
                    |                                                            |
                    |                          TARIFAS                           |
                    |                                                            |
                    +------------------------------------------------------------+
                    |                                                            |
                    |              DURACIÓN                  TARIFA              |
                    |                                                            |
                    +------------------------------------------------------------+
                    |                                                            |
                    |              00:15:00                  %.2f €              |
                    |                                                            |
                    |              00:29:50                  %.2f €              |
                    |                                                            |
                    |              00:59:31                  %.2f €              |
                    |                                                            |
                    |              01:29:12                  %.2f €              |
                    |                                                            |
                    |              02:00:00                  %.2f €              |
                    |                                                            |
                    +============================================================+
            """.formatted(precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5));


        IO.println("Hora de inicio del ticket: " + horaInicioFormateada);

        dineroIntroducido = Double.parseDouble(IO.readln("Introduce una cantidad de dinero: "));

        if (dineroIntroducido < precioTramo1) {
            IO.readln("ERROR: Cantidad insuficiente. Pulsa enter para volver a intentarlo.");
            for (int i = 0; i < 100; i++) {
                IO.println("");
            }
        } else if (dineroIntroducido < precioTramo2) {
            duracionTicket = SEGUNDOS_TRAMO_1;
        } else if (dineroIntroducido < precioTramo3) {
            duracionTicket = SEGUNDOS_TRAMO_2;
        } else if (dineroIntroducido < precioTramo4) {
            duracionTicket = SEGUNDOS_TRAMO_3;
        } else if (dineroIntroducido < precioTramo5) {
            duracionTicket = SEGUNDOS_TRAMO_4;;
        } else {
            duracionTicket = SEGUNDOS_TRAMO_5;
        }
    } while (dineroIntroducido < precioTramo1);

    // No se si dejar el finTicket aquí o subirlo arriba

    finTicket = inicioTicket.plusSeconds(duracionTicket); // Calcula cuanto dura el ticket en base al dinero introducido

    // Pasamos la duracionTicket a Horas, Minutos y segundos

    horasDuracion = duracionTicket / 3600;
    minutosDuracion = (duracionTicket % 3600) / 60;
    segundosDuracion = duracionTicket % 60;

    // Le damos formato al finTicket y se lo aplicamos

    DateTimeFormatter formatoFinTicket = DateTimeFormatter.ofPattern("HH:mm:ss"); // Formato finTicket
    String finTicketFormateado = finTicket.format(formatoFinTicket);

    // Limpiamos la pantalla, mostramos un resumen del pago y la duración del ticket y pedimos confirmación al usuario.

    for (int i = 0; i < 100; i++) {
        IO.println("");
    }

    confirmarCompra = false; // Lo reiniciamos para que el bucle no termine tras un input inválido.

    do {
        IO.println("Dinero introducido: %.2f €".formatted(dineroIntroducido));
        IO.println("Duración del ticket: %d horas, %d minutos y %d segundos "
                .formatted(horasDuracion, minutosDuracion, segundosDuracion));
        IO.println("Hora de inicio del ticket: " + horaInicioFormateada);
        IO.println("Hora de fin del ticket:    " + finTicketFormateado);

        respuestaCompra = IO.readln("¿Confirmas el pago? (S/N) ");

        if (respuestaCompra.equalsIgnoreCase("S")) {
            IO.println("¡Pago confirmado!");
            confirmarCompra = true;

            IO.readln("Pulse ENTER para visualizar su ticket ");


            // A partir de aqui empieza la lógica de generar el numero de ticket

            final String ABECEDARIO = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; // De aquí se sacará la letra de control

            // Cogemos las horas y minutos del inicio del ticket y lo juntamos, eso será el numero base de numero
            // de ticket

            int numBaseTicket = Integer.parseInt(horaInicioFormateada.substring(0,2) +
                    horaInicioFormateada.substring(3,5) + horaInicioFormateada.substring(6,8));

            // Multiplicamos numBaseTicket por 7 y luego lo dividimos por 26 (asi el resto dará un numero de 0 a 25,
            // numero de letras que tenemos en ABECEDARIO

            int posicionAbecedario = (numBaseTicket * 7) % 26;

            // buscamos esa posicion en ABECEDARIO

            char letraControl = ABECEDARIO.charAt(posicionAbecedario);

//            IO.println(numBaseTicket);
//            IO.println(letraControl);

            // Para el numero de ticket, añadimos una R para residentes y una X para no Residentes


            if (residente) {

                identificadorTicket = ("MA-" + numBaseTicket + "-R" + letraControl);

            } else {

                identificadorTicket = ("MA-" + numBaseTicket + "-X" + letraControl);
            }

            // Imprimimos el ticket completo TODO queda por añadir la fecha inicio y fin

            IO.println("""
                    
                            +======================================+
                            |        AYUNTAMIENTO DE MARTOS        |
                            |     Plaza de la Fuente Nueva, 1      |
                            |         23600 Martos (Jaén)          |
                            +======================================+
                            |      ZONA AZUL - ESTACIONAMIENTO     |
                            +--------------------------------------+
                            | Ticket n.:     %-22s|
                            | Emitido el:    fecha inicio          |
                            | Hora inicio:   %-22s|
                            +--------------------------------------+
                            | Importe:       %-1.2f €                |
                            | Vence el dia:  fecha fin             |
                            | Hora de fin:   %-22s|
                            +======================================+
                            |     CONSERVE ESTE TICKET VISIBLE     |
                            |         GRACIAS POR SU VISITA        |
                            +======================================+
                    
                    
                    """.formatted(identificadorTicket, horaInicioFormateada, dineroIntroducido, finTicketFormateado));

            // Fin de general el ticket



        } else if (respuestaCompra.equalsIgnoreCase("N")) {
            IO.println("Pago cancelado.");
            confirmarCompra = true;

        } else {
            IO.readln("ERROR: Respuesta inválida. Pulse ENTER para volver a intentarlo.");

            for (int i = 0; i < 100; i++) {
                IO.println("");
            }
        }
    } while (!confirmarCompra);

    IO.readln("Pulse ENTER para continuar ");
}