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
        DateTimeFormatter sec = DateTimeFormatter.ofPattern("ss", Locale.FRENCH);

        String m = dateTime.format(mounth);
        String s = dateTime.format(sec);

        return String.format("Le %d %s de l'an %d à %dh%dm et 46s", 
        dateTime.getDayOfMonth(), m, dateTime.getYear(), dateTime.getHour(), dateTime.getMinute(), s);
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
        int nano = time.getNano();
        String s = String.format("%d:%d:%d", time.getHour(), time.getMinute(), time.getSecond());
        if (nano != 0) {
            s = s + ".00" + nano;
        }
        return s;
    }

}