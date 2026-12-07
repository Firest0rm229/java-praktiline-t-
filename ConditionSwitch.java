/*
switch võimaldab valida ühe väärtuse põhjal sobiva koodiharu.
*/

public class ConditionSwitch {
    public static void main(String[] args) {
        String command = "sit";

        /*
        klassikaline switch sobib näiteks int-, char- ja String-tüüpi väärtustele jaoks.
        */
        switch (command) {
            case "sit":
                System.out.println("Sit please!");
                break;
            case "fetch":
                System.out.println("Fetch the ball!");
                break;
            default:
                System.out.println("Unknown command");
                break;
        }

        int roomNumber = 2;
        switch (roomNumber) {
            case 1:
            case 2:
                System.out.println("Kitchen room");
                break;
            case 3:
                System.out.println("Living room");
                break;
            default:
                System.out.println("Unknown room");
                break;
        }

        //Java 14+
        String message = switch (command) {
            case "sit" -> "Sit please!";
            case "fetch" -> "Fetch the ball!";
            default -> "Unknown command";
        };
        System.out.println(message);

        /*
        Loo String-tüüpi muutuja "activity". Kirjuta switch-lause harudega "eat", "play", ja "sleep".
        Iga haru väljastab sobiva tegevuse sõnumi. Lisa ka default-haru, mis väljastab sõnumi "Unknown activity".
        */
        String activity = "eat";

        switch (activity) {
            case "eat":
                System.out.println("Time to eat!");
                break;
            case "play":
                System.out.println("Let's play!");
                break;
            case "sleep":
                System.out.println("Time to sleep!");
                break;
            default:
                System.out.println("Unknown activity");
                break;
        }
    }
}
