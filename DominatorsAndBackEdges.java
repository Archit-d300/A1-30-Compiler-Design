import java.util.*;

public class DominatorsAndBackEdges {

    public Map<Integer, Set<Integer>> computeDominators(Map<Integer, List<Integer>> cfg) {

        Map<Integer, Set<Integer>> dom = new HashMap<>();

        for (int n : cfg.keySet()) {
            Set<Integer> s = new HashSet<>();
            if (n == 1) s.add(1);
            else s.addAll(cfg.keySet());
            dom.put(n, s);
        }

        boolean changed = true;

        while (changed) {
            changed = false;

            for (int n : cfg.keySet()) {
                if (n == 1) continue;

                Set<Integer> newDom = new HashSet<>();
                newDom.add(n);

                Set<Integer> temp = null;

                for (int p : cfg.keySet()) {
                    if (cfg.get(p).contains(n)) {
                        if (temp == null) temp = new HashSet<>(dom.get(p));
                        else temp.retainAll(dom.get(p));
                    }
                }

                if (temp != null) newDom.addAll(temp);

                if (!newDom.equals(dom.get(n))) {
                    dom.put(n, newDom);
                    changed = true;
                }
            }
        }

        System.out.println("\n========== DOMINATORS ==========\n");
        for (int k : dom.keySet())
            System.out.println("Dom(B" + k + ") = " + dom.get(k));

        return dom;
    }

    public List<String> findBackEdges(Map<Integer, List<Integer>> cfg, Map<Integer, Set<Integer>> dom) {

        List<String> edges = new ArrayList<>();

        for (int u : cfg.keySet()) {
            for (int v : cfg.get(u)) {
                if (dom.get(u).contains(v)) {
                    edges.add("B" + u + " -> B" + v);
                }
            }
        }

        System.out.println("\n========== BACK EDGES ==========\n");
        for (String e : edges) System.out.println(e);

        return edges;
    }
}