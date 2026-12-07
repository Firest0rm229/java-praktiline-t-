/*
Massiv hoiab väärtusi kindlas järjekorras.
Iga elemendi juurde pääseb indeksi kaudu.
Indeksid algavad nullist. 
Massiv on kasulik kui tahad töödeleda väärtuste kogumit ühe tsükli abil.
Java-s on massivid tüübi kindlad (type-safe). Näiteks int[] hoiab ainult int-tüüpi väärtusi.
*/
public class Arrays {
  public static void main(String[] args) {

    /*
    int[] on täisarvude massiiv. Deklaratsioon int[] snacksEarned määrab massiivi tüübi ja nime.

    */
    int[] snacksEarned = {4, 7, 10};
    snacksEarned[0] = 5; //omistab esimesele elemendile uue väärtuse
    System.out.println("Numbers on dogs " + snacksEarned.length );

    for (int index = 0; index < snacksEarned.length; index++) {
      System.out.println("Dog " + (index + 1) + " earned " + snacksEarned[index] + " snacks.");
    }

    //laiendatuds for-tsükkel (enhanced for loop) on mugav massiivi elementide läbikäimiseks.
    int total = 0;
    for (int count : snacksEarned) {
        total += count;
    }
    System.out.println("Total snacks earned: " + total);

    //kordamine
    /*
    loo massiiv arvudega 1, 2, 3, 4. Kasuta laiendatud for-tsüklit, et väljastada iga elemendi väärtus ja summa.
    */
   int[] numbers = {1, 2, 3, 4};
    int sum = 0;

    for (int num : numbers) {
      System.out.println("Element: " + num);
      sum += num;
    }
    System.out.println("Sum: " + sum);
    int total2 = 0;
    for (int count : snacksEarned) {
        total2 += count;
    }
    System.out.println("Total: " + total2);
  }
}
