import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        return LocalDateTime.parse(stringDate);
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        DateTimeFormatter format =  DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.FRENCH);
        LocalDate f = LocalDate.parse(stringDate, format);
        return f;
    }    

    public static LocalTime parseTimeFormat(String stringDate) {
        DateTimeFormatter format =  DateTimeFormatter.ofPattern("HH 'heures du soir', mm 'minutes et' ss 'secondes'", Locale.FRENCH);
        LocalTime f = LocalTime.parse(stringDate, format).plusHours(12);
        return f;
    }

}