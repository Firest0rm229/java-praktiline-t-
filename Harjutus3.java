public class Harjutus3 {
    enum DriveMode {
        ECO,
        SPORT,
        COMFORT //Lisatud:
    }

    public static void main(String[] args) {
        DriveMode mode = DriveMode.ECO;
        System.out.println("Drive mode: " + mode.name());
        System.out.println("ECO mode? " + (mode == DriveMode.ECO));

        //Lisatud:
        mode = DriveMode.COMFORT;
        System.out.println("Drive mode: " + mode.name());
        System.out.println("SPORT mode? " + (mode == DriveMode.SPORT));
    }
}
