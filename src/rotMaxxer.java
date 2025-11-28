import java.util.Scanner;

public class rotMaxxer {
    public static void main(String[] args) throws Exception {
        markovChain mChain = new markovChain();
        Scanner scan = new Scanner(System.in);

        mChain.markovTrain(textDigester.buildListSentence("src/words/sentences.txt"));
        mChain.markovTrain(textDigester.buildListSentence("src/words/sentences_handouts.txt"));

        System.out.println("\n>> How much brain rot do you want?");
        System.out.print("> ");
        int amount = scan.nextInt();

        System.out.println("\n> Rotmaxxing Rotmaxxer rot my brain " + amount + " times");

        System.out.println(">> Alright!!! Time to rot your brain " + amount + " times");
        System.out.println(">> Rotmaxxer is thinking............\n");
        Thread.sleep(3000);

        String[] generatedText = mChain.markovGenerate("The", amount);
        String[] replacedText = textDigester.buildReplacedSentence(generatedText);
        String[] finalBrainRot = rottifyText.rotiffyText(replacedText);

        for (int i = 0; i < finalBrainRot.length; i++) {
            int random = (int) ((Math.random() * (25 - 0)) + 0);
            System.out.print(finalBrainRot[i]);
            Thread.sleep(random);
        }

        System.out.println("");

        scan.close();
    }
}
