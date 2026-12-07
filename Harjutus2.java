public class Harjutus2 {
    public static void main(String[] args) {
        String carModel = "Blue Hatchback";
        int gates = 3;
        final int POINTS_PER_GATE = 2;

        int score = gates * POINTS_PER_GATE;
        System.out.println(carModel + " passed " + gates + " gates.");
        System.out.println("Slalom score: " + score);

        //Lisatud:
        int cleanFinishBonus = 3;
        score += cleanFinishBonus;
        boolean pitStop = true;
        System.out.println("Slalom score with bonus: " + score);
        System.out.println("Pit stop: " + pitStop);
    }
}