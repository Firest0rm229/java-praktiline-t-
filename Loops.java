/*
Tsükkel (loop) kordab koodiplokki. 
Java-s on kolm põhilist tsükli tüüpi: while, do-while ja for.
For sobib, kui sammude arv on teada või kasutatakse loenduri (counter) muutujat.
While kontrollib tingimust enne iga kordamist (interaction).
Do-while tagab, et koodiplokk täidetakse vähemalt ühe korra.
*/

public class Loops {
  public static void main(String[] args) {
    /*
    for/tsüklis täidetakse deklaratsioon int 1 = 1; ainult kord, enne kui tsükkel algab.
    */
   for (int i = 1; i <=5; i++) {
     System.out.println("puppy obstacle course, lap: " + i);
   }

   for (int basket = 1; basket <= 3; basket++) {
     if (basket == 3) {
        continue; // jätab vahele 3. korvi
     }
     if (basket == 5) {
        break; // katkestab tsükli 5. korvi juures 
     }
     System.out.println("Checked dog toy basket: " + basket);
   }

   /*
   continue jötab vahele tsükli praeguse kodamise (iteration) ja läheb järgmise kordamise juurde.
   break katkestab tsükli täielikult.
   */

   for (int basket = 1; basket <= 6; basket++) {
    if (basket == 3) {
        continue; // jätab vahele 3. korvi 
    }
    if (basket == 5) {
        break; // katkestab tsükli 5. korvi juures 
    }
    System.out.println("Checked dog toy basket: " + basket);
   }

    int snacksLeft = 2;
    while (snacksLeft > 0) {
        System.out.println("Dog ate a snack. Snacks left: " + snacksLeft);
        snacksLeft--; //sama kui snackLeft = snacksLeft - 1;
    }

    /*
    do/while tagab, et koodiplokk täidetakse vähemalt ühe korra.
    */
    int minimumChecks = 0;
    int checksDone = 0;
    do {
        System.out.println("Checking the puppy club card");
        checksDone++;
    } while (checksDone < minimumChecks);

    //kordamine
    //kirjuta for-tsükkel, mis väljastab kursika nelja hüppe numbrid ühest neljani.
    //lisa continue, mis jätab vahele hüppe numbriga kaks.
    for (int jump = 1; jump <= 4; jump++) {
      if (jump == 2) {
        continue;
      }
      System.out.println("Jump: " + jump);
    }
  }
}
