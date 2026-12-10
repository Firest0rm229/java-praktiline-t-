/*
Pärimine (Interitance) võimaldab luua olemasoleva klassi põhjal alamklassi,
mis pärib selle omadused ja meetodid. 
See sobib, kui alamklassi isend on ühtlasi üleklassi (parent või supeklassi) isend.   
*/

public class Inheritance {
    //See on üleklass (superclass või parent class)
    static class Dog {
        private final String name;

        Dog(String name) {
            this.name = name;
        }

        public void rest() {
            System.out.println(name + " is resting.");
        }
    }

    //See on alamklass (subclass või child class), mis pärib üleklassist Dog
    static class Corgi extends Dog {
        Corgi(String name) {
            super(name); //kutsume üleklassi konstruktorit
        }

        public void herdSlippers() {
            System.out.println("Corgi is herding slippers.");
        }
    }

    /*
    Lisa klassi Dog alamklass Poodle, Anna nimi ja kutsu üleklassist pärandatud meetod 
    rest ja lisa uus meetod bark, mis prindib välja "Bark! Bark!". 
    */
   static class Poodle extends Dog {
        Poodle(String name) {
            super(name);
        }

        public void bark() {
            System.out.println("Bark! Bark!");
        }
    }public static void main(String[] args) {
        Poodle myPoodle = new Poodle("Anna");
        myPoodle.rest(); //Kutsume üleklassist pärandatud meetodit
        myPoodle.bark(); //Kutsume alamklassist pärandatud meetodit
        Corgi pippin = new Corgi("Pippin");
        pippin.rest(); //Kutsume üleklassist pärandatud meetodit
        pippin.herdSlippers(); //Kutsume alamklassist pärandatud meetodit 
    }

}
