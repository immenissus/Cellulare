package dic10;

import java.util.Scanner;



public class Cellulare {

    private double creditoDisponibile;
    private int chiamateEffettuate;
    private double tariffa;

    public void display(){
    Scanner input = new Scanner(System.in);

   

    System.out.println(
        "1 Refill\n" +
        "2 Set tariff\n" +
        "3 Call\n" +
        "4 Credit\n" +
        "5 Call counter\n" +
        "6 Reset calls\n" +
        "7 Turn off");


    int scelta = input.nextInt(); input.nextLine();

    switch(scelta){
        case 1:
            System.out.println("Ricaricare di un importo di 5, 10 o 25€");
            int ricarica = input.nextInt();
            while (ricarica != 5 && ricarica != 10 && ricarica != 25) {
                System.out.println("Ricaricare di un importo di 5, 10 o 25€");
                ricarica = input.nextInt(); input.nextLine();
            }
            System.out.println("Confermare si/no");
            String risposta =input.nextLine();
            if (risposta.equalsIgnoreCase("si")){
                creditoDisponibile = creditoDisponibile + ricarica;
            }
            else {
              System.out.println("Cancellato");  
            }
                break;
            
        case 2:
            System.out.println("La tua tariffa è " + tariffa + "euro per min\n Cambiare la tariffa si/no");
            risposta =input.nextLine();
            if (risposta.equalsIgnoreCase("si")){
                tariffa = input.nextDouble();
            }
                break;

        case 3:
            if (creditoDisponibile > 0 && tariffa > 0){
                System.out.print("Inserisci il numero da chiamare");
                String numero = input.nextLine();
                System.out.print("Inserisci la durata della chiamata");
                int durata = input.nextInt();
                if (durata > creditoDisponibile / tariffa){
                    chiamateEffettuate++;
                    creditoDisponibile = 0;
                    System.out.print("Credito esaurito");
                }
                    else{
                    chiamateEffettuate++;
                    creditoDisponibile = creditoDisponibile - durata * tariffa;
                }
            }
            break;

        case 4:
            System.out.print("Credito disponibile: " + creditoDisponibile + "euro");
            break;

        case 5:
            System.out.print(" la quantità di chiamate effettuate: " + chiamateEffettuate);
            break;
        
        case 6:
            System.out.print("Azzerare la quantità di chiamate effettuate? si/no");
            risposta =input.nextLine();
            if (risposta.equalsIgnoreCase("si")){
                chiamateEffettuate = 0;
            }

            else{
                System.out.print("Cancellato");
            }
            break;

        case 7: 
        System.out.print("Spegnere cellulare? si/no");
            risposta =input.nextLine();
            if (risposta.equalsIgnoreCase("si")){
                System.out.print("Cellulare è spento");
            }

            else{
                System.out.print("Cancellato");
            }
            break;

        default:
            System.out.print("Risposta sbagliata");
            break;
            

    }

input.close();
}

        public static void main(String[] args)  {
        Cellulare cliente = new Cellulare();

        cliente.creditoDisponibile = 10;
        cliente.chiamateEffettuate = 2;
        cliente.tariffa = 0.14;

        cliente.display();
    }

}
