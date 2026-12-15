
package dic10;

import java.util.Scanner;

public class Cellulare {

    Scanner input = new Scanner(System.in);

    private double creditoDisponibile;
    private int chiamateEffettuate;
    private double tariffa;

    

    public Cellulare() {
    }


    public void display() {

        boolean attivo = true;
        while(attivo){

        System.out.println(
            "1 Refill\n" +
            "2 Set tariff\n" +
            "3 Call\n" +
            "4 Credit\n" +
            "5 Call counter\n" +
            "6 Reset calls\n" +
            "7 Turn off");

        int scelta = input.nextInt();
        input.nextLine();

        switch (scelta) {

            case 1:
                ricarica();
                break;

            case 2:
                cambiaTariffa();
                break;

            case 3:
                chiama();
                break;

            case 4:
                visualizzaCredito();
                break;

            case 5:
                visualizzaChiamate();
                break;

            case 6:
                azzeraChiamate();
                break;

            case 7:
                spegni();
                attivo = false;
                break;

            default:
                System.out.println("Risposta sbagliata");
                break;
        }
    }
}
    public void ricarica() {

        System.out.println("Ricaricare di un importo di 5, 10 o 25€");

        int ricarica = input.nextInt();
        input.nextLine();

        while (ricarica != 5 && ricarica != 10 && ricarica != 25) {

            System.out.println("Importo non valido. Inserire 5, 10 o 25€");

            ricarica = input.nextInt();
            input.nextLine();
        }

        System.out.println("Confermare si/no");
        String risposta = input.nextLine();

        if (risposta.equalsIgnoreCase("si")) {

            creditoDisponibile = creditoDisponibile + ricarica;

            System.out.println("Ricarica effettuata");

        } else {

            System.out.println("Cancellato");
        }
    }

    public void cambiaTariffa() {

        System.out.println("La tua tariffa è " + tariffa + " euro per min");
        System.out.println("Cambiare la tariffa? si/no");

        String risposta = input.nextLine();

        if (risposta.equalsIgnoreCase("si")) {

            System.out.println("Inserisci la nuova tariffa");
            double nuovaTariffa = input.nextDouble();
            input.nextLine();

            if (nuovaTariffa > 0) {
                tariffa = nuovaTariffa;
            } else {
                System.out.println("Tariffa non valida");
            }
        }
    }

    public void chiama() {

        if (creditoDisponibile > 0 && tariffa > 0) {

            System.out.println("Inserisci il numero da chiamare");
            String numero = input.nextLine();

            System.out.println("Inserisci la durata della chiamata in minuti");
            int durata = input.nextInt();
            input.nextLine();

            if (durata > 0) {

                chiamateEffettuate++;

                if (durata * tariffa >= creditoDisponibile) {

                    creditoDisponibile = 0;

                    System.out.println("Credito esaurito");

                } else {

                    creditoDisponibile = creditoDisponibile - durata * tariffa;
                }

            } else {

                System.out.println("Durata non valida");
            }

        } else {

            System.out.println("Credito o tariffa insufficienti");
        }
    }



    public void visualizzaCredito() {

        System.out.println("Credito disponibile: " + creditoDisponibile + " euro");
    }




    public void visualizzaChiamate() {

        System.out.println("Quantità di chiamate effettuate: " + chiamateEffettuate);
    }
    public void azzeraChiamate() {

        System.out.println("Azzerare la quantità di chiamate effettuate? si/no");

        String risposta = input.nextLine();

        if (risposta.equalsIgnoreCase("si")) {

            chiamateEffettuate = 0;

            System.out.println("Contatore azzerato");

        } else {

            System.out.println("Cancellato");
        }
    }



    public void spegni() {

        System.out.println("Spegnere cellulare? si/no");

        String risposta = input.nextLine();

        if (risposta.equalsIgnoreCase("si")) {

            System.out.println("Cellulare spento");

        } else {

            System.out.println("Cancellato");
        }
    }
}
