import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        List<Integer> result = new ArrayList<>();
        result.addAll(list);
        result.sort(null);
        return result;
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        List<Integer> result = new ArrayList<>();
        result.addAll(list);
        Collections.sort(result, Collections.reverseOrder());
        return result;
    }
}