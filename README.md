# Rotmaxxer
A non markov chain implementation of a brain rot sentence generator that runs in CLI. Uses a combination of markov chain, word type identification and replacement to generate text. Why make this? Cuz funni also kind of a good challenge.

How it works:
1. A markov chain is trained with normal `sentences.txt`
2. The markov chain generates a paragraph
3. The paragraph is then is digested by `textDigester.java`, Which randomly identifies words such as nouns or adverbs and then replace them with their type `ie: creating => verb`
4. The text output from `textDigester.java` is then rotiffied by `rottifyText.java`, `ie: verb => mewwing`
5. Voila brain rot!