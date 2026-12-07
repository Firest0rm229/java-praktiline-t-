public class Harjutus6 {
    public static void main(String[] args) {
        int bonusPoints = 0;
        int totalLaps = 6; //Lisatud

        for (int lap = 1; lap <= totalLaps; lap++) { //Lisatud ja vahetatud totalLaps
            System.out.println("The race car finishes lap " + lap);
            if (lap % 2 == 0) {
                bonusPoints++;
                System.out.println("One bonus point!");
            }
        }

        System.out.println("Bonus points: " + bonusPoints);

        //Lisatud
        if (bonusPoints >= 2) {
            System.out.println("Gold medal!");
        }
    }
}