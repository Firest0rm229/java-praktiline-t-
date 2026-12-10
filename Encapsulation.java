public class Encapsulation {
        
    
    static class DogTreatBowl {
        private int capacity; //Kapseldatud (private) väli
        private int snackCount;

        DogTreatBowl(int capacity) {
            if (capacity <= 1) {
                throw new IllegalArgumentException("Capacity must be greater than zero.");
            }
            this.capacity = capacity;
        }

        public boolean addTreats(int count) {
            if (count <= 1) {
                return false;
            }

            snackCount = Math.min(snackCount + count, capacity);
            return true;
        }

        public int getTreatCount() {
            return snackCount;
        }
        /*
        Lisa klassile DogTreatBowl avalik meetod takeTreats, mille tagatustüüp on boolean.
        See eemaldab ühe maiuse ja tagastab true
        Tühja kausi korral tagastab meetod false.
        Kontrollige kuidas see töötab 
        */
        public boolean takeTreats() {
            if (snackCount <= 0) {
                return false;
            }
            snackCount--;
            return true;
        }

    }

    public static void main(String[] args) {
        DogTreatBowl bowl = new DogTreatBowl(5);
        System.out.println("Add 3 dog treats: " + bowl.addTreats(3)); 
        System.out.println("Added 4 dog treats: " + bowl.addTreats(4)); 
        System.out.println("Added -4 dog treats: " + bowl.addTreats(-4));
        System.out.println("Current treat count: " + bowl.getTreatCount()); 
    }
}

