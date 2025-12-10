
// How many array list do you want? YES!
// And how big do you want these array list to be? Also YES!

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class textDigester {

    // Usually for turning src/words/any.txt into a array of words
    public static String[] buildListWords(String pathToFile) {
        ArrayList<String> words = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(pathToFile))) {
            for (String line; (line = br.readLine()) != null;) {
                words.add(line);
            }
        } catch (Exception e) {
            System.err.println(e);
        }

        String[] buildList = new String[words.size()];
        buildList = words.toArray(buildList);
        return buildList;
    }

    // Turns whatever text files you dump into src/sentences/
    // Into usable array of text for the markov chain
    // Also handles special characters weirdly
    public static String[] buildListSentence(String pathToFile) {
        ArrayList<String> digestedSentence = new ArrayList<>();
        String word, specialChar;

        try {
            File file = new File(pathToFile);
            Scanner scan = new Scanner(file);
            while (scan.hasNext()) {
                word = scan.next();
                specialChar = word.replaceAll("([a-zA-Z0-9]|“|”|\\(|\\)| )", "");

                if (!specialChar.equals("")) {
                    if (specialChar.equals("-") || specialChar.equals("—")) {
                        continue;
                    }

                    for (int a = 0; a < specialChar.length(); a++) {
                        char c = specialChar.charAt(a);
                        digestedSentence.add(String.valueOf(c));
                    }
                } else {
                    digestedSentence.add(word.replaceAll("(“|”|\\(|\\)| )", ""));
                }

            }

            scan.close();
        } catch (Exception e) {
            System.err.println(e);
        }
        String[] buildList = new String[digestedSentence.size()];
        buildList = digestedSentence.toArray(buildList);
        return buildList;
    }

    // Makes some words into a word type
    // So rottifyText can replace them into brainrot words
    public static String[] buildReplacedSentence(String[] sentenceList) {
        ArrayList<String> digestedSentence = new ArrayList<>();
        String[] adjective = buildListWords("src/words/adjectives.txt");
        String[] determiner = buildListWords("src/words/determiners.txt");
        String[] nouns = buildListWords("src/words/nouns.txt");
        String[] preposition = buildListWords("src/words/prepositions.txt");
        String[] verbs = buildListWords("src/words/verbs.txt");
        String word;

        for (int i = 0; i < sentenceList.length; i++) {
            word = sentenceList[i];
            if (isInArray(adjective, word) && maybe()) {
                digestedSentence.add("adjective");
                continue;
            } else if (isInArray(determiner, word) && maybe()) {
                digestedSentence.add("determiner");
                continue;
            } else if (isInArray(nouns, word) && maybe()) {
                digestedSentence.add("noun");
                continue;
            } else if (isInArray(preposition, word) && maybe()) {
                digestedSentence.add("preposition");
                continue;
            } else if (isInArray(verbs, word) && maybe()) {
                digestedSentence.add("verb");
                continue;
            } else {
                digestedSentence.add(word);
                continue;
            }
        }

        String[] buildList = new String[digestedSentence.size()];
        buildList = digestedSentence.toArray(buildList);
        return buildList;
    }

    // True or false? or true or idk
    // Maybe?
    public static boolean maybe() {
        int random = (int) ((Math.random() * (2 - 0)) + 0);
        if (random >= 1) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isInArray(String[] array, String targetValue) {
        for (String contents : array) {
            if (contents.equals(targetValue))
                return true;
        }
        return false;
    }
}
