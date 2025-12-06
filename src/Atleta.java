import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Atleta implements Serializable {
    // Attributi dell'atleta
    private String nome;
    private int età;
    private String level;
    private ArrayList<ArrayList<Esercizio>> scheda = new ArrayList<>();
    private int frequenza;

    // Costruttore per inizializzare gli attributi
    public Atleta(String nome, int età, String level, int frequenza) {
        this.nome = nome;
        this.età = età;
        this.level = level;
        this.frequenza = frequenza;
    }

    // Getter per il nome
    public String getNome() {
        return nome;
    }

    // Setter per il nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter per l'età
    public int getEtà() {
        return età;
    }

    // Setter per l'età
    public void setEtà(int età) {
        this.età = età;
    }

    // Getter per il livello
    public String getLevel() {
        return level;
    }

    // Setter per il livello
    public void setLevel(String level) {
        this.level = level;
    }

    // Getter per la frequenza
    public int getFrequenza() {
        return frequenza;
    }

    // Setter per la scheda di esercizi
    public void setScheda(ArrayList<ArrayList<Esercizio>> scheda) {
        this.scheda = scheda;
    }

    // Getter per la scheda di esercizi
    public ArrayList<ArrayList<Esercizio>> getScheda() {
        return scheda;
    }

    // Restituisce un esercizio dalla scheda dato il giorno di frequenza
    public Esercizio getSchedaEsercizioPerScambioOrimozione(int i) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Inserisci il nome dell'esercizio da scambiare/rimuovere ");
            String nome = sc.nextLine();
            for (Esercizio esercizio : scheda.get(i)) {
                if (esercizio.getNameExcercise().equalsIgnoreCase(nome)) {
                    return esercizio;
                }
            }
            System.out.println("Esercizio non trovato");
            System.out.println("Premi [0] per tornare indietro");
            System.out.println("Premi [altro] per ricercare");
            if (Objects.equals(sc.nextLine(), "0")) {
                return null;
            }
        }
    }


    @Override
    public String toString() {
        return "----  "+
                "nome=" + nome + '\'' +
                ", età=" + età +
                ", level='" + level + '\'' +
                ", frequenza=" + frequenza +
                "  ----";
    }
}
