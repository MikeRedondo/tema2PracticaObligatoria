void main() {
    LocalDateTime ahora = LocalDateTime.now();

    // La fecha y hora actual
    IO.println("Ahora: " + ahora);

    // Mi propio formatter para mostrar la fecha y hora como yo quiero.
    // yyyy = año (2026)
    // MM = mes (11)
    // dd = día del mes (03)
    // e = día de la semana (2)
    // HH = hora (17)
    // mm = minutos (28)
    // ss = segundo (01)
    DateTimeFormatter formateado = DateTimeFormatter.ofPattern("yyyy-MM-dd (e) HH:mm:ss");

    // La fecha y hora actual formateada con mi formatter
    IO.println("Ahora formateada: " + ahora.format(formateado));

    // Una fecha y hora escrita a mano siguiendo el formato estándar.
    LocalDateTime fechaGuardada = LocalDateTime.parse("2025-10-21T07:34:15");
    IO.println("Fecha guardada: " + fechaGuardada);

    // Un String con una fecha y hora customizada formada mediante inputs del usuario.
    String fechaCustomizada, anio, mes, diaMes, hora, minutos, segundos;
    anio = IO.readln("Introduce el año: ");
    mes = IO.readln("Introduce el mes: ");
    if (mes.length() == 1) mes = "0" + mes;
    diaMes = IO.readln("Introduce el día del mes: ");
    if (diaMes.length() == 1) diaMes = "0" + diaMes;
    hora = IO.readln("Introduce la hora: ");
    if (hora.length() == 1) hora = "0" + hora;
    minutos = IO.readln("Introduce los minutos: ");
    if (minutos.length() == 1) minutos = "0" + minutos;
    segundos = IO.readln("Introduce los segundos: ");
    if (segundos.length() == 1) segundos = "0" + segundos;
    fechaCustomizada = "%s-%s-%sT%s:%s:%s".formatted(anio, mes, diaMes, hora, minutos, segundos);
    IO.println("Fecha customizada: " + fechaCustomizada);

    // El String anterior ya convertido a LocalDateTime.
    LocalDateTime fechaConvertida = LocalDateTime.parse(fechaCustomizada);
    IO.println("Fecha convertida: " + fechaConvertida);

    // El día de la semana de la fecha introducida por el usuario, una vez convertida a LocalDateTime.
    IO.println(fechaConvertida.getDayOfWeek().getValue());

}