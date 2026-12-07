package esercizi7dic;

import java.util.*;

public class AttoriPreferiti {

    
    public ArrayList<String> listaAttori = new ArrayList<String>();

    public void inserisciAttori() {
        Scanner input = new Scanner(System.in);

        System.out.print("Inserisci un nome (scrivi 'stop' per terminare): ");
        String nome = input.nextLine();

        
        while (!nome.toLowerCase().equals("stop")) {
            listaAttori.add(nome);
            System.out.print("Inserisci un altro nome (scrivi 'stop' per terminare): ");
            nome = input.nextLine();
        }
        input.close();  
    }

    public void stampaLista() {
        System.out.println();
        System.out.println("Elenco dei nomi inseriti:");

      
        for (String attore : listaAttori) {
            System.out.println(attore);
        }
        System.exit(0);
    }
}