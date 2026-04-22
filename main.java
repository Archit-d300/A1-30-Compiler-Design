import java.util.*;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of lines of code:");
        int n = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Enter the code:");
        List<String> code = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            code.add(sc.nextLine());
        }

        List<String> tac = TAC.generateTAC(code);

        LeadersAndBlocks lb = new LeadersAndBlocks();
        Set<Integer> leaders = lb.findLeaders(tac);
        System.out.println("Leaders: " + leaders);
        List<List<String>> blocks = lb.formBlocks(tac, leaders);
        lb.printBlocks(blocks);

        PFG p = new PFG();
        Map<Integer, List<Integer>> cfg = p.generatePfg(blocks);

        DominatorsAndBackEdges db = new DominatorsAndBackEdges();
        Map<Integer, Set<Integer>> dom = db.computeDominators(cfg);
        List<String> backEdges = db.findBackEdges(cfg, dom);

        NaturalLoop nl = new NaturalLoop();
        nl.findNaturalLoops(cfg, backEdges);

        sc.close();
    }
}