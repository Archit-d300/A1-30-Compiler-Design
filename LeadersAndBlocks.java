import java.util.*;
import java.util.regex.*;

public class LeadersAndBlocks {

    public Set<Integer> findLeaders(List<String> tac) {
        Set<Integer> leaders = new HashSet<>();
        leaders.add(1);

        for (int i = 0; i < tac.size(); i++) {
            String line = tac.get(i);

            Matcher m = Pattern.compile("goto (L\\d+)").matcher(line);
            while (m.find()) {
                int idx = findLabel(tac, m.group(1));
                if (idx != -1) leaders.add(idx + 1);
            }

            if (line.contains("goto") || line.contains("if")) {
                if (i + 1 < tac.size()) leaders.add(i + 2);
            }
        }

        return leaders;
    }

    private int findLabel(List<String> tac, String label) {
        for (int i = 0; i < tac.size(); i++)
            if (tac.get(i).contains(label + ":")) return i;
        return -1;
    }

    public List<List<String>> formBlocks(List<String> tac, Set<Integer> leaders) {
        List<Integer> l = new ArrayList<>(leaders);
        Collections.sort(l);

        List<List<String>> blocks = new ArrayList<>();

        for (int i = 0; i < l.size(); i++) {
            int start = l.get(i) - 1;
            int end = (i + 1 < l.size()) ? l.get(i + 1) - 1 : tac.size();

            List<String> b = new ArrayList<>();
            for (int j = start; j < end; j++) b.add(tac.get(j));
            blocks.add(b);
        }

        return blocks;
    }

    public void printBlocks(List<List<String>> blocks) {
        System.out.println("\n========== BASIC BLOCKS ==========\n");

        for (int i = 0; i < blocks.size(); i++) {
            System.out.println("B" + (i + 1) + ":");
            for (String line : blocks.get(i)) System.out.println(line);
            System.out.println();
        }
    }
}