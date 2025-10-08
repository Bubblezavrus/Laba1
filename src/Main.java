import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

class Main {
    public static void main (String[] args) {
     Scanner scan = new Scanner(System.in);
     System.out.println("\nWRITE YOUR TEXT");
     String userText = scan.nextLine();

     String [] words = userText.split("\\s+");
     List<String> result = new ArrayList<>();

     for (String word : words) {
         if (word.matches("[a-zA-z]+")) {
             int golos = 0;
             int prigolos = 0;

             for (char c : word.toCharArray()) {
                 if ("aeiouAEIOU".indexOf(c) != -1) {
                     golos++;


                 }
                 else {
                     prigolos++;
                 }
             }
             if (golos == prigolos) {
                 result.add(word);
             }
         }
     }
     String [] finalArray = result.toArray(new String[0]);
     System.out.println("Result words: " + Arrays.toString(finalArray));
    }
}

// text = My namе is Matvii