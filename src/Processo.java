import java.util.Scanner;

/**
 * @author Forini Giorgio 5CINF
 * @version 1.0
 *
 * Questa è la classe proncipale e gestisce l'intero processo di produzione e cpntrollo degli orologi
 * chiede quanti orologi si vuole produrre e avvia due thread. Assemblaggio e Controllo.
 */

public class Processo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("produzione di orologi meccanici:");
        System.out.print("Quanti orologi vuoi produrre? ");
        int quantita = input.nextInt();

        for (int i = 1; i <= quantita; i++) {
            System.out.println("\n PRODUZIONE OROLOGIO N° " + i );
            /** avvia in parallelo i due thread per l'orologio che stiamo producendo */
            Assemblaggio assemblaggio = new Assemblaggio(i);
            Controllo controllo = new Controllo(i);
            assemblaggio.start();
            controllo.start();
            /** aspetta che finiscano entrambi i thread */
            try {
                assemblaggio.join();
                controllo.join();
            } catch (InterruptedException e) {
                System.out.println(" Errore durante l'attesa dei thread: " + e.getMessage());
            }

            System.out.println(" Orologio n " + i + " completato.");
        }

        System.out.println("\n Completata produzione orologi.");
        input.close();
    }
}