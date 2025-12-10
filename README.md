> [!NOTE]
> This project is considered already done. Too lazy to change anything more. Although i may add stuff on the brainrot word list sometimes.


# Rotmaxxer
A markov chain implementation of a brain rot sentence generator that runs in CLI. Uses a combination of markov chain, word type identification and replacement to generate text. Why make this? Cuz funni also kind of a good challenge.

Before you start:
1. Drop any text you want in `src/sentences/`

How it works:
1. A markov chain is trained with the txt files in `src/sentences/`
2. The markov chain in `src/markovChain.java` generates a paragraph
3. The paragraph is then is digested by `src/textDigester.java`, Which randomly identifies words such as nouns or adverbs and then replace them with their type `ie: creating => verb`
4. The text output from `src/textDigester.java` is then rotiffied by `src/rottifyText.java`, `ie: verb => mewwing`
5. Voila brain rot!