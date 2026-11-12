//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

void main() {

    // MENU PRINCIPAL

    // DECLARACION DE VARIABLES

    int opcion = 0 ;

    boolean apagar = false;

    boolean volverMenuPrincipal = false;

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

            opcion = Integer.parseInt(IO.readln("Elija una opcion para continuar (1 - 4): "));

            if (opcion < 1 || opcion > 4) IO.println("Opcion no valida. Tiene que estar entre 1 y 4");


        } while (opcion < 1 || opcion > 4);

        switch (opcion) {





            case 1 -> {
                // Hacer operaciones de obtener ticket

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

                finTicket = inicioTicket.plusSeconds(duracionTicket); // Calcula cuanto dura el ticket en base al
                // dinero introducido

                // Pasamos la duracionTicket a Horas, Minutos y segundos

                horasDuracion = duracionTicket / 3600;
                minutosDuracion = (duracionTicket % 3600) / 60;
                segundosDuracion = duracionTicket % 60;

                // Le damos formato al finTicket y se lo aplicamos

                DateTimeFormatter formatoFinTicket = DateTimeFormatter.ofPattern("HH:mm:ss"); // Formato finTicket
                String finTicketFormateado = finTicket.format(formatoFinTicket);

                // Limpiamos la pantalla, mostramos un resumen del pago y la duración del ticket y pedimos
                // confirmación al usuario.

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

                        IO.readln("Pulse ENTER para imprimir su ticket ");

                        for (int i = 0; i < 100; i++) {
                            IO.println("");
                        }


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

                IO.readln("Pulse ENTER para acabar ");

                for (int i = 0; i < 100; i++) {
                    IO.println("");
                }
            }






            case 2 -> {
                // Hacer las operaciones de anular multa
            }

            case 3 -> {
                // Hacer operaciones de consultar fecha y hora actual, tarifas y horarios

                // Limipiamos la pantalla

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
                    |                                                            |
                    |                     FECHA Y HORA ACTUAL                    |
                    |                                                            |
                    +------------------------------------------------------------+
                    |                                                            |
                    |                         %s                         |
                    |                          %s                          |
                    |                                                            |
                    +============================================================+
            """.formatted(fecha, hora)); // He calculado los espacios que tengo que dejar a cada lado para que
                // la fecha y hora esten centrados en el marco y entre ellos

                // CONSULTAR TARIFAS

                // Declaración de las tarifas

                String noRes1 = "0,25 €", noRes2 = "0,45 €", noRes3 = "0,85 €", noRes4 = "1,25 €", noRes5 = "1,70 €";
                String res1 = "0,10 €", res2 = "0,20 €", res3 = "0,40 €", res4 = "0,60 €", res5 = "0,80 €";

                // Las he usado aquí como String, ya que me venía mejor para centrarlas en el marco, más facil. Además, como
                // en esta pantalla no se van a hacer cálculos, solo mostrar datos, sería más cómodo.

                // Pintar las tarifas

                IO.println("""
                
                +============================================================+
                |                                                            |
                |                          TARIFAS                           |
                |                                                            |
                +------------------------------------------------------------+
                |                                                            |
                |     DURACION        NO RESIDENTES        RESIDENTES        |
                |                                                            |
                +------------------------------------------------------------+
                |                                                            |
                |     00:15:00           %-6s              %-6s          |
                |                                                            |
                |     00:29:50           %-6s              %-6s          |
                |                                                            |
                |     00:59:31           %-6s              %-6s          |
                |                                                            |
                |     01:29:12           %-6s              %-6s          |
                |                                                            |
                |     02:00:00           %-6s              %-6s          |
                |                                                            |
                +============================================================+
        """.formatted(noRes1, res1, noRes2, res2, noRes3, res3, noRes4, res4, noRes5, res5));

                // CONSULTAR HORARIOS

                IO.println("""
                
                +============================================================+
                |                                                            |
                |                          HORARIOS                          |
                |                                                            |
                +------------------------------------------------------------+
                |                                                            |
                |     Lunes a viernes   09:00 – 14:00  y  17:00 – 21:00      |
                |                                                            |
                |     Sábado            09:00 – 14:00                        |
                |                                                            |
                +============================================================+
        """); // Aquí simplemente he añadido los datos para visualizarlos

//                IO.println(");
                IO.readln("Pulse ENTER para volver al menú principal");

                for (int i = 0; i < 100; i++) {
                    IO.println("");
                }

            }

            case 4 -> {

                // Limpiamos la pantalla

                for (int i = 0; i < 100; i++) {
                    IO.println("");
                }

                // Hacer operaciones del menu de administrador


                final String USUARIO = "ControladorMartos";
                final String CLAVE = "1234"; //V9#mQ2!xR7;
                String confirmacionApagado = "";

                String usuarioTeclado = "", claveTeclado = "";

                opcion = 0;

                // 1. Pedimos usuario y contraseña para poder acceder al menu administrador

                do { // el bucle se repite mientras el usuario o clave no sean correctas
                    usuarioTeclado = IO.readln("Introduzca Usuario: ");
                    claveTeclado = IO.readln("Introduzca Clave: ");

                    if (!usuarioTeclado.equals(USUARIO) || !claveTeclado.equals(CLAVE)) {
                        IO.println("Usuario o clave incorrectos. Vuelva a intentarlo");

                    } else IO.println("Identificación correcta. Puede acceder al menú administrador.");

                } while (!usuarioTeclado.equals(USUARIO) || !claveTeclado.equals(CLAVE));

                // El programa espera a que el usuario pulse enter para continuar con la ejecucion

                IO.readln("Pulse ENTER para continuar ");

                // limpiamos pantalla

                for (int i = 0; i < 100; i++) {
                    IO.println("");
                }

                // Mostramos el menú administrador

                volverMenuPrincipal = false; // Reseteamos la variable

                do {
                    do {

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

                        opcion = Integer.parseInt(IO.readln("Elija una opcion para continuar (1 - 4): "));

                        if (opcion < 1 || opcion > 4) IO.println("Opcion no valida. Tiene que estar entre 1 y 4");


                    } while (opcion < 1 || opcion > 4);

                    switch (opcion) {

                        case 1 -> {
                            // Hacer operaciones de obtener ticket
                        }

                        case 2 -> {
                            // Hacer las operaciones de anular multa
                        }

                        case 3 -> {
                            // Hacer operaciones de consultar fecha y hora actual, tarifas y horarios

                            confirmacionApagado = IO.readln("¿Está seguro de que quiere apagar el software? (s/n) ");

                            if (confirmacionApagado.equals("s")) apagar = true;
                        }

                        case 4 -> {
                            volverMenuPrincipal = true;

                            for (int i = 0; i < 100; i++) {
                                IO.println(" ");
                            }
                        }
                    }

                } while (!volverMenuPrincipal && !apagar);
            }

            default -> IO.println("Esa opcion no es valida. Tiene que estar entre 1 y 4");

        }
    } while (!apagar);


}
