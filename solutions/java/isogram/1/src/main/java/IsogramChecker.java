import java.util.Set;
import java.util.HashSet;

class IsogramChecker {

    boolean isIsogram(String phrase) {
        Set<Character> lettersAlreadySeen = new HashSet<>();

        for (char letter : phrase.toLowerCase().toCharArray()) {
            if (Character.isLetter(letter)) {
                if (!lettersAlreadySeen.add(letter)) {
                    return false;
                }
            }
        }

        return true;
    }
}