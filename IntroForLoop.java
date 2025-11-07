package Unit4.U4Assignments;

import java.util.Scanner;

public class IntroForLoop {
    public static void main(String[] args) {

        //Write a loop that prints 4 5 6 7
        for(int i = 4; i < 8; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        //Count down
        for(int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        Scanner sc = new Scanner(System.in);

        String word = sc.nextLine();
        int count = 0;
        for(int i = 0; i < word.length(); i++) {
            if(word.substring(i, i + 1).equals("e")) {
                count++;
            }
        }
        System.out.println("There are " + count + " \"e\"");

        int height = 5;
        for(int row = 1; row <= height; row ++) {
            String line = "";
            for(int star = height; star >= row; star --) {
                line = line + "*";
            }
            System.out.println(line);
        }

        int h = 4;
        for(int r = 1; r <= h; r ++) {
            String l = "";
            for(int s = 1; s <= r; s ++){
                l = l + "*";
            }
            System.out.println(l);
        }
        int hh = 3;
        for(int rr = 1; rr <= hh; rr ++){
            String ll = "";
            for(int ss = hh; ss >= rr; ss --){
                ll = ll + "*";
            }
            System.out.println(ll);
        }

        /* Reflection
        1. Because it will result in a wrong output, since the characters are counted from zero, using <= will result in one more number than needed
        2. To process to the next row
        3. For loop is preferred when the loop executes a known number of times
         */
    }
}
