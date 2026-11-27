package lab6;
import java.util.Scanner;

public class lab6b {
      public static void printOccurencesOfCharacter(String s, Character ch) {

        boolean found = false;
        String indexes = "";

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == ch) {
                indexes = indexes + i + ", ";
                found = true;
            }
        }

        if (found) {
            System.out.println("The character " + ch
                    + " appears in indexes " + indexes
                    + "of string \"" + s + "\".");
        } 
        else {
            System.out.println("The character doesn't exist in string");
        }
    }
      public static void printOccurencesOfCharacter(Character ch, String s) {
              printOccurencesOfCharacter(s, ch);
      }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter string s: ");
        String s = input.nextLine();

        System.out.print("Enter character ch: ");
        Character ch = input.nextLine().charAt(0);
        
        System.out.println("String as first and character as second:");
        printOccurencesOfCharacter(s, ch);
        
        System.out.println("Character as first and string as second:");
        printOccurencesOfCharacter(ch, s);


        input.close();
    }
}


       


