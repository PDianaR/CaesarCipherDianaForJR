package cipher;

import alphabets.RuAlphabet;

public class CaesarCipher {
    private final RuAlphabet ruAlphabet;

    public CaesarCipher(RuAlphabet ruAlphabet) {
        this.ruAlphabet = ruAlphabet;
    }

    /** Алгоритм шифрования
     */

    public String encrypt(String text, int key) {
        String result = "";
        int alphabetSize = ruAlphabet.getSize();

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            int indexOriginalChar = ruAlphabet.getIndexByChar(ch);

            int newIndexChar = (indexOriginalChar + key) % alphabetSize;
            if (newIndexChar < 0) {
                newIndexChar = newIndexChar + alphabetSize;
            }
            char newChar = ruAlphabet.getCharByIndex(newIndexChar);
            result = result + newChar;
        }
        return result;
    }

    public String decrypt(String text, int key) {
        String result = "";
        int alphabetSize = ruAlphabet.getSize();

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            int indexOriginalChar = ruAlphabet.getIndexByChar(ch);

            int newIndexChar = (indexOriginalChar - key) % alphabetSize;
            if (newIndexChar < 0) {
                newIndexChar = newIndexChar + alphabetSize;
            }
            char newChar = ruAlphabet.getCharByIndex(newIndexChar);
            result = result + newChar;
        }
        return result;
    }
}
