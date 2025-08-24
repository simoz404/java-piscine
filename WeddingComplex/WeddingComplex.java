import java.util.*;

public class WeddingComplex {
    public static Map<String, String> createBestCouple(Map<String, List<String>> first, Map<String, List<String>> second) {
        LinkedList<String> freeMen = new LinkedList<>();
        Map<String, Integer> nextProposal = new HashMap<>();
        Map<String, String> currentPartner = new HashMap<>();
        
        Map<String, Map<String, Integer>> secondRanking = new HashMap<>();
        
        for (String man : first.keySet()) {
            freeMen.add(man);
            nextProposal.put(man, 0);
        }
        
        for (String woman : second.keySet()) {
            currentPartner.put(woman, null);
        }
        
        for (String woman : second.keySet()) {
            Map<String, Integer> ranking = new HashMap<>();
            List<String> prefs = second.get(woman);
            for (int i = 0; i < prefs.size(); i++) {
                ranking.put(prefs.get(i), i);
            }
            secondRanking.put(woman, ranking);
        }
        
        while (!freeMen.isEmpty()) {
            String man = freeMen.removeFirst();
            
            List<String> manPrefs = first.get(man);
            int proposalIndex = nextProposal.get(man);
            String woman = manPrefs.get(proposalIndex);
            
            if (currentPartner.get(woman) == null) {
                currentPartner.put(woman, man);
            } else {
                String currentMan = currentPartner.get(woman);
                Map<String, Integer> womanRanking = secondRanking.get(woman);
                
                if (womanRanking.get(man) < womanRanking.get(currentMan)) {
                    currentPartner.put(woman, man);
                    freeMen.add(currentMan); 
                } else {
                    freeMen.add(man);
                }
            }
            
            nextProposal.put(man, proposalIndex + 1);
        }
        
        Map<String, String> result = new HashMap<>();
        for (String woman : currentPartner.keySet()) {
            String man = currentPartner.get(woman);
            result.put(man, woman);
        }
        
        return result;
    }
}