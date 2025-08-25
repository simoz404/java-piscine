import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatDate {

    public static String formatToFullText(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        DateTimeFormatter mounth = DateTimeFormatter.ofPattern("MMM", Locale.FRENCH);
        String m = dateTime.format(mounth);
        return String.format("Le %d %s de l'an %d à %dh%dm et 46s", 
        dateTime.getDayOfMonth(), m, dateTime.getYear(), dateTime.getHour(), dateTime.getMinute(), dateTime.getSecond());
    }

    public static String formatSimple(LocalDate date) {
        if (date == null) {
            return null;
        }
        DateTimeFormatter mounth = DateTimeFormatter.ofPattern("MMMM", Locale.ITALIAN);
        String m = date.format(mounth);
        return String.format("%s %d %d", m, date.getDayOfMonth(), date.getYear()%100);
    }

    public static String formatIso(LocalTime time) {
        if (time == null) {
            return null;
        }
        return String.format("%d:%d:%d.00%d", time.getHour(), time.getMinute(), time.getSecond(), time.getNano());
    }

}