void main() {

    // MENÚ DE ADMINISTRADOR

    // DECLARACION DE VARIABLES

    final String USUARIO = "ControladorMartos";
    final String CLAVE = "1234"; //V9#mQ2!xR7;
    String confirmacionApagado = "";
    Boolean apagar = false;

    String usuarioTeclado = "", claveTeclado = "";

    int opcion = 0;

    // 1. Pedimos usuario y contraseña para poder acceder al menu administrador

    do { // el bucle se repite mientras el usuario o clave no sean correctas
        usuarioTeclado = IO.readln("Introduzca Usuario: ");
        claveTeclado = IO.readln("Introduzca Clave: ");

        if (!usuarioTeclado.equals(USUARIO) || !claveTeclado.equals(CLAVE)) {
            IO.println("Usuario o clave incorrectos. Vuelva a intentarlo");

        } else IO.println("Identificación correcta. Puede acceder al menú administrador.");

    } while (!usuarioTeclado.equals(USUARIO) || !claveTeclado.equals(CLAVE));

    // El programa espera a que usuario pulse enter para continuar con la ejecucion

    IO.readln("Pulse ENTER para continuar");

    // limpiamos pantalla

    for (int i = 0; i < 100; i++) {
        IO.println("");
    }

    // Mostramos el menú administrador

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
                    +============================================================+
                    
            """); // pinta el menu con las opciones

        // Lee la opcion elegida por el usuario

        opcion = Integer.parseInt(IO.readln("Elija una opcion para continuar (1 - 3): "));

        if (opcion < 1 || opcion > 3) IO.println("Opcion no valida. Tiene que estar entre 1 y 3");


    } while (opcion < 1 || opcion > 3);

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
    }

}