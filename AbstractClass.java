/*
abstract class on klass, mida ei saa otse instansida (luua selle põhjal objekti). 
*/

public class AbstractClass {
    abstract static class Pet {
        private final String name;

        Pet(String name) {
            this.name = name;
        }
        //abstraktne meetod, mida alamklassid peavad ümbersõnastama (overriding)
        public abstract String favoriteFood();

        public String feedingPlan() {
            return "Serve " + favoriteFood() + "to " + name;
        }
    }

    static class Cat extends Pet {
        Cat(String name) {
            super(name);
        }

        @Override public String favoriteFood() {
            return "fish";
        }
    }

    static class Dog extends Pet {
        Dog(String name) {
            super(name);
        }

        @Override public String favoriteFood() {
            return "chicken"; 
        }
    }

    public static void main(String[] args) {
        Pet[] pets = {new Cat("Whiskers"), new Dog("Buddy")};
        for (Pet pet : pets) {
            System.out.println(pet.feedingPlan());
        }
    }
}
