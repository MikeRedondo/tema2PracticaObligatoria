//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDateTime;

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
                    |          🚗        ZONA AZUL DE MARTOS          🚗­      |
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

                volverMenuPrincipal = false;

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
                        }
                    }

                } while (!volverMenuPrincipal && !apagar);
            }

            default -> IO.println("Esa opcion no es valida. Tiene que estar entre 1 y 4");

        }
    } while (!apagar);


}
