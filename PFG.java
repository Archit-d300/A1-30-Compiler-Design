import java.util.*;

public class PFG {

    public Map<Integer, List<Integer>> generatePfg(List<List<String>> blocks) {

        Map<Integer, List<Integer>> cfg = new HashMap<>();
        Map<String, Integer> labelMap = new HashMap<>();

        for (int i = 0; i < blocks.size(); i++) {
            for (String line : blocks.get(i)) {
                if (line.matches(".*L\\d+:")) {
                    String label = line.substring(line.indexOf(":") + 1).trim();
                    label = label.substring(0, label.length() - 1);
                    labelMap.put(label, i + 1);
                }
            }
        }

        for (int i = 0; i < blocks.size(); i++) {
            int id = i + 1;
            List<String> block = blocks.get(i);
            List<Integer> edges = new ArrayList<>();

            String last = block.get(block.size() - 1);

            if (last.contains("if")) {
                String label = last.substring(last.indexOf("goto") + 5).trim();
                edges.add(labelMap.get(label));
                if (id < blocks.size()) edges.add(id + 1);
            } else if (last.contains("goto")) {
                String label = last.substring(last.indexOf("goto") + 5).trim();
                edges.add(labelMap.get(label));
            } else {
                if (id < blocks.size()) edges.add(id + 1);
            }

            cfg.put(id, edges);
        }

        System.out.println("\n========== PROGRAM FLOW GRAPH ==========\n");
        for (int b : cfg.keySet())
            System.out.println("B" + b + " -> " + cfg.get(b));
        System.out.println("\n========================================");

        return cfg;
    }
}