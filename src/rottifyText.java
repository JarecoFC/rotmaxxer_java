import java.util.ArrayList;

public class rottifyText {

    public static String[] rotiffyText(String[] sentenceList) {
        ArrayList<String> finalString = new ArrayList<>();
        String[] br_adjective = textDigester.buildListWords("src/words/brainrot/br_adjectives.txt");
        String[] br_determiner = textDigester.buildListWords("src/words/brainrot/br_determiners.txt");
        String[] br_nouns = textDigester.buildListWords("src/words/brainrot/br_nouns.txt");
        String[] br_prepositions = textDigester.buildListWords("src/words/brainrot/br_prepositions.txt");
        String[] br_verbs = textDigester.buildListWords("src/words/brainrot/br_verbs.txt");

        for (int i = 0; i < sentenceList.length; i++) {

            if (sentenceList[i].equals("adjective")) {
                if (textDigester.maybe()) {
                    sentenceList[i] = maxxify(randomWord(br_adjective));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = gigaffy(randomWord(br_adjective));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = sloppify(randomWord(br_adjective));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = randomWord(br_adjective);
                }

            } else if (sentenceList[i].equals("determiner")) {
                sentenceList[i] = randomWord(br_determiner);

            } else if (sentenceList[i].equals("noun")) {
                if (textDigester.maybe()) {
                    sentenceList[i] = maxxify(randomWord(br_nouns));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = gigaffy(randomWord(br_nouns));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = sloppify(randomWord(br_nouns));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = randomWord(br_nouns);
                }

            } else if (sentenceList[i].equals("preposition")) {
                sentenceList[i] = randomWord(br_prepositions);

            } else if (sentenceList[i].equals("verb")) {
                if (textDigester.maybe()) {
                    sentenceList[i] = maxxify(randomWord(br_verbs));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = gigaffy(randomWord(br_verbs));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = sloppify(randomWord(br_verbs));
                } else if (textDigester.maybe()) {
                    sentenceList[i] = randomWord(br_verbs);
                }
            }
        }

        for (int i = 0; i < sentenceList.length; i++) {
            String wordBefore, wordAfter;
            if (i > 0) {
                wordBefore = sentenceList[i - 1];
            } else {
                wordBefore = sentenceList[i];
            }

            if (i >= sentenceList.length) {
                wordAfter = sentenceList[i + 1];
            } else {
                wordAfter = sentenceList[i];
            }

            if (wordBefore.equals(",")) {
                finalString.add(changeCaseFL(sentenceList[i], 1));
            } else if (wordBefore.equals(".")||wordBefore.equals("!")||wordBefore.equals("?")) {
                finalString.add("\n\n"+changeCaseFL(sentenceList[i], 1));
            } else if (wordAfter.equals(",") || wordAfter.equals(".")) {
                finalString.add(changeCaseFL(sentenceList[i], 2)+" ");
            } else if (i == 0) {
                finalString.add(changeCaseFL(sentenceList[i], 1));
            } else {
                finalString.add(" "+changeCaseFL(sentenceList[i], 2));
            }
        }

        String[] buildList = new String[finalString.size()];
        buildList = finalString.toArray(buildList);
        return buildList;
    }

    public static String randomWord(String[] inputList) {
        int random = (int) ((Math.random() * (inputList.length - 0)) + 0);

        return inputList[random];
    }

    public static String maxxify(String wordToMaxx) {
        if (textDigester.maybe()) {
            String maxxed = wordToMaxx + "max";
            return maxxed;
        } else {
            String maxxed = wordToMaxx + "maxxing";
            return maxxed;
        }
    }

    public static String sloppify(String wordToSlop) {
        String slopped = wordToSlop + "slop";

        return slopped;
    }

    public static String gigaffy(String wordToGiga) {
        String gigaffied = "Giga" + wordToGiga;

        return gigaffied;
    }

    public static String changeCaseFL(String wordToCap, int type) {
        if (type == 1) {
            String cappedWord = wordToCap.substring(0, 1).toUpperCase() + wordToCap.substring(1).toLowerCase();
            return cappedWord;
        } else {
            String cappedWord = wordToCap.toLowerCase();
            return cappedWord;
        }
    }
}
