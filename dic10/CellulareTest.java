package dic10;

public class CellulareTest{
    public static void main(String[] args)  {
        Cellulare cliente = new Cellulare();

        cliente.creditoDisponibile = 10;
        cliente.chiamateEffettuate = 2;
        cliente.tariffa = 0.14;

        cliente.display();
    }
}