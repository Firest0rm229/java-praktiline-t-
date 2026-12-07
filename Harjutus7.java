import java.util.Scanner; //Lisa

public class Harjutus7 {
    public static void main(String[] args) {
        //Lisatud 4. kast ("an oil filter"):
        String[] parts = {"a spark plug", "a spare mirror", "a headlight bulb", "an oil filter"};
        Scanner input = new Scanner(System.in);

        System.out.println("Choose a parts box from 1 to " + parts.length + ":");
        if (!input.hasNextInt()) {
            System.out.println("Please enter a whole number.");
            input.close();
            return;
        }

        int boxNumber = input.nextInt();
        input.close();

        if (boxNumber < 1 || boxNumber > parts.length) {
            System.out.println("That box does not exist.");
            return;
        }

        System.out.println("You found " + parts[boxNumber - 1] + "!");

        //Lisatud
        int closedBoxes = parts.length - 1;
        System.out.println("Closed boxes remaining: " + closedBoxes);
    }
}