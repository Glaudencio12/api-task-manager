package task.manager.glau12.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateFormated {
    public static String data(LocalDateTime dateTime){
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd-MM-yyyy | HH:mm:ss");
        return dateTime.format(formatoData);
    }

    public static String data(){
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd-MM-yyyy | HH:mm:ss");
        return dateTime.format(formatoData);
    }
}
