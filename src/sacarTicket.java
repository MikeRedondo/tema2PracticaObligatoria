void main() {
    LocalDateTime ahora = LocalDateTime.now();
    LocalDateTime fin = ahora.plusMinutes(89).plusSeconds(12);   // tramo de 01:29:12

    int hora = ahora.getHour();
    int diaSemana = ahora.getDayOfWeek().getValue();   // 1 = lunes … 7 = domingo

    long minutosQueQuedan = ChronoUnit.MINUTES.between(ahora, fin);

    // Aquí empieza mi código.

    final int SEGUNDOS_TRAMO_1 = 900, SEGUNDOS_TRAMO_2 = 1790, SEGUNDOS_TRAMO_3 = 3571, SEGUNDOS_TRAMO_4 = 5352, SEGUNDOS_TRAMO_5 = 7200;
    boolean residente = false, confirmadoResidente = false;
    final int INICIO_MANIANAS = 9, FIN_MANIANAS = 14, INICIO_TARDES = 17, FIN_TARDES = 21;
    double dineroIntroducido, precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5;
    String respuestaResidente;


    // Preguntamos si el usuario es residente.

    confirmadoResidente = false; // Lo reiniciamos para que el bucle no termine tras un input inválido.

    do {
        respuestaResidente = IO.readln("¿Eres residente? (S/N) ");

        if (respuestaResidente.equalsIgnoreCase("S")) {
            residente = true;
            confirmadoResidente = true;
        } else if (respuestaResidente.equalsIgnoreCase("N")) {
            residente = false;
            confirmadoResidente = true;
        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
            for (int i = 0; i < 100; i++) {
                IO.println("");
            }
        }
    } while (!confirmadoResidente);

    // Limpiamos la pantalla, establecemos las tarifas según si el usuario es residente o no, y las mostramos.

    for (int i = 0; i < 100; i++) {
        IO.println("");
    }

    precioTramo1 = (residente ? 0.10 : 0.25);
    precioTramo2 = (residente ? 0.20 : 0.45);
    precioTramo3 = (residente ? 0.40 : 0.85);
    precioTramo4 = (residente ? 0.60 : 1.25);
    precioTramo5 = (residente ? 0.80 : 1.70);

    IO.println("""
            
            Duración    Tarifa
            ------------------
            00:15:00    %.2f €
            00:29:50    %.2f €
            00:59:31    %.2f €
            01:29:12    %.2f €
            02:00:00    %.2f €
            """.formatted(precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5));



}