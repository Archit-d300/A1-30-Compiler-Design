import java.util.*;

public class TAC {

    static int tempCount = 1, labelCount = 1, lineNo = 1;
    static List<String> result = new ArrayList<>();

    public static List<String> generateTAC(List<String> code) {

        Stack<String> loopStart = new Stack<>();
        Stack<String> loopEnd = new Stack<>();
        Stack<String> ifEnd = new Stack<>();   // 🔹 separate stack for IF

        result.clear();
        lineNo = 1;

        System.out.println("\n========== THREE ADDRESS CODE ==========\n");

        for (String line : code) {

            line = line.trim();

            // 🔹 Assignment
            if (line.startsWith("int ") ||
               (line.contains("=") && !line.contains("while") && !line.contains("if"))) {
                handleAssignment(line);
            }

            // 🔹 WHILE
            else if (line.startsWith("while")) {
                String start = newLabel();
                String end = newLabel();

                loopStart.push(start);
                loopEnd.push(end);

                print(start + ":");
                print("if " + cond(line) + " False then goto " + end);
            }

            // 🔹 IF
            else if (line.startsWith("if")) {
                String end = newLabel();
                print("if " + cond(line) + " False then goto " + end);
                ifEnd.push(end);
            }

            // 🔹 Block close
            else if (line.startsWith("}")) {

                // close IF first
                if (!ifEnd.isEmpty()) {
                    print(ifEnd.pop() + ":");
                }

                // then close WHILE
                else if (!loopStart.isEmpty()) {
                    String s = loopStart.pop();
                    String e = loopEnd.pop();

                    print("goto " + s);
                    print(e + ":");
                }
            }

            // 🔹 Print
            else if (line.contains("System.out.println")) {
                print("print " + cond(line));
            }
        }

        System.out.println("\n========================================");
        return result;
    }

    // 🔥 FIXED ASSIGNMENT PARSER
    static void handleAssignment(String line) {

        line = line.replace("int ", "").replace(";", "").trim();

        String[] parts = line.split("=");
        if (parts.length < 2) return;

        String lhs = parts[0].trim();
        String rhs = parts[1].trim();

        // 🔹 Normalize operators (handles i=i+2 etc.)
        rhs = rhs.replaceAll("([+\\-*/])", " $1 ")
                 .replaceAll("\\s+", " ")
                 .trim();

        if (rhs.matches(".*[+\\-*/].*")) {

            String[] t = rhs.split(" ");

            if (t.length >= 3) {
                String temp = newTemp();
                print(temp + " = " + t[0] + " " + t[1] + " " + t[2]);
                print(lhs + " = " + temp);
            } else {
                print(lhs + " = " + rhs);
            }

        } else {
            print(lhs + " = " + rhs);
        }
    }

    static void print(String s) {
        String f = String.format("%-4d : %s", lineNo++, s);
        System.out.println(f);
        result.add(f);
    }

    static String cond(String l) {
        return l.substring(l.indexOf("(") + 1, l.indexOf(")"));
    }

    static String newTemp() { return "t" + (tempCount++); }
    static String newLabel() { return "L" + (labelCount++); }
}