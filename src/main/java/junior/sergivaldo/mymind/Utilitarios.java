package junior.sergivaldo.mymind;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utilitarios {

    public static String formatarData(LocalDateTime data) {

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd 'de' MMM yyyy 'às' HH:mm");

        return data.format(dtf);
    }

    public static String formatarContagemNotas(int size) {

        if (size == 0) {
            return "Nenhuma nota";
        } else if (size == 1) {
            return "1 nota";
        } else {
            return size + " notas";
        }

    }

}
