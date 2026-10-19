package stack;

import java.util.HashMap;

public class Test {
    public static void main(String[] args) {
        String name = "siddhant nigam";
        String reverse = "";

        for (int i=name.length()-1; i>=0;i--){
            char ch = name.charAt(i);
            reverse = reverse + ch;
        }

        System.out.println(reverse);



    }
}

