void main() {

    // Declaramos e inicializamos variales.
    char respuesta = 'X';
    Boolean preguntaTerminada = false;
    LocalDateTime fechaYHoraDeInicioDelTicket;

    // Preguntamos al usuario si quiere usar la fecha y hora actual o simularla.
    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        respuesta = IO.readln("¿Quieres usar la fecha y hora actual? (S/N) ").charAt(0);

        if (Character.toLowerCase(respuesta) == 's') { // Usamos la fecha y hora actual.
            fechaYHoraDeInicioDelTicket = LocalDateTime.now();
            preguntaTerminada = true;

        } else if (Character.toLowerCase(respuesta) == 'n') { // Vamos a simular la fecha y hora.

            // Inicializamos y vamos guardando las variables para crear la fecha y hora manualmente.
            String fechaSimuladaString, anioSimulado, mesSimulado, diaMesSimulado, horaSimulada, minutosSimulados, segundosSimulados;
            anioSimulado = IO.readln("Introduce el año: ");
            mesSimulado = IO.readln("Introduce el mes: ");
            if (mesSimulado.length() == 1) mesSimulado = "0" + mesSimulado;
            diaMesSimulado = IO.readln("Introduce el día del mes: ");
            if (diaMesSimulado.length() == 1) diaMesSimulado = "0" + diaMesSimulado;
            horaSimulada = IO.readln("Introduce la hora: ");
            if (horaSimulada.length() == 1) horaSimulada = "0" + horaSimulada;
            minutosSimulados = IO.readln("Introduce los minutos: ");
            if (minutosSimulados.length() == 1) minutosSimulados = "0" + minutosSimulados;
            segundosSimulados = IO.readln("Introduce los segundos: ");
            if (segundosSimulados.length() == 1) segundosSimulados = "0" + segundosSimulados;
            fechaSimuladaString = "%s-%s-%sT%s:%s:%s".formatted(anioSimulado, mesSimulado, diaMesSimulado, horaSimulada, minutosSimulados, segundosSimulados);

            // El String anterior ya convertido a LocalDateTime.
            fechaYHoraDeInicioDelTicket = LocalDateTime.parse(fechaSimuladaString);
            IO.println("Fecha simulada: " + fechaYHoraDeInicioDelTicket);

            preguntaTerminada = true;

        } else {
            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
        }
    } while (!preguntaTerminada);

    // Reiniciamos las variables que vamos a reutilizar.
    respuesta = 'X';
    preguntaTerminada = false;

    // Preguntamos si el usuario es residente.

    do {
        for (int i = 0; i < 100; i++) { // Limpiamos la pantalla.
            IO.println("");
        }

        respuesta = IO.readln("¿Eres residente? (S/N) ").charAt(0);

//        if (respuestaResidente.equalsIgnoreCase("S")) {
//            residente = true;
//            confirmarResidente = true;
//        } else if (respuestaResidente.equalsIgnoreCase("N")) {
//            residente = false;
//            confirmarResidente = true;
//        } else {
//            IO.readln("ERROR: Respuesta inválida. Pulsa enter para volver a intentarlo.");
//            for (int i = 0; i < 100; i++) {
//                IO.println("");
//            }
//        }
//    } while (!confirmarResidente);
    } while (true);
}