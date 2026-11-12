import java.time.LocalDateTime;

void main() {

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


}
