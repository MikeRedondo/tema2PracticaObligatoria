void main() {
//    LocalDateTime ahora = LocalDateTime.now();
//    LocalDateTime fin = ahora.plusMinutes(89).plusSeconds(12);   // tramo de 01:29:12
//
//    int hora = ahora.getHour();
//    int diaSemana = ahora.getDayOfWeek().getValue();   // 1 = lunes … 7 = domingo
//
//    long minutosQueQuedan = ChronoUnit.MINUTES.between(ahora, fin);

    // Aquí empieza mi código.

    LocalDateTime inicioTicket, finTicket;
    final int SEGUNDOS_TRAMO_1 = 900, SEGUNDOS_TRAMO_2 = 1790, SEGUNDOS_TRAMO_3 = 3571, SEGUNDOS_TRAMO_4 = 5352, SEGUNDOS_TRAMO_5 = 7200;
    int duracionTicket = 0;
    boolean residente = false, confirmarResidente = false, confirmarCompra = false;
    final int INICIO_MANIANAS = 9, FIN_MANIANAS = 14, INICIO_TARDES = 17, FIN_TARDES = 21;
    double dineroIntroducido, precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5;
    String respuestaResidente, respuestaCompra;

    // Inicializamos la hora a la que se saca el ticket y limpiamos la pantalla.

    inicioTicket = LocalDateTime.now();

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

    // Mostramos las tarifas, pedimos al usuario que introduzca una cantidad de dinero y la comparamos con los precios de cada tramo.

    do {
        IO.println("""
            
            Duración    Tarifa
            ------------------
            00:15:00    %.2f €
            00:29:50    %.2f €
            00:59:31    %.2f €
            01:29:12    %.2f €
            02:00:00    %.2f €
            """.formatted(precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5));
        IO.println("Hora de inicio del ticket: " + inicioTicket);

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

    finTicket = inicioTicket.plusSeconds(duracionTicket);

    // Limpiamos la pantalla, mostramos un resumen del pago y la duración del ticket y pedimos confirmación al usuario.

    for (int i = 0; i < 100; i++) {
        IO.println("");
    }

    confirmarCompra = false; // Lo reiniciamos para que el bucle no termine tras un input inválido.

    do {
        IO.println("Dinero introducido: %.2f €".formatted(dineroIntroducido));
        IO.println("Duración del ticket: %d segundos".formatted(duracionTicket));
        IO.println("Hora de inicio del ticket: " + inicioTicket);
        IO.println("Hora de fin del ticket:    " + finTicket);

        respuestaCompra = IO.readln("¿Confirmas el pago? (S/N) ");

        if (respuestaCompra.equalsIgnoreCase("S")) {
            IO.println("¡Pago confirmado!");
            confirmarCompra = true;
        } else if (respuestaCompra.equalsIgnoreCase("N")) {
            IO.println("Pago cancelado.");
            confirmarCompra = true;
        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
            for (int i = 0; i < 100; i++) {
                IO.println("");
            }
        }
    } while (!confirmarCompra);

}