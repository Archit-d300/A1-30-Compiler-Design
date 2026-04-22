import java.util.*;

public class NaturalLoop {

    public void findNaturalLoops(Map<Integer, List<Integer>> cfg, List<String> backEdges) {

        System.out.println("\n========== NATURAL LOOPS ==========\n");

        for (String e : backEdges) {
            String[] p = e.replace("B", "").split(" -> ");
            int u = Integer.parseInt(p[0]);
            int v = Integer.parseInt(p[1]);

            Set<Integer> loop = new HashSet<>();
            Stack<Integer> st = new Stack<>();

            loop.add(u);
            loop.add(v);
            st.push(u);

            while (!st.isEmpty()) {
                int curr = st.pop();
                for (int n : cfg.keySet()) {
                    if (cfg.get(n).contains(curr) && !loop.contains(n)) {
                        loop.add(n);
                        st.push(n);
                    }
                }
            }

            System.out.println("Back Edge: B" + u + " -> B" + v);
            System.out.println("Loop: " + loop);
        }
    }
}