package counter;

/**
 * Step 1: Complete the Counter interface contract.
 *
 * An interface defines a set of operations that classes must provide.
 * Methods declared in an interface have no body and are implicitly public and abstract.
 *
 * Your tasks in Step 1:
 * 1. Declare the method to count words in a sentence:
 *    int countWords(String sentence);
 * 2. Declare the method to count letters in a sentence:
 *    int countLetters(String sentence);
 * 3. Declare the method to get total sentence length:
 *    int getLength(String sentence);
 * 4. Add informative Javadoc comments to each method describing its purpose.
 */
public interface Counter {
    /**

     * @param sentence - the input string to analyse
     * @return the total number of words in sentence
     */
    int countWords(String sentence);

    /**
     * * Counts the total number of letters in given sentence
     * @param sentence the input string to analyse
     * @return the total number of alphabetical letter count including spaces
     */

    int countLetters(String sentence);

    /**
     * Returns the length of given sentence
     * @param sentence the input string to analyse
     * @return the integer representing the sentence length
     */
    int getLength(String sentence);

}
