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

    public String[] markovGenerate(String startWord, int length) {
        ArrayList<String> generatedText = new ArrayList<>();
        String currentWord = startWord.toLowerCase();

        if (!connections.containsKey(currentWord)) {
            return null;
        }

        generatedText.add(currentWord);
        for (int i = 0; i < length; i++) {
            do {
                List<String> possibleNextWords = connections.get(currentWord);

                if (possibleNextWords == null || possibleNextWords.isEmpty()) {
                    break;
                }

                String nextWord = possibleNextWords.get((int) ((Math.random() * (possibleNextWords.size() - 0)) + 0));
                generatedText.add(nextWord);
                currentWord = nextWord;
            } while (!currentWord.equals("."));
        }

        String[] buildList = new String[generatedText.size()];
        buildList = generatedText.toArray(buildList);

        return buildList;
    }
}
