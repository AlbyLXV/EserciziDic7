package esercizi7dic;

public class Fibonacci {

    public void mostraSequenza() {
        int precedente = 0;
        int corrente = 1;

        while (precedente < 100) {
            System.out.print(precedente + " ");

            int prossimo = precedente + corrente;
            precedente = corrente;
            corrente = prossimo;
        }
    }
}