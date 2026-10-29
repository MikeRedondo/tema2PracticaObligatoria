//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Definimos las variables.
    String carmen, mike;
    double nota;

    // Pedimos los datos.
    carmen = IO.readln("Completa la palabra: 'Carmen se va a ocupar del f__t__d.' ");
    mike = IO.readln("Completa la palabra: 'Mike se va a ocupar del b__k__d.' ");

    // Calculamos la nota del trabajo.
    if (carmen.equalsIgnoreCase("frontend") && mike.equalsIgnoreCase("backend")) {
        nota = 10;
    } else {
        nota = 9.9; // Semos unos makinas igualmente.
    }

    // Mostramos la nota del trabajo.
    IO.println("Carmen y Mike van a sacar un %.1f en la práctica obligatoria. ¡Olé olé!".formatted(nota));

    // Prueba de branch del mike.
    boolean aprobados = true;
}
