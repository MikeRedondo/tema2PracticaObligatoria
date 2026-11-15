//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

void main() {

    // MENU PRINCIPAL

    // DECLARACIÓN DE VARIABLES

    int opcion;
    boolean apagar = false, volverMenuPrincipal;
    int contadorTickets = 0, contadorMultas = 0;
    BigDecimal contadorIngresos = BigDecimal.valueOf(0), contadorIngresosMultas = BigDecimal.valueOf(0);
    final String ABECEDARIO = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; // De aquí se sacará la letra de control para el número del ticket.


    do {

        do {
            IO.println("""
                            +============================================================+
                            |                                                            |
                            |          🚗        ZONA AZUL DE MARTOS          🚗         |
                            |                                                            |
                            +============================================================+
                            |                                                            |
                            |                       MENU PRINCIPAL                       |
                            |                                                            |
                            +------------------------------------------------------------+
                            |                                                            |
                            |    1. Obtener un ticket                                    |
                            |                                                            |
                            |    2. Anular una multa                                     |
                            |                                                            |
                            |    3. Consultar fecha y hora actual, tarifas y horarios    |
                            |                                                            |
                            |    4. Menú de administrador                                |
                            |                                                            |
                            +============================================================+
                    """); // pinta el menu con las opciones

            // Lee la opcion elegida por el usuario

            opcion = Integer.parseInt(IO.readln("Elija una opción para continuar (1 - 4): "));

            if (opcion < 1 || opcion > 4) {
                IO.readln("Opción invalida. Pulsa enter para volver a intentarlo.");
                for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                    IO.println("");
                }
            }


        } while (opcion < 1 || opcion > 4);

        switch (opcion) {

            case 1 -> {
                // Hacer operaciones de obtener ticket

                // Declaramos e inicializamos variables.
                char respuesta, letraControl;
                boolean preguntaTerminada = false, residente = false;
                LocalDateTime inicioTicket = null, finTicket = null;
                int numBaseTicket, posicionAbecedario;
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
                        String fechaSimuladaString = "%s-%s-%sT%s:%s:%s".formatted(anioSimulado, mesSimulado,
                                diaMesSimulado, horaSimulada, minutosSimulados, segundosSimulados);

                        // El String anterior ya convertido a LocalDateTime.
                        inicioTicket = LocalDateTime.parse(fechaSimuladaString);
                        IO.println("Fecha simulada: " + inicioTicket);

                        preguntaTerminada = true; // Forzamos la salida del bucle.

                    } else {
                        IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
                    }
                } while (!preguntaTerminada);

                // Reiniciamos las variables que vamos a reutilizar.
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

                // Fecha y hora de inicio en formato fácil de leer. 0d rellena con ceros a la izquierda,
                // y 2d indica la longitud del número.

                String inicioTicketFormateado = "%02d:%02d:%02d del %02d-%02d-%d, %s"
                        .formatted(horaInicio, minutoInicio, segundoInicio, diaMesInicio, mesInicio, anioInicio,
                                textoDiaSemanaInicio);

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

                    // Pedimos el dinero convirtiendo ',' en '.' para evitar un fallo según como el usuario introduzca la cantidad

                    dineroIntroducido = BigDecimal.valueOf(Double.parseDouble(IO.readln
                            ("Introduce una cantidad de euros: ").replace(',', '.')));

                    if (dineroIntroducido.compareTo(precioTramo1) < 0) { // Si se introduce dinero insuficiente.
                        IO.readln("ERROR: Cantidad insuficiente. Pulsa enter para volver a intentarlo.");

                        // Comparamos con cada tramo.
                    } else if (dineroIntroducido.compareTo(precioTramo2) < 0) {
                        duracionTicketSegundos = SEGUNDOS_TRAMO_1;
                    } else if (dineroIntroducido.compareTo(precioTramo3) < 0) {
                        duracionTicketSegundos = SEGUNDOS_TRAMO_2;
                    } else if (dineroIntroducido.compareTo(precioTramo4) < 0) {
                        duracionTicketSegundos = SEGUNDOS_TRAMO_3;
                    } else if (dineroIntroducido.compareTo(precioTramo5) < 0) {
                        duracionTicketSegundos = SEGUNDOS_TRAMO_4;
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

                        } else if (horaInicio < 21) { // Horario de tardes.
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
                        contadorIngresos = contadorIngresos.add(dineroIntroducido);

                        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                            IO.println("");
                        }

                        // A partir de aquí empieza la lógica de generar el número de ticket

                        LocalDateTime fechaTicket = LocalDateTime.now();

                        // Cogemos las horas y minutos del inicio del ticket y lo juntamos, eso será el número base de número
                        // de ticket

                        numBaseTicket = (fechaTicket.getHour() * 10000) + (fechaTicket.getMinute() * 100) + (fechaTicket.getSecond());

                        // Multiplicamos numBaseTicket por 7 y luego lo dividimos por 26 (asi el resto dará un número de 0 a 25,
                        // número de letras que tenemos en ABECEDARIO

                        posicionAbecedario = (numBaseTicket * 7) % 26;

                        // buscamos esa posicion en ABECEDARIO

                        letraControl = ABECEDARIO.charAt(posicionAbecedario);

                        // Añadimos un 0 antes de numBaseTicket si la hora es un solo dígito para que todos los códigos tengan
                        // la misma longitud.
                        if (fechaTicket.getHour() < 10) identificadorTicket = "MA-0" + numBaseTicket;
                        else identificadorTicket = "MA-" + numBaseTicket;

                        // Para el número de ticket, añadimos una R para residentes y una X para no Residentes
                        if (residente) identificadorTicket = identificadorTicket + "-R" + letraControl;
                        else identificadorTicket = identificadorTicket + "-X" + letraControl;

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
                                
                                Pulsa enter para volver al menú principal"""
                                .formatted(identificadorTicket, inicioTicketFormateado.substring(13, 23), horaInicioFormateada,
                                        importePagado, finTicketFormateado.substring(13, 23), horaFinFormateada));

                        preguntaTerminada = true; // Forzamos la salida del bucle.

                        for (int i = 0; i < 100; i++) {
                            IO.println(" ");
                        }

                    } else if (Character.toLowerCase(respuesta) == 'n') {
                        IO.readln("Operación cancelada. Pulsa enter para volver al menú principal.");
                        preguntaTerminada = true; // Forzamos la salida del bucle.

                        // Limpiamos pantalla
                        for (int i = 0; i < 100; i++) {
                            IO.println("");
                        }

                    } else {
                        IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
                    }
                } while (!preguntaTerminada);
            }


            case 2 -> {
                // Menú de anular multas

                // Limpiamos pantalla

                for (int i = 0; i < 100; i++) {
                    IO.println(" ");
                }

                // Pintamos el nuevo menú de anular multas dentro de un do while para que se repita mientras que el usuario no
                // quiera volver al menú principal

                volverMenuPrincipal = false; // Reseteamos la variable

                do {
                    do {
                        IO.println("""
                                        +============================================================+
                                        |                                                            |
                                        |                        ANULAR MULTA                        |
                                        |                                                            |
                                        +------------------------------------------------------------+
                                        |                                                            |
                                        |    1. Por exceder el tiempo permitido           3,00 €     |
                                        |                                                            |
                                        |    2. Por carecer de ticket                     6,00 €     |
                                        |                                                            |
                                        |    3. Volver al menú principal                             |
                                        |                                                            |
                                        +============================================================+
                                """); // pinta el menu con las opciones

                        // Lee la opcion elegida por el usuario

                        opcion = Integer.parseInt(IO.readln("Elija una opción para continuar (1 - 3): "));

                        if (opcion < 1 || opcion > 3) {
                            IO.readln("Opción invalida. Pulsa enter para volver a intentarlo.");
                            for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                                IO.println("");
                            }
                        }

                    } while (opcion < 1 || opcion > 3);

                    boolean anularMulta = false;
                    BigDecimal precioMulta = BigDecimal.valueOf(0);
                    String motivo = "";

                    switch (opcion) {

                        case 1: // Multa por exceder el tiempo permitido.
                            precioMulta = BigDecimal.valueOf(3);
                            anularMulta = true;
                            motivo = "Tiempo excedido";
                            break;

                        case 2: // Multa por carecer de ticket.
                            precioMulta = BigDecimal.valueOf(6);
                            anularMulta = true;
                            motivo = "Sin ticket";
                            break;

                        case 3: // Volver al menú principal.
                            volverMenuPrincipal = true;

                            for (int i = 0; i < 100; i++) {
                                IO.println(" ");
                            }
                            break;

                        default:
                            IO.readln("Opción invalida. Pulsa enter para volver a intentarlo.");
                            for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                                IO.println("");
                            }
                    }

                    if (anularMulta) { // Iniciamos el proceso de cancelar la multa si el usuario lo ha seleccionado.
                        if (opcion == 1) { // Si la multa es por exceso de tiempo, pedimos al usuario introducir el número del ticket.

                            boolean numCorrecto = false;
                            String numTicket;

                            do {
                                for (int i = 0; i < 100; i++) {
                                    IO.println(" ");
                                }

                                numTicket = IO.readln("Introduce el número del ticket, o 'X' para cancelar la operación: ");

                                if (numTicket.equalsIgnoreCase("X")) { // Si el usuario cancela la anulación.
                                    volverMenuPrincipal = true;

                                    for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                                        IO.println(" ");
                                    }
                                } else if (numTicket.length() == 12) { // Que tenga la longitud exacta.
                                    int posicionAbecedario, numBaseTicket;
                                    numBaseTicket = Integer.parseInt(numTicket.substring(3, 9));
                                    posicionAbecedario = (numBaseTicket * 7) % 26;
                                    char letraControl = ABECEDARIO.charAt(posicionAbecedario);

                                    if (numTicket.startsWith("MA-") && (numTicket.charAt(10) == 'R' || numTicket.charAt(10) == 'X') && numTicket.charAt(11) == letraControl) {
                                        numCorrecto = true;
                                    } else IO.readln("ERROR: Código incorrecto. Pulsa enter para volver a intentarlo.");

                                } else IO.readln("ERROR: Código incorrecto. Pulsa enter para volver a intentarlo.");

                            } while (!numCorrecto && !volverMenuPrincipal);

                        }

                        if (!volverMenuPrincipal) {
                            BigDecimal dineroIntroducido;
                            int numBaseTicket, posicionAbecedario;
                            String identificadorTicket, importePagado;
                            char letraControl;
                            LocalDateTime fechaMulta = LocalDateTime.now();

                            do {

                                for (int i = 0; i < 100; i++) {
                                    IO.println(" ");
                                }

                                dineroIntroducido = BigDecimal.valueOf(Double.parseDouble(IO.readln
                                        ("Introduzca %.2f € para anular la multa: ".formatted(precioMulta)).replace(',', '.')));

                                if (dineroIntroducido.compareTo(precioMulta) < 0) { // Si se introduce dinero insuficiente.
                                    IO.readln("ERROR: Cantidad insuficiente. Pulsa enter para volver a intentarlo.");
                                }
                            } while (dineroIntroducido.compareTo(precioMulta) < 0);

                            // A partir de aquí empieza la lógica de generar el número de ticket de multa.

                            // Cogemos las horas y minutos del inicio del ticket y lo juntamos, eso será el número base de número
                            // de ticket

                            numBaseTicket = (fechaMulta.getHour() * 10000) + (fechaMulta.getMinute() * 100) + (fechaMulta.getSecond());

                            // Multiplicamos numBaseTicket por 7 y luego lo dividimos por 26 (asi el resto dará un número de 0 a 25,
                            // número de letras que tenemos en ABECEDARIO

                            posicionAbecedario = (numBaseTicket * 7) % 26;

                            // buscamos esa posicion en ABECEDARIO

                            letraControl = ABECEDARIO.charAt(posicionAbecedario);

                            // Añadimos un 0 antes de numBaseTicket si la hora es un solo dígito para que todos los códigos tengan
                            // la misma longitud.
                            if (fechaMulta.getHour() < 10) identificadorTicket = "MU-0" + numBaseTicket;
                            else identificadorTicket = "MU-" + numBaseTicket;

                            // Para el número de ticket, añadimos una T por exceder el tiempo y una N por no tener ticket.

                            if (opcion == 1) identificadorTicket = identificadorTicket + "-T" + letraControl;
                            else identificadorTicket = identificadorTicket + "-N" + letraControl;


                            for (int i = 0; i < 100; i++) {
                                IO.println(" ");
                            }

                            contadorMultas++;
                            contadorIngresosMultas = contadorIngresosMultas.add(dineroIntroducido);

                            IO.println("¡Operación completada!");
                            IO.print("Imprimiendo ticket de anulación de multa");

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

                            // Preparamos las variables que vamos a necesitar para pintar el ticket de anulación de multa

                            importePagado = "%.2f €".formatted(dineroIntroducido);

                            // Mostramos el ticket.

                            IO.readln("""
                                    
                                             +=======================================+
                                             |        AYUNTAMIENTO DE MARTOS         |
                                             |      Plaza de la Fuente Nueva, 1      |
                                             |          23600 Martos (Jaén)          |
                                             +=======================================+
                                             |       ZONA AZUL - ANULAR MULTA        |
                                             +---------------------------------------+
                                             | Ticket n.:     %-22s |
                                             | Motivo:        %-22s |
                                             | Importe:       %-22s |
                                             +=======================================+
                                    
                                    Pulsa enter para volver al menú principal"""
                                    .formatted(identificadorTicket, motivo, importePagado));

                            volverMenuPrincipal = true; // Forzamos la salida del bucle.

                            for (int i = 0; i < 100; i++) {
                                IO.println(" ");
                            }
                        }
                    }
                } while (!volverMenuPrincipal);
            }

            // Preguntamos cuál es el identificador del ticket y validamos que haya sido producida por nuestro parquímetro


            case 3 -> {
                // Hacer operaciones de consultar fecha y hora actual, tarifas y horarios

                // Limpiamos la pantalla

                for (int i = 0; i < 100; i++) {
                    IO.println("");
                }

                // CONSULTAR FECHA Y HORA ACTUAL

                LocalDateTime ahora = LocalDateTime.now(); // Cogemos la fecha y hora actual del dispositivo

                // Damos formato a la fecha y a la hora

                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");

                // Pintamos la fecha y hora por pantalla

                String fecha = ahora.format(formatoFecha);
                String hora = ahora.format(formatoHora);

                IO.println("""
                                +============================================================+
                                |                     FECHA Y HORA ACTUAL                    |
                                +------------------------------------------------------------+
                                |                         %s                         |
                                |                          %s                          |
                                +============================================================+
                        """.formatted(fecha, hora)); // He calculado los espacios que tengo que dejar a cada lado para que
                // la fecha y hora estén centrados en el marco y entre ellos

                // CONSULTAR TARIFAS

                // Declaración de las tarifas

                String noRes1 = "0,25 €", noRes2 = "0,45 €", noRes3 = "0,85 €", noRes4 = "1,25 €", noRes5 = "1,70 €";
                String res1 = "0,10 €", res2 = "0,20 €", res3 = "0,40 €", res4 = "0,60 €", res5 = "0,80 €";

                // Las he usado aquí como String, ya que me venía mejor para centrarlas en el marco, más fácil. Además, como
                // en esta pantalla no se van a hacer cálculos, solo mostrar datos, sería más cómodo.

                // Pintar las tarifas

                IO.println("""
                                +============================================================+
                                |                          TARIFAS                           |
                                +------------------------------------------------------------+
                                |     DURACIÓN        NO RESIDENTES        RESIDENTES        |
                                +------------------------------------------------------------+
                                |     00:15:00           %-6s              %-6s          |
                                |     00:29:50           %-6s              %-6s          |
                                |     00:59:31           %-6s              %-6s          |
                                |     01:29:12           %-6s              %-6s          |
                                |     02:00:00           %-6s              %-6s          |
                                +============================================================+
                        """.formatted(noRes1, res1, noRes2, res2, noRes3, res3, noRes4, res4, noRes5, res5));

                // CONSULTAR HORARIOS

                IO.println("""
                                +============================================================+
                                |                          HORARIOS                          |
                                +------------------------------------------------------------+
                                |     Lunes a viernes   09:00 – 14:00  y  17:00 – 21:00      |
                                |     Sábado            09:00 – 14:00                        |
                                +============================================================+
                        """); // Aquí simplemente he añadido los datos para visualizarlos

//                IO.println(");
                IO.readln("Pulse ENTER para volver al menú principal.");

                for (int i = 0; i < 100; i++) {
                    IO.println("");
                }

            }

            case 4 -> {

                volverMenuPrincipal = false; // Reseteamos la variable
                boolean administrador = false;

                do {
                    if (!administrador) {
                        do {
                            for (int i = 0; i < 100; i++) { // Limpiamos la pantalla
                                IO.println("");
                            }

                            // Declaramos las variables para acceder al menú de administrador
                            final String USUARIO = "ControladorMartos";
                            final String CLAVE = "1234";
                            String usuarioTeclado, claveTeclado;

                            // 1. Pedimos usuario y contraseña para poder acceder al menu administrador. Si falla, volvemos al menú principal.
                            usuarioTeclado = IO.readln("Introduzca Usuario: ");
                            claveTeclado = IO.readln("Introduzca Clave: ");

                            if (!usuarioTeclado.equals(USUARIO) || !claveTeclado.equals(CLAVE)) {
                                IO.readln("Acceso denegado. Pulse enter para volver al menú principal.");
                                volverMenuPrincipal = true;
                                for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                                    IO.println(" ");
                                }
                            } else {
                                // El programa espera a que el usuario pulse enter para continuar con la ejecución
                                IO.readln("Acceso permitido. Pulse enter para acceder al menú de administrador.");
                                administrador = true;
                                for (int i = 0; i < 100; i++) { // Limpiamos pantalla
                                    IO.println("");
                                }
                            }
                        } while (!volverMenuPrincipal && !administrador);
                    }

                    if (administrador) {
                        do {
                            // Mostramos el menú administrador
                            IO.println("""
                                            +============================================================+
                                            |                                                            |
                                            |                     MENÚ ADMINISTRADOR                     |
                                            |                                                            |
                                            +============================================================+
                                            |                                                            |
                                            |                      ELIJA UNA OPCIÓN                      |
                                            |                                                            |
                                            +------------------------------------------------------------+
                                            |                                                            |
                                            |    1. Dinero ingresado en tickets y tickets generados      |
                                            |                                                            |
                                            |    2. Dinero ingresado por multas y multas anuladas        |
                                            |                                                            |
                                            |    3. Apagar el software                                   |
                                            |                                                            |
                                            |    4. Volver al menú principal                             |
                                            |                                                            |
                                            +============================================================+
                                    
                                    """); // pinta el menu con las opciones

                            // Lee la opcion elegida por el usuario

                            opcion = Integer.parseInt(IO.readln("Elija una opción para continuar (1 - 4): "));

                            if (opcion < 1 || opcion > 4) {
                                IO.readln("Opción invalida. Pulsa enter para volver a intentarlo.");
                                for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                                    IO.println("");
                                }
                            }


                        } while (opcion < 1 || opcion > 4);

                        switch (opcion) {

                            case 1 -> {
                                // Dinero ingresado en tickets y tickets generados

                                String ingresosFormateados = "%.2f €".formatted(contadorIngresos);
                                IO.println("""
                                                \n
                                                +===================================================+
                                                |  Dinero ingresado en tickets y tickets generados  |
                                                +---------------------------------------------------+
                                                | Total recaudado:   %-30s |
                                                | Tickets generados: %-30d |
                                                +===================================================+
                                        """.formatted(ingresosFormateados, contadorTickets));

                                IO.println();

                                IO.readln("Pulse ENTER para volver al Menú de Administrador");

                                for (int i = 0; i < 100; i++) {
                                    IO.println(" ");
                                }
                            }

                            case 2 -> {
                                // Dinero ingresado por multas y multas anuladas

                                String ingresosFormateados = "%.2f €".formatted(contadorIngresosMultas);
                                IO.println("""
                                                \n
                                                +===================================================+
                                                |  Dinero ingresado por multas y multas anuladas    |
                                                +---------------------------------------------------+
                                                | Total recaudado:   %-30s |
                                                | Multas anuladas  : %-30d |
                                                +===================================================+
                                        """.formatted(ingresosFormateados, contadorMultas));

                                IO.println();

                                IO.readln("Pulse ENTER para volver al Menú de Administrador");

                                for (int i = 0; i < 100; i++) {
                                    IO.println(" ");
                                }
                            }

                            case 3 -> {
                                // Apagar el software

                                String confirmacionApagado = IO.readln("¿Está seguro de que quiere apagar el software? (S/N) ");

                                if (confirmacionApagado.equalsIgnoreCase("s")) {
                                    apagar = true;
                                    IO.println("Apagando el sistema...");
                                } else if (confirmacionApagado.equalsIgnoreCase("n")){
                                    for (int i = 0; i < 100; i++) { // Limpiamos la pantalla
                                        IO.println("");
                                    }
                                } else {
                                    IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver al menú de administrador.");
                                    for (int i = 0; i < 100; i++) { // Limpiamos la pantalla
                                        IO.println("");
                                    }
                                }
                            }

                            case 4 -> {
                                volverMenuPrincipal = true;

                                for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                                    IO.println(" ");
                                }
                            }

                            default -> {
                                IO.readln("Opción invalida. Pulsa enter para volver a intentarlo.");
                                for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                                    IO.println("");
                                }
                            }
                        }
                    }
                } while (!volverMenuPrincipal && !apagar);
            }

            default -> {
                IO.readln("Opción invalida. Pulsa enter para volver a intentarlo.");
                for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
                    IO.println("");
                }
            }
        }
    } while (!apagar);


}
