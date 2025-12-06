import java.io.Serializable;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Objects;
import java.util.Scanner;

public class PersonalTrainer implements Serializable {
    // Attributi del personal trainer
    private String nome;
    private String cognome;
    private ArrayList<Atleta> clienti = new ArrayList<>();

    // Costruttore per inizializzare nome e cognome
    public PersonalTrainer(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
    }

    // Getter per il cognome
    public String getCognome() {
        return cognome;
    }

    // Getter per il nome
    public String getNome() {
        return nome;
    }

    // Restituisce un cliente basato sul nome
    public Atleta getCliente() {
        Atleta a = null;
        Scanner sc = new Scanner(System.in);

        while (a == null) {
            System.out.println("Inserisci un nome del cliente a cui Modificare la scheda");
            System.out.println("Premi [0] per tornare indietro");
            String nome = sc.nextLine();

            if (Objects.equals(nome, "0")) {
                return null; // Torna indietro se il nome è "0"
            }

            for (Atleta a1 : clienti) {
                if (a1.getNome().equalsIgnoreCase(nome)) {
                    a = a1; // Assegna il cliente trovato ad 'a'
                    break; // Esci dal ciclo for se trovi il cliente
                }
            }

            if (a == null) {
                System.out.println("Errore: cliente non trovato..");
            }

        }

        return a;
    }

    // Getter per la lista dei clienti
    public ArrayList<Atleta> getClienti() {
        return clienti;
    }

    // Aggiungi un nuovo cliente
    public void addClient() {
        System.out.println("----------------------------ADD--CLIENT----------------------------");
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Inserisci il nome:");
            String nome = sc.nextLine();
            System.out.println("Inserisci l'età:");

            int eta = sc.nextInt();
            String livello = "";
            int choose = 0;
            boolean ok = false;
            sc.nextLine(); // Consuma la linea residua
            while (!ok) {
                System.out.println("Inserisci il livello (Beginner [1]/Intermediate [2] /Advanced [3]):");
                choose = sc.nextInt();
                if (choose == 1 || choose == 2 || choose == 3)
                    ok = true;
                else {
                    System.out.println("Errore");
                }
            }
            livello = switch (choose) {
                case 1 -> "Beginner";
                case 2 -> "Intermediate";
                case 3 -> "Advanced";
                default -> livello;
            };
            System.out.println("Inserisci la frequenza: ");
            int frequenza = sc.nextInt();
            Atleta a = new Atleta(nome, eta, livello, frequenza);
            clienti.add(a);
        } catch (InputMismatchException e) {
            System.out.println("Inserire un valore corretto");
            addClient();
        }

    }
}
