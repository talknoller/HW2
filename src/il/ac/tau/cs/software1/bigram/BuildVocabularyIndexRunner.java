package il.ac.tau.cs.software1.bigram;

import java.io.IOException;

public class BuildVocabularyIndexRunner {
    private static final String INPUT_FILE =
            "src/il/ac/tau/cs/software1/bigram/all_you_need.txt";

    public static void main(String[] args) throws IOException {
        BigramModel model = new BigramModel();
        model.initModel(INPUT_FILE);
        String[] sentences = {
            "love all you",
            "love is is",
            "love the beatles",
            "",
            "love",
            "beatles"
        };
        for (String sentence : sentences) {
            System.out.println("\"" + sentence + "\": " + model.isLegalSentence(sentence));
        }
    }
}
