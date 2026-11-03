void main() {
//    LocalDateTime ahora = LocalDateTime.now();
//    LocalDateTime fin = ahora.plusMinutes(89).plusSeconds(12);   // tramo de 01:29:12
//
//    int hora = ahora.getHour();
//    int diaSemana = ahora.getDayOfWeek().getValue();   // 1 = lunes … 7 = domingo
//
//    long minutosQueQuedan = ChronoUnit.MINUTES.between(ahora, fin);

//    Lunes a viernes    09:00 – 14:00  y  17:00 – 21:00
//    Sábado             09:00 – 14:00

    // Aquí empieza mi código.

    LocalDateTime inicioTicket, finTicket;
    final int INICIO_MANIANAS = 9, FIN_MANIANAS = 14, INICIO_TARDES = 17, FIN_TARDES = 21;
    int horaInicioTicket, horaFinTicket = -1, diaInicioTicket, diaFinTicket = -1, duracionHoras;
    String turno;

    inicioTicket = LocalDateTime.now();

    // Prueba para medir la duración del ticket.

    diaInicioTicket = Integer.parseInt(IO.readln("Introduce el día de la semana (1-7): "));
    horaInicioTicket = Integer.parseInt(IO.readln("Introduce la hora del día (0-23): "));
    duracionHoras = Integer.parseInt(IO.readln("Introduce la duración del ticket (máx 2): "));

    if (diaInicioTicket >= 1 && diaInicioTicket <= 5) { // De lunes a viernes.
        diaFinTicket = diaInicioTicket; // El ticket acaba el mismo día que se saca, excepto en el último if.

        if (horaInicioTicket < 9) { // Antes del horario de mañanas.
            horaInicioTicket = 9; // Forzamos a que el ticket empiece a las 9 de la mañana.
            horaFinTicket = horaInicioTicket + duracionHoras;

        } else if (horaInicioTicket >= 9 && horaInicioTicket <= 14) { // Horario de mañanas.
            horaFinTicket = horaInicioTicket + duracionHoras;
            if (horaFinTicket > 14) horaFinTicket += 3; // Si el ticket terminase después del horario de mañanas, nos saltamos las 3 horas hasta el horario de tardes.

        } else if (horaInicioTicket > 14 && horaInicioTicket < 17) { // Antes del horario de tardes.
            horaInicioTicket = 17; // Forzamos a que el ticket empiece a las 17 de la tarde.
            horaFinTicket = horaInicioTicket + duracionHoras;

        } else if (horaInicioTicket >= 17 && horaInicioTicket <= 21){ // Horario de tardes.
            horaFinTicket = horaInicioTicket + duracionHoras;
            if (horaFinTicket > 21) { // Si el ticket terminase después del horario de tardes...
                horaFinTicket -= 12; // ...nos saltamos las 12 horas hasta el horario de mañanas del día siguiente...
                diaFinTicket++; // ...y el ticket termina al día siguiente.
            }

        } else { // Después del horario de tardes.
            horaInicioTicket = 9; // Forzamos a que el ticket empiece a las 9 de la mañana...
            diaInicioTicket++; // ...del día siguiente...
            diaFinTicket = diaInicioTicket; // ...y el ticket termina el mismo día.
            horaFinTicket = horaInicioTicket + duracionHoras;
        }
    } else if (diaInicioTicket == 6) { // Los sábados.
        diaFinTicket = diaInicioTicket; // El ticket acaba el mismo día que se saca, excepto en el último if.

        if (horaInicioTicket < 9) { // Antes del horario de mañanas.
            horaInicioTicket = 9; // Forzamos a que el ticket empiece a las 9 de la mañana.
            horaFinTicket = horaInicioTicket + duracionHoras;

        } else if (horaInicioTicket >= 9 && horaInicioTicket <= 14) { // Horario de mañanas.
            horaFinTicket = horaInicioTicket + duracionHoras;
            if (horaFinTicket > 14) {
                horaFinTicket -= 5; // Si el ticket terminase después del horario de mañanas, nos saltamos las horas hasta las 9 de la mañana...
                diaFinTicket += 2; // ...del lunes siguiente.
            }

        } else { // Después del horario de mañanas.
            horaInicioTicket = 9; // Forzamos a que el ticket empiece a las 9 de la mañana...
            diaInicioTicket += 2; // ...del lunes siguiente...
            diaFinTicket = diaInicioTicket;; // ...y el ticket termina el mismo día.
            horaFinTicket = horaInicioTicket + duracionHoras;
        }
    } else { // Los domingos.
        horaInicioTicket = 9; // Forzamos a que el ticket empiece a las 9 de la mañana...
        diaInicioTicket++; // ...del día siguiente...
        diaFinTicket = diaInicioTicket;; // ...y el ticket termina el mismo día.
        horaFinTicket = horaInicioTicket + duracionHoras;
    }

    IO.println("Día inicio:  " + diaInicioTicket);
    IO.println("Día fin:     " + diaFinTicket);
    IO.println("Hora inicio: " + horaInicioTicket);
    IO.println("Hora fin:    " + horaFinTicket);






}