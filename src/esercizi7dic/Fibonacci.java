package esercizi7dic;

public class Fibonacci {

	public static void main(String[] args) {
		int precedente = 0;
        int corrente = 1;

        // Continua finché il valore da stampare è minore di 100
        while (precedente < 100) {
            System.out.print(precedente + " ");

            int prossimo = precedente + corrente;
            precedente = corrente;
            corrente = prossimo;
        }

        System.out.println(); 
    }
}