package automata;
import java.util.*;

public class NFA {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Input: ");
        String input = scan.nextLine().trim();

        Map<String, Map<Character, Set<String>>> nfa = new HashMap<>();

        addTransition(nfa, "q0", 'a', "q0", "q1");
        addTransition(nfa, "q0", 'b', "q0");
        addTransition(nfa, "q1", 'a', "q1");
        addTransition(nfa, "q1", 'b', "q2");
        addTransition(nfa, "q2", 'a', "q2");
        addTransition(nfa, "q2", 'b', "q2");

        Set<String> startState = new HashSet<>(Collections.singletonList("q0"));
        Set<String> currentStates = new HashSet<>(startState);

        for (char symbol : input.toCharArray()) {
            if (symbol != 'a' && symbol != 'b') {
                System.out.println("Invalid input! Please enter a string of 'a' and 'b' only.");
                return;
            }

            Set<String> nextStates = new HashSet<>();
            for (String state : currentStates) {
                if (nfa.containsKey(state) && nfa.get(state).containsKey(symbol)) {
                    nextStates.addAll(nfa.get(state).get(symbol));
                }
            }
            currentStates = nextStates;
        }

        if (currentStates.contains("q2")) {
            System.out.println("Output: Accepted");
        } else {
            System.out.println("Output: Rejected");
        }

        scan.close();
    }

    private static void addTransition(Map<String, Map<Character, Set<String>>> nfa, String fromState, char symbol, String... toStates) {
        nfa.putIfAbsent(fromState, new HashMap<>());
        nfa.get(fromState).putIfAbsent(symbol, new HashSet<>());
        nfa.get(fromState).get(symbol).addAll(Arrays.asList(toStates));
    }
}
