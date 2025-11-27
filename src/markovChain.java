import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// THANK GOD TO THIS:
// https://www.w3schools.com/java/ref_hashmap_computeifabsent.asp

public class markovChain {
    private Map<String, List<String>> connections;

    public markovChain() {
        this.connections = new HashMap<>();
    }

    public void markovTrain(String[] data) {
        String[] word = data;

        for (int i = 0; i < (word.length - 1); i++) {
            String cWord = word[i];
            String nWord = word[i + 1];

            connections.computeIfAbsent(cWord, k -> new ArrayList<>()).add(nWord);
        }

        System.out.println(connections);
    }
}
