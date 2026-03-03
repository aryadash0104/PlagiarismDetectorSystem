public class PlagiarismMain {

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        String essay1 = "Artificial intelligence is transforming the world. "
                + "Machine learning allows computers to learn from data "
                + "and make predictions based on patterns.";

        String essay2 = "Machine learning allows computers to learn from data "
                + "and make predictions based on patterns. "
                + "Artificial intelligence is transforming industries.";

        String essay3 = "The history of art dates back thousands of years. "
                + "Ancient civilizations created sculptures and paintings.";

        // Add existing essays
        detector.addDocument("essay_1", essay1);
        detector.addDocument("essay_3", essay3);

        // Analyze new essay
        detector.analyzeDocument("essay_2", essay2);
    }
}