> [!NOTE]
> This project is considered already done. Too lazy to change anything more. Although i may add stuff on the brainrot word list sometimes.


# Rotmaxxer

![Sample 1](front.png)

A markov chain implementation of a brain rot sentence generator that runs in CLI. Uses a combination of markov chain, word type identification and replacement to generate text. Why make this? Cuz funni also kind of a good challenge.

## Before you start:
The thing should be able to handle most common characters. And even emoji's. Most of the time at least.
1. Drop any text you want in `src/sentences/`


## How it works:
1. A markov chain is trained with the txt files in `src/sentences/`
2. The markov chain in `src/markovChain.java` generates a paragraph
3. The paragraph is then is digested by `src/textDigester.java`, Which randomly identifies words such as nouns or adverbs and then replace them with their type like `creating => verb`. The list of words it can identify is based on the non brainrot text files in `src/words/any.txt`
4. The text output from `src/textDigester.java` is then rotiffied by `src/rottifyText.java` like `verb => mewwing`. By replacing words based on the list of brainrot words created from `src/words/brainrot/br_any.txt`
5. Voila brain rot!