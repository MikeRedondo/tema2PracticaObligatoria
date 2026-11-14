void main() {

    // Declaramos e inicializamos variables.
    char respuesta = 'X', letraControl;
    boolean preguntaTerminada = false, residente = false;
    LocalDateTime inicioTicket = null, finTicket = null;
    int contadorTickets = 0, numBaseTicket = 0, posicionAbecedario = 0;
    BigDecimal contadorIngresos = BigDecimal.valueOf(0);
    String identificadorTicket, importePagado;


    // Preguntamos al usuario si quiere usar la fecha y hora actual o simularla.
    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        respuesta = IO.readln("¿Quieres usar la fecha y hora actual? (S/N) ").charAt(0);

        if (Character.toLowerCase(respuesta) == 's') { // Usamos la fecha y hora actual.
            inicioTicket = LocalDateTime.now();
            preguntaTerminada = true; // Forzamos la salida del bucle.

        } else if (Character.toLowerCase(respuesta) == 'n') { // Vamos a simular la fecha y hora.

            // Inicializamos las variables para crear la fecha y hora manualmente.
            String anioSimulado = IO.readln("Introduce el año: ");
            String mesSimulado = IO.readln("Introduce el mes: ");
            if (mesSimulado.length() == 1) mesSimulado = "0" + mesSimulado;
            String diaMesSimulado = IO.readln("Introduce el día del mes: ");
            if (diaMesSimulado.length() == 1) diaMesSimulado = "0" + diaMesSimulado;
            String horaSimulada = IO.readln("Introduce la hora: ");
            if (horaSimulada.length() == 1) horaSimulada = "0" + horaSimulada;
            String minutosSimulados = IO.readln("Introduce los minutos: ");
            if (minutosSimulados.length() == 1) minutosSimulados = "0" + minutosSimulados;
            String segundosSimulados = IO.readln("Introduce los segundos: ");
            if (segundosSimulados.length() == 1) segundosSimulados = "0" + segundosSimulados;
            String fechaSimuladaString = "%s-%s-%sT%s:%s:%s".formatted(anioSimulado, mesSimulado, diaMesSimulado, horaSimulada, minutosSimulados, segundosSimulados);

            // El String anterior ya convertido a LocalDateTime.
            inicioTicket = LocalDateTime.parse(fechaSimuladaString);
            IO.println("Fecha simulada: " + inicioTicket);

            preguntaTerminada = true; // Forzamos la salida del bucle.

        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
        }
    } while (!preguntaTerminada);

    // Reiniciamos las variables que vamos a reutilizar.
    respuesta = 'X';
    preguntaTerminada = false;

    // Extraemos de la fecha y hora de inicio todas las variables necesarias.
    int anioInicio = inicioTicket.getYear();
    int mesInicio = inicioTicket.getMonthValue();
    int diaMesInicio = inicioTicket.getDayOfMonth();
    int diaSemanaInicio = inicioTicket.getDayOfWeek().getValue();
    String textoDiaSemanaInicio = switch (diaSemanaInicio) {
        case 1 -> "lunes";
        case 2 -> "martes";
        case 3 -> "miércoles";
        case 4 -> "jueves";
        case 5 -> "viernes";
        case 6 -> "sábado";
        case 7 -> "domingo";
        default -> "DÍA NO VÁLIDO";
    };
    int horaInicio = inicioTicket.getHour();
    int minutoInicio = inicioTicket.getMinute();
    int segundoInicio = inicioTicket.getSecond();

    // Fecha y hora de inicio en formato fácil de leer. 0d rellena con ceros a la izquierda, y 2d indica la longitud del número.
    String inicioTicketFormateado = "%02d:%02d:%02d del %02d-%02d-%d, %s".formatted(horaInicio, minutoInicio, segundoInicio, diaMesInicio, mesInicio, anioInicio, textoDiaSemanaInicio);

    // Fecha y hora de la obtención del ticket en formato fácil de leer. Lo necesitamos para la impresión del ticket final, ya que la hora de inicio puede ser modificada más adelante.
    String obtencionTicketFormateado = inicioTicketFormateado;

    // Preguntamos si el usuario es residente.
    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        respuesta = IO.readln("¿Eres residente? (S/N) ").charAt(0);

        if (Character.toLowerCase(respuesta) == 's') {
            residente = true;
            preguntaTerminada = true; // Forzamos la salida del bucle.

        } else if (Character.toLowerCase(respuesta) == 'n') {
            residente = false;
            preguntaTerminada = true; // Forzamos la salida del bucle.

        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
        }
    } while (!preguntaTerminada);

    // Establecemos las tarifas según si el usuario es residente o no.
    BigDecimal precioTramo1 = BigDecimal.valueOf((residente ? 0.10 : 0.25));
    BigDecimal precioTramo2 = BigDecimal.valueOf((residente ? 0.20 : 0.45));
    BigDecimal precioTramo3 = BigDecimal.valueOf((residente ? 0.40 : 0.85));
    BigDecimal precioTramo4 = BigDecimal.valueOf((residente ? 0.60 : 1.25));
    BigDecimal precioTramo5 = BigDecimal.valueOf((residente ? 0.80 : 1.70));

    // Mostramos las tarifas, pedimos al usuario que introduzca una cantidad de dinero y la comparamos con los precios de cada tramo.
    final int SEGUNDOS_TRAMO_1 = 900, SEGUNDOS_TRAMO_2 = 1790, SEGUNDOS_TRAMO_3 = 3571, SEGUNDOS_TRAMO_4 = 5352, SEGUNDOS_TRAMO_5 = 7200;
    BigDecimal dineroIntroducido;
    int duracionTicketSegundos = 0;

    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        IO.println("""
            
                +===========================================================================+
                |                            TARIFAS Y HORARIOS                             |
                +---------------------------------------------------------------------------+
                |  TARIFA    DURACIÓN    | HORARIOS        | MAÑANAS       | TARDES         |
                +---------------------------------------------------------------------------+
                |  %5.2f €   00:15:00    | Lunes a viernes | 09:00 - 14:00 | 17:00 - 21:00  |
                |  %5.2f €   00:29:50    | Sábados         | 09:00 - 14:00 |                |
                |  %5.2f €   00:59:31    |                                                  |
                |  %5.2f €   01:29:12    | Fecha y hora actual:                             |
                |  %5.2f €   02:00:00    | %-47s  |
                +===========================================================================+
            """.formatted(precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5, inicioTicketFormateado));

        // Pedimos el dinero conviertiendo ',' en '.' para evitar un fallo según como el usuario introduzca la cantidad
        dineroIntroducido = BigDecimal.valueOf(Double.parseDouble(IO.readln("Introduce una cantidad de euros: ").replace(',', '.')));

        if (dineroIntroducido.compareTo(precioTramo1) < 0 ) { // Si se introduce dinero insuficiente.
            IO.readln("ERROR: Cantidad insuficiente. Pulsa enter para volver a intentarlo.");

            // Comparamos con cada tramo.
        } else if (dineroIntroducido.compareTo(precioTramo2) < 0) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_1;
        } else if (dineroIntroducido.compareTo(precioTramo3) < 0) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_2;
        } else if (dineroIntroducido.compareTo(precioTramo4) < 0) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_3;
        } else if (dineroIntroducido.compareTo(precioTramo5) < 0) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_4;;
        } else {
            duracionTicketSegundos = SEGUNDOS_TRAMO_5;
        }
    } while (dineroIntroducido.compareTo(precioTramo1) < 0);

    // Comprobamos el día de la semana para determinar los horarios.

    switch (diaSemanaInicio) {
        case 1, 2, 3, 4, 5: // De lunes a viernes.

            if (horaInicio < 9) { // Antes del horario de mañanas.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0); // Forzamos a que el ticket empiece a las 9 de la mañana.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

            } else if (horaInicio < 14) { // Horario de mañanas.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
                // Si el ticket terminase después del horario de mañanas, nos saltamos las 3 horas hasta el horario de tardes.
                if (finTicket.getHour() >= 14) finTicket = finTicket.plusHours(3);

            } else if (horaInicio < 17) { // Antes del horario de tardes.
                inicioTicket = inicioTicket.withHour(17).withMinute(0).withSecond(0); // Forzamos a que el ticket empiece a las 17 de la tarde.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

            } else if (horaInicio < 21){ // Horario de tardes.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
                // Si el ticket terminase después del horario de tardes, nos saltamos las 12 horas hasta el horario de mañanas del día siguiente.
                if (finTicket.getHour() >= 21) finTicket = finTicket.plusHours(12);

            } else { // Después del horario de tardes.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0).plusDays(1); // Forzamos a que el ticket empiece a las 9 de la mañana del día siguiente.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
            }
            break;

        case 6: // Los sábados.

            if (horaInicio < 9) { // Antes del horario de mañanas.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0); // Forzamos a que el ticket empiece a las 9 de la mañana.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

            } else if (horaInicio < 14) { // Horario de mañanas.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
                // Si el ticket terminase después del horario de mañanas, nos saltamos las 43 horas hasta el horario de mañanas del lunes siguiente.
                if (finTicket.getHour() >= 14) finTicket = finTicket.plusHours(43);

            } else { // Después del horario de mañanas.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0).plusDays(2); // Forzamos a que el ticket empiece a las 9 de la mañana del lunes siguiente.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
            }
            break;

        case 7: // Los domingos.
            inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0).plusDays(1); // Forzamos a que el ticket empiece a las 9 de la mañana del día siguiente.
            finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
            break;

        default:
            IO.println("DÍA NO VÁLIDO");
    }

    // Actualizamos las variables de la fecha y hora de inicio que hayan podido modificarse.

    anioInicio = inicioTicket.getYear();
    mesInicio = inicioTicket.getMonthValue();
    diaMesInicio = inicioTicket.getDayOfMonth();
    diaSemanaInicio = inicioTicket.getDayOfWeek().getValue();

    textoDiaSemanaInicio = switch (diaSemanaInicio) {
        case 1 -> "lunes";
        case 2 -> "martes";
        case 3 -> "miércoles";
        case 4 -> "jueves";
        case 5 -> "viernes";
        case 6 -> "sábado";
        case 7 -> "domingo";
        default -> "DÍA NO VÁLIDO";
    };
    horaInicio = inicioTicket.getHour();
    minutoInicio = inicioTicket.getMinute();
    segundoInicio = inicioTicket.getSecond();

    // Fecha y hora de inicio en formato fácil de leer. 0d rellena con ceros a la izquierda, y 2d indica la longitud del número.
    inicioTicketFormateado = "%02d:%02d:%02d del %02d-%02d-%d, %s".formatted(horaInicio, minutoInicio, segundoInicio, diaMesInicio, mesInicio, anioInicio, textoDiaSemanaInicio);

    // Extraemos de la fecha y hora de fin todas las variables necesarias.
    int anioFin = finTicket.getYear();
    int mesFin = finTicket.getMonthValue();
    int diaMesFin = finTicket.getDayOfMonth();
    int diaSemanaFin = finTicket.getDayOfWeek().getValue();

    String textoDiaSemanaFin = switch (diaSemanaFin) {
        case 1 -> "lunes";
        case 2 -> "martes";
        case 3 -> "miércoles";
        case 4 -> "jueves";
        case 5 -> "viernes";
        case 6 -> "sábado";
        case 7 -> "domingo";
        default -> "DÍA NO VÁLIDO";
    };
    int horaFin = finTicket.getHour();
    int minutoFin = finTicket.getMinute();
    int segundoFin = finTicket.getSecond();

    // Fecha y hora de fin en formato fácil de leer. 0d rellena con ceros a la izquierda, y 2d indica la longitud del número.
    String finTicketFormateado = "%02d:%02d:%02d del %02d-%02d-%d, %s".formatted(horaFin, minutoFin, segundoFin, diaMesFin, mesFin, anioFin, textoDiaSemanaFin);

    // Reiniciamos las variables que vamos a reutilizar.
    respuesta = 'X';
    preguntaTerminada = false;

    // Pedimos al usuario confirmar la operación.
    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        IO.println("""
                Dinero introducido:          %.2f €
                Inicio de estacionamiento:   %s
                Fin de estacionamiento:      %s""".formatted(dineroIntroducido, inicioTicketFormateado, finTicketFormateado));

        respuesta = IO.readln("\n¿Confirmas la operación? (S/N) ").charAt(0);

        if (Character.toLowerCase(respuesta) == 's') {
            contadorTickets++;
            contadorIngresos.add(dineroIntroducido);

            for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                IO.println("");
            }

            // A partir de aqui empieza la lógica de generar el numero de ticket

            final String ABECEDARIO = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; // De aquí se sacará la letra de control

            // Cogemos las horas y minutos del inicio del ticket y lo juntamos, eso será el numero base de numero
            // de ticket

            numBaseTicket = (horaInicio * 10000) + (minutoInicio * 100) + (segundoInicio);

            // Multiplicamos numBaseTicket por 7 y luego lo dividimos por 26 (asi el resto dará un numero de 0 a 25,
            // numero de letras que tenemos en ABECEDARIO

            posicionAbecedario = (numBaseTicket * 7) % 26;

            // buscamos esa posicion en ABECEDARIO

            letraControl = ABECEDARIO.charAt(posicionAbecedario);

            // Para el numero de ticket, añadimos una R para residentes y una X para no Residentes


            if (residente) {

                identificadorTicket = ("MA-" + numBaseTicket + "-R" + letraControl);

            } else {

                identificadorTicket = ("MA-" + numBaseTicket + "-X" + letraControl);
            }

            IO.println("¡Operación completada!");
            IO.print("Imprimiendo ticket");

            try {
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(800);
                    IO.print(".");
                }
                Thread.sleep(800);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            IO.println();

            // Preparamos las variables que vamos a necesitar para pintar el ticket

            String horaInicioFormateada = ("%02d:%02d:%02d".formatted(horaInicio, minutoInicio, segundoInicio));
            String horaFinFormateada = ("%02d:%02d:%02d".formatted(horaFin, minutoFin, segundoFin));
            importePagado = "%.2f €".formatted(dineroIntroducido);

            // Mostramos el ticket.

            IO.readln("""
                    
                     +=======================================+
                     |        AYUNTAMIENTO DE MARTOS         |
                     |      Plaza de la Fuente Nueva, 1      |
                     |          23600 Martos (Jaén)          |
                     +=======================================+
                     |      ZONA AZUL - ESTACIONAMIENTO      |
                     +---------------------------------------+
                     | Ticket n.:     %-22s |
                     | Emitido el:    %-22s |
                     | Hora inicio:   %-22s |
                     +---------------------------------------+
                     | Importe:       %-22s |
                     | Vence el día:  %-22s |
                     | Hora de fin:   %-22s |
                     +=======================================+
                     |     CONSERVE ESTE TICKET VISIBLE      |
                     |         GRACIAS POR SU VISITA         |
                     +=======================================+
                    
                    Pulsa enter para volver al menú principal."""
                    .formatted(identificadorTicket, inicioTicketFormateado.substring(13, 23), horaInicioFormateada,
                            importePagado, finTicketFormateado.substring(13, 23), horaFinFormateada));

            preguntaTerminada = true; // Forzamos la salida del bucle.

        } else if (Character.toLowerCase(respuesta) == 'n') {
            IO.readln("Operación cancelada. Pulsa enter para volver al menú principal.");
            preguntaTerminada = true; // Forzamos la salida del bucle.

        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
        }
    } while (!preguntaTerminada);
}