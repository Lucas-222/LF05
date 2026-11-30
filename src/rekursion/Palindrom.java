package rekursion;

import helper.Service;

public class Palindrom {

    static void main() {
        String word = Service.readString("Wort: ").trim();

        // reverses the second half of the input and checks if it is equal to the first half
        String reversed = reverse(((word.length() - 1) / 2), "", word.toLowerCase().substring(word.length() / 2));

        System.out.println((!word.toLowerCase().substring(0, (word.length() + 1) / 2).equals(reversed) ? "Kein " : "") + "Palindrom");
    }

    static String reverse(int i, String reversed, String word) {
        return i > 0 ? reverse(i-1, reversed + word.charAt(i), word) : reversed + word.charAt(i);
    }

}
