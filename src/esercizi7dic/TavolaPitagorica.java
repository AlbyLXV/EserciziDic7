package esercizi7dic;

public class TavolaPitagorica {

	public static void main(String[] args) {
		for (int riga = 1; riga <= 10; riga++) {
            for (int colonna = 1; colonna <= 10; colonna++) {
                int prodotto = riga * colonna;

                if (prodotto < 10) {
                    System.out.print("   " + prodotto); // 3 spazi per 1 cifra
                } else if (prodotto < 100) {
                    System.out.print("  " + prodotto);  // 2 spazi per 2 cifre
                } else {
                    System.out.print(" " + prodotto);   // 1 spazio per 3 cifre (100)
                }
            }
            System.out.println(); // Va a capo alla fine della riga
        }
    }
}