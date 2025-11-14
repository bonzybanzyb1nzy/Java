/**
 * @author Forini Giorgio 5CINF
 * @version 1.0
 * questo thread rappresenta la fase di assemblaggio dell'orologio e simula
 * i vari passaggi dell assemblamento con delle piccole pause tra i vari passaggi.
 */

class Assemblaggio extends Thread {

    private int numeroOrologio;
    public Assemblaggio(int numeroOrologio) {
        this.numeroOrologio = numeroOrologio;
    }

    @Override
    public void run() {
        try {
            System.out.println("Assemblaggio: inizio montaggio componenti.");
            Thread.sleep(1500);
            System.out.println("Assemblaggio: montaggio ingranaggi.");
            Thread.sleep(1500);
            System.out.println("Assemblaggio: montaggio lancette.");
            Thread.sleep(1500);
            System.out.println("Assemblaggio completato.");
        } catch (InterruptedException e) {
            System.out.println("Assemblaggio interrotto.");
        }
    }
}