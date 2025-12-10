import java.io.File;
import java.util.Scanner;
import java.io.FilenameFilter;

public class rotMaxxer {
    public static void main(String[] args) throws Exception {
        markovChain mChain = new markovChain();
        Scanner scan = new Scanner(System.in);
        boolean keepLoop = true;
        int amount;
        FilenameFilter filter = new FilenameFilter() {
            public boolean accept(File dir, String name) {
                return name.endsWith(".txt");
            }
        };

        File dir = new File("src/sentences/");
        File[] dirList = dir.listFiles(filter);
        String[] dirContent = new String[dirList.length];
        for (int i = 0; i < dirList.length; i++) {
            dirContent[i] = dirList[i].getName();
        }

        while (keepLoop == true) {

            System.out.println("==[ What should you train the chain on? ]==========");
            System.out.println("0. ALL OF IT. MAKE IT CHAOTIC!");
            for (int i = 1; i < dirContent.length; i++) {
                System.out.println(i + ". " + dirContent[i]);
            }
            System.out.print("> ");
            amount = scan.nextInt();

            if (amount == 0) {
                System.out.println("==[ Training the markov chain... ]==========");
                for (int i = 1; i < dirContent.length; i++) {
                    mChain.markovTrain(textDigester.buildListSentence("src/sentences/"+dirContent[i]));
                }
                System.out.println("> DONE!");
                keepLoop=false;
            } else if (amount < (dirContent.length + 1)) {
                System.out.println("==[ Training the markov chain... ]==========");
                mChain.markovTrain(textDigester.buildListSentence("src/sentences/"+dirContent[amount]));
                System.out.println("> DONE!");
                keepLoop=false;
            } else {
                System.out.println("Error " + amount + " does not exists");
            }
        }

        System.out.println("==[ How much brain rot do you want? ]==========");
        System.out.print("> ");
        amount = scan.nextInt();

        System.out.println("\n> Rotmaxxing Rotmaxxer rot my brain " + amount + " times");
        System.out.println("> Alright!!! Time to rot your brain " + amount + " times");

        System.out.println("==[ Rotmaxxer is NOT thinking... ]==========\n");
        Thread.sleep((int) ((Math.random() * (5000 - 1000)) + 0));

        String[] generatedText = mChain.markovGenerate("The", amount);
        String[] replacedText = textDigester.buildReplacedSentence(generatedText);
        String[] finalBrainRot = rottifyText.rotiffyText(replacedText);

        for (int i = 0; i < finalBrainRot.length; i++) {
            int random = (int) ((Math.random() * (10 - 0)) + 0);
            System.out.print(finalBrainRot[i]);
            Thread.sleep(random);
        }

        System.out.println("");

        scan.close();
    }
}
