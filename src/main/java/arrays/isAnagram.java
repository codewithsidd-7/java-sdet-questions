package arrays;

import java.util.Arrays;

public class isAnagram {
    public static void main(String[] args) {
        System.out.println(validAnagram("listen", "silent"));
    }

    public static boolean validAnagram(String s1, String s2){
        if (s1.length() != s2.length()){
            return false;
        }

        char[] a = s1.toLowerCase().toCharArray();
        char[] b = s2.toLowerCase().toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);
    }
}
