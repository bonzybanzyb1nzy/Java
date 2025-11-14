/**
 * @author Forini Giorgio 5CINF
 * @version 1.0
 * questo thread rappresenta la fase di controllo qualita degli orologi e
 * vengono simulati i vari passaggi che un nuovo orologio deve passare.
 */

class Controllo extends Thread {

    private int numeroOrologio;
    public Controllo(int numeroOrologio) {
        this.numeroOrologio = numeroOrologio;
    }

    @Override
    public void run() {
        try {
            System.out.println("Controllo Qualità: avviamento controllo qualità.");
            Thread.sleep(1000);
            System.out.println("Controllo Qualità: verifica movimento delle lancette.");
            Thread.sleep(1500);
            System.out.println("Controllo Qualità: materiali.");
            Thread.sleep(1500);
            System.out.println("Controllo Qualità completato.");
        } catch (InterruptedException e) {
            System.out.println("Controllo Qualità interrotto.");
        }
    }
}