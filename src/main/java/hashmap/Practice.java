package hashmap;

import java.util.HashMap;
import java.util.HashSet;


public class Practice {
    public static void main(String[] args) {
        String str = "Apple 123!";
        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));

            if (!Character.isLetter(ch)) {
                continue;
            }
            if (ch == 'a' || ch == 'e' || ch == 'i'     || ch == 'o' || ch == 'u')
            {
                vowels++;
            }
            else{
                consonants++;
            }
        }
        System.out.println(vowels);
        System.out.println(consonants);
    }


}



