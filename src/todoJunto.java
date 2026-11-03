void main() {

    // Declaramos e inicializamos variables.

    char respuesta = 'X';
    boolean preguntaTerminada = false;
    LocalDateTime inicioTicket = null;

    // Preguntamos al usuario si quiere usar la fecha y hora actual o simularla.

    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        respuesta = IO.readln("¿Quieres usar la fecha y hora actual? (S/N) ").charAt(0);

        if (Character.toLowerCase(respuesta) == 's') { // Usamos la fecha y hora actual.
            inicioTicket = LocalDateTime.now();
            preguntaTerminada = true;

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

            preguntaTerminada = true;

        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
        }
    } while (!preguntaTerminada);

    // Reiniciamos las variables que vamos a reutilizar.

    respuesta = 'X';
    preguntaTerminada = false;

    // Extraemos de la fecha y hora seleccionada todas las variables que nos harán falta más adelante.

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

    // Preguntamos si el usuario es residente.

    boolean residente = false; // Declaramos la variable.

    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        respuesta = IO.readln("¿Eres residente? (S/N) ").charAt(0);

        if (Character.toLowerCase(respuesta) == 's') {
            residente = true;
            preguntaTerminada = true;

        } else if (Character.toLowerCase(respuesta) == 'n') {
            preguntaTerminada = true;

        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
        }
    } while (!preguntaTerminada);

    // Reiniciamos las variables que vamos a reutilizar.
    respuesta = 'X';
    preguntaTerminada = false;

    // Establecemos las tarifas según si el usuario es residente o no.

    double precioTramo1 = (residente ? 0.10 : 0.25);
    double precioTramo2 = (residente ? 0.20 : 0.45);
    double precioTramo3 = (residente ? 0.40 : 0.85);
    double precioTramo4 = (residente ? 0.60 : 1.25);
    double precioTramo5 = (residente ? 0.80 : 1.70);

    // Mostramos las tarifas, pedimos al usuario que introduzca una cantidad de dinero y la comparamos con los precios de cada tramo.

    final int SEGUNDOS_TRAMO_1 = 900, SEGUNDOS_TRAMO_2 = 1790, SEGUNDOS_TRAMO_3 = 3571, SEGUNDOS_TRAMO_4 = 5352, SEGUNDOS_TRAMO_5 = 7200;
    double dineroIntroducido;
    int duracionTicketSegundos = 0;

    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        IO.println("""
            
            TARIFA             DURACIÓN             HORARIOS        | MAÑANAS       | TARDES
            ---------------------------             ----------------|---------------|--------------
            %.2f €             00:15:00             Lunes a viernes | 09:00 - 14:00 | 17:00 - 21:00
            %.2f €             00:29:50             Sábados         | 09:00 - 14:00 |
            %.2f €             00:59:31
            %.2f €             01:29:12
            %.2f €             02:00:00             Fecha y hora actual: %s
            """.formatted(precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5, inicioTicketFormateado));

        dineroIntroducido = Double.parseDouble(IO.readln("Introduce una cantidad de euros: ").replace(',', '.'));

        if (dineroIntroducido < precioTramo1) {
            IO.readln("ERROR: Cantidad insuficiente. Pulsa enter para volver a intentarlo.");

        } else if (dineroIntroducido < precioTramo2) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_1;
        } else if (dineroIntroducido < precioTramo3) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_2;
        } else if (dineroIntroducido < precioTramo4) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_3;
        } else if (dineroIntroducido < precioTramo5) {
            duracionTicketSegundos = SEGUNDOS_TRAMO_4;;
        } else {
            duracionTicketSegundos = SEGUNDOS_TRAMO_5;
        }
    } while (dineroIntroducido < precioTramo1);

    // Comprobamos el día de la semana para determinar los horarios.

    LocalDateTime finTicket;

    switch (diaSemanaInicio) {
        case 1, 2, 3, 4, 5 -> { // De lunes a viernes.

            if (horaInicio < 9) { // Antes del horario de mañanas.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0); // Forzamos a que el ticket empiece a las 9 de la mañana.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

                IO.println(inicioTicket);
                IO.println(finTicket);

            } else if (horaInicio < 14) { // Horario de mañanas.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
                // Si el ticket terminase después del horario de mañanas, nos saltamos las 3 horas hasta el horario de tardes.
                if (finTicket.getHour() >= 14) finTicket = finTicket.plusHours(3);

                IO.println(inicioTicket);
                IO.println(finTicket);

            } else if (horaInicio < 17) { // Antes del horario de tardes.
                inicioTicket = inicioTicket.withHour(17).withMinute(0).withSecond(0); // Forzamos a que el ticket empiece a las 17 de la tarde.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

                IO.println(inicioTicket);
                IO.println(finTicket);

            } else if (horaInicio < 21){ // Horario de tardes.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
                // Si el ticket terminase después del horario de tardes, nos saltamos las 12 horas hasta el horario de mañanas del día siguiente.
                if (finTicket.getHour() >= 21) finTicket = finTicket.plusHours(12);

                IO.println(inicioTicket);
                IO.println(finTicket);

            } else { // Después del horario de tardes.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0).plusDays(1); // Forzamos a que el ticket empiece a las 9 de la mañana del día siguiente.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

                IO.println(inicioTicket);
                IO.println(finTicket);
            }
        }
        case 6 -> { // Los sábados.

            if (horaInicio < 9) { // Antes del horario de mañanas.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0); // Forzamos a que el ticket empiece a las 9 de la mañana.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

                IO.println(inicioTicket);
                IO.println(finTicket);

            } else if (horaInicio < 14) { // Horario de mañanas.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);
                // Si el ticket terminase después del horario de mañanas, nos saltamos las 43 horas hasta el horario de mañanas del lunes siguiente.
                if (finTicket.getHour() >= 14) finTicket = finTicket.plusHours(43);

                IO.println(inicioTicket);
                IO.println(finTicket);

            } else { // Después del horario de mañanas.
                inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0).plusDays(2); // Forzamos a que el ticket empiece a las 9 de la mañana del lunes siguiente.
                finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

                IO.println(inicioTicket);
                IO.println(finTicket);
            }
        }
        case 7 -> { // Los domingos.
            inicioTicket = inicioTicket.withHour(9).withMinute(0).withSecond(0).plusDays(1); // Forzamos a que el ticket empiece a las 9 de la mañana del día siguiente.
            finTicket = inicioTicket.plusSeconds(duracionTicketSegundos);

            IO.println(inicioTicket);
            IO.println(finTicket);
        }
        default -> IO.println("DÍA NO VÁLIDO");

    }
}