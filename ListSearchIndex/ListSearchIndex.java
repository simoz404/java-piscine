import java.util.ArrayList;
import java.util.List;


public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        if (list == null || value == null) {
            return null;
        }

        int index = list.lastIndexOf(value);
        return index == -1 ? null : index;
    }
    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        if (list == null || value == null) {
            return null;
        }
        int index = list.indexOf(value);
        return index == -1 ? null : index;
    }
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        List<Integer> result = new ArrayList<>();
        if (list == null || value == null) {
            return result;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(value)) {
                result.add(i);
            }
        }
        return result;
    }
}