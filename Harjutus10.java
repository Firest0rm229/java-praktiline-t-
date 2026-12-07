public class Harjutus10 {
    static class ParkingMeter {
        private static final int PRICE = 3; //Vahetatud 2 -> 3 nagu ülesandes nõutud
        private int coins;

        boolean insertCoin(int value) {
            if (value <= 0) {
                return false;
            }
            coins += value;
            return true;
        }

        boolean buyParkingTicket() {
            if (coins < PRICE) {
                return false;
            }
            coins -= PRICE;
            return true;
        }

        int getCoins() {
            return coins;
        }

        //Lisatud
        int refund() {
            int returnedCoins = coins;
            coins = 0;
            return returnedCoins;
        }
    }

    public static void main(String[] args) {
        ParkingMeter meter = new ParkingMeter();
        meter.insertCoin(1);
        System.out.println("Parking ticket issued? " + meter.buyParkingTicket());
        meter.insertCoin(1);
        System.out.println("Parking ticket issued? " + meter.buyParkingTicket());
        System.out.println("Coins left: " + meter.getCoins());

        //Lisatud nagu ülesandes nõutud (piisav 3 münti pileti ostmiseks)
        meter.insertCoin(2);
        System.out.println("Parking ticket issued? " + meter.buyParkingTicket());
        System.out.println("Coins left: " + meter.getCoins());
        System.out.println("Refunded coins: " + meter.refund());
        System.out.println("Coins left after refund: " + meter.getCoins());
    }
}