public class VowelFrequency
{
    public static void main(String[] args)
    {
        String sentence = "The most dangerous phrase in"
                + " the language is, 'We've always done"
                + " it this way.' - Grace Hopper";
        countVowels(sentence);
    }
    
    // Prints the number of each vowel in `sentence`
    public static void countVowels(String sentence) {
    String vowels = "aeiou";
    sentence = sentence.toLowerCase();

    for (int i = 0; i < vowels.length(); i++) {
        int count = 0;

        for (int j = 0; j < sentence.length(); j++) {
            if (vowels.charAt(i) == sentence.charAt(j)) {
                count++;
            }
        }

        System.out.println(vowels.charAt(i) + " : " + count);
    }
}
}