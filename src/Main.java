import java.io.*;
import java.util.*;

public class Main {
    //I campi statici contengono infomarzioni comuni a tutta la classe
    // Lista per memorizzare i personal trainer
    private static ArrayList<PersonalTrainer> personalTrainers = new ArrayList<>();
    // Lista per memorizzare gli esercizi
    private static final ArrayList<Esercizio> database = new ArrayList<>();

    // Nomi dei file utilizzati per salvare lo stato
    // .dat è un file di dati generico che può contenere diversi tipi di informazioni, solitamente in formato binario o di testo.
    private static final String file_D = "Database.dat";
    private static final String nomeFile = "resist_train_planner.CSV";
    private static final String file_PT = "PT.dat";

    // Carica il database degli esercizi da un file CSV
    public static void caricaDatabaseDaCsv() throws IOException {
        FileReader fr = new FileReader(nomeFile);
        BufferedReader br = new BufferedReader(fr);
        br.readLine(); // Salta la riga dell'intestazione
        for (String linea = br.readLine(); linea != null; linea = br.readLine()) {
            String[] campi = linea.split(";");
            Esercizio e = new Esercizio();
            e.setIdExercise(campi[0]);
            e.setMuscleGroup(campi[1]);
            e.setNameExcercise(campi[2]);
            e.setLevel(campi[3]);
            e.setuLc(campi[4]);
            e.setPushOrPull(campi[5]);
            e.setModality(campi[6]);
            e.setJoint(campi[7]);
            database.add(e);
        }
    }

    // Salva lo stato attuale nei file binari
    public static void salvaStato() throws IOException {
        // Salva il database degli esercizi
        FileOutputStream fDBs = new FileOutputStream(file_D);
        ObjectOutputStream oDBs = new ObjectOutputStream(fDBs);
        // Salva i personal trainer
        FileOutputStream foPTs = new FileOutputStream(file_PT);
        ObjectOutputStream ooPTs = new ObjectOutputStream(foPTs);
        oDBs.writeObject(database);
        ooPTs.writeObject(personalTrainers);
        fDBs.close();
        oDBs.close();
        foPTs.close();
        ooPTs.close();
    }

    // Legge lo stato dai file binari
    public static void leggiStato() throws IOException, ClassNotFoundException {
        // Legge il database degli esercizi
        FileInputStream fDBs = new FileInputStream(file_D); //IOException
        ObjectInputStream oDBs = new ObjectInputStream(fDBs);
        database.clear();
        database.addAll((ArrayList<Esercizio>) oDBs.readObject()); //Può mandare classNotFoundException
        fDBs.close();
        oDBs.close();

        // Legge i personal trainer
        FileInputStream foPTs = new FileInputStream(file_PT);
        ObjectInputStream ooPTs = new ObjectInputStream(foPTs);
        personalTrainers.clear();
        personalTrainers.addAll((ArrayList<PersonalTrainer>) ooPTs.readObject());
        foPTs.close();
        ooPTs.close();
    }

    // Aggiungi un nuovo personal trainer
    public static void addPersonalTrainer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inserisci il nome del nuovo PT:");
        String nome = sc.nextLine();
        System.out.println("Inserisci il cognome del nuovo PT:");
        String cognome = sc.nextLine();
        PersonalTrainer p = new PersonalTrainer(nome, cognome);
        personalTrainers.add(p);
    }

    // Restituisce un personal trainer dato il nome
    public static PersonalTrainer getPersonalTrainer() {
        PersonalTrainer p = null;
        Scanner sc = new Scanner(System.in);

        System.out.println("Stampo lista PT..");
        for (PersonalTrainer pt : personalTrainers) {
            System.out.println("---" + pt.getNome());
        }
        System.out.println("--------------------------------------------");
        while (p == null) {
            System.out.println("Inserisci un nome del PT da rimuovere");
            System.out.println("Premi [0] per tornare indietro");
            String nome = sc.nextLine();
            for (PersonalTrainer p1 : personalTrainers) {
                if (p1.getNome().equalsIgnoreCase(nome))
                    p = p1;
            }
            if (p == null)
                System.out.println("Errore: PT non trovato..");
            if (Objects.equals(nome, "0"))
                break;
        }
        return p;
    }

    // Rimuovi un personal trainer
    public static void removePersonalTrainer() {
        try {
            PersonalTrainer p = getPersonalTrainer();
            personalTrainers.remove(p);
            System.out.println(p.getNome() + " rimosso");
        } catch (NullPointerException e) {
            System.out.println("torno indietro al menù Admin");
        }
    }

    // Menù admin
    public static void menuAdmin() {
        while (true) {
            System.out.println("----------------------------MENU'--ADMIN----------------------------");
            System.out.println("Premi [1] per aggiungere un nuovo PT ");
            System.out.println("Premi [2] per rimuovere un PT");
            System.out.println("Premi [3] per stampare i PT");
            System.out.println("Premi [altro] per tornare indietro");
            System.out.println("--------------------------------------------------------------------");
            Scanner sc = new Scanner(System.in);
            String choose = sc.nextLine();
            switch (choose) {
                case "1":
                    addPersonalTrainer();
                    break;
                case "2":
                    removePersonalTrainer();
                    break;
                case "3":
                    if (!personalTrainers.isEmpty()) {
                        for (PersonalTrainer p : personalTrainers) {
                            System.out.println(p.getNome());
                        }
                    } else
                        System.out.println("Ancora nessun PT.");
                    break;
                default:
                    System.out.println("Torno al menù principale..");
                    return;
            }
        }
    }

    // Stampa gli esercizi per livello
    public static void stampaEserciziPerLivello(Atleta a) {
        for (Esercizio e : database) {
            if (Objects.equals(e.getLevel(), a.getLevel()))
                System.out.println(e);
        }
    }

    // Stampa gli esercizi per livello scelto dall'utente
    public static void stampaEserciziPerLivello() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inserisci il livello (Beginner[1], Intermediate[2], Advanced[3]):");
        String choose = sc.nextLine();

        if (!(choose.equalsIgnoreCase("1") || choose.equalsIgnoreCase("2") || choose.equalsIgnoreCase("3"))) {
            System.out.println("Errore: Il livello non trovato.");
            System.out.println("Premi [0] per tornare indietro");
            System.out.println("Premi [altro] per ricercare");
            if (sc.nextLine().equals("0")) {
                return;
            } else {
                stampaEserciziPerLivello();
                return;
            }
        }
        String lv = "";
        switch (choose) {
            case "1":
                lv = "Beginner";
                break;
            case "2":
                lv = "Intermediate";
                break;
            case "3":
                lv = "Advanced";
                break;
        }
        //filtro gli esercizi per livello:
        ///database.stream(): Crea uno stream degli esercizi presenti nel database. In modo da poter utilizzare le operazioni .filtrer e .tolis
       //.filter è un'operazione intermedia che prende un predicato (una funzione che restituisce true o false) e crea un nuovo stream contenente solo gli elementi che soddisfano il predicato.
        ///.filter(e -> e.getLevel().equalsIgnoreCase(x)): Applica un filtro agli elementi dello stream. L'espressione lambda e -> e.getLevel().equalsIgnoreCase(x) verifica per ogni esercizio e se il suo livello (getLevel()) corrisponde al livello scelto dall'utente (x).
        ///.toList(): Converte lo stream filtrato in una lista (List<Esercizio>).
        String x = lv;
        List<Esercizio> eserciziFiltrati = database.stream()
                .filter(e -> e.getLevel().equalsIgnoreCase(x))
                .toList();//Converto lo stream filtrato in una lista

        if (eserciziFiltrati.isEmpty()) {
            System.out.println("Nessun esercizio trovato per il livello specificato.");
            return;
        }

        int pageSize = 10;
        int startIndex = 0;

        while (true) {
            int s;
            for (s = startIndex; s < Math.min(startIndex + pageSize, eserciziFiltrati.size()); ++s) {
                System.out.println(eserciziFiltrati.get(s));
            }

            System.out.println("[1] prev.   [2] next   [altro] exit");
            try
            {
                s = sc.nextInt();
            }catch (InputMismatchException e)
            {
                System.out.println("Inserire valore valido!!");
                break;
            }

            sc.nextLine();

            if (s == 1) {
                startIndex = Math.max(0, startIndex - pageSize);//Diminuisce startIndex di pageSize (passando alla pagina precedente) ma non permette di andare sotto 0.
            } else if (s == 2) {
                if (startIndex + pageSize >= eserciziFiltrati.size()) { //Controlla se si ha superato l'ultima pag
                    System.out.println("Hai raggiunto l'ultima pagina.");
                } else {
                    startIndex = Math.min(eserciziFiltrati.size() - pageSize, startIndex + pageSize);//Incrementa startIndex di pageSize ma assicura che non superi l'ultimo indice possibile che permetta di visualizzare una pagina completa.
                }
            } else {
                return; //esce dal metodo
            }
        }
    }

    // Restituisce un personal trainer dato il nome
    public static PersonalTrainer getPT(String nome) {
        for (PersonalTrainer p : personalTrainers) {
            if (p.getNome().equalsIgnoreCase(nome))
                return p;
        }
        return null;
    }

    // Restituisce un esercizio dato il nome
    public static Esercizio getEsercizio(String nome) {
        for (Esercizio e : database) {
            if (e.getNameExcercise().equalsIgnoreCase(nome))
                return e;
        }
        return null;
    }

    // Modifica la scheda di un atleta
    public static void modificaScheda(Atleta a) {
        Scanner sc = new Scanner(System.in);
        if (a.getScheda().isEmpty()) {
            System.out.println("Scheda vuota.");
            System.out.println("Premi [1] per creare una nuova scheda per " + a.getNome());
            System.out.println("Premi [altro] per tornare indietro");
            String choose = sc.nextLine();
            if (choose.equals("1")) {
                creaScheda(a);
            } else {
                return;
            }
        } else {
            while (true) {
                int giorno;
                stampaScheda(a);
                try {
                    System.out.println("Inserisci il giorno da modificare:");
                    System.out.println("Premi [0] per tornare indietro");
                    giorno = sc.nextInt();
                    if (giorno == 0)
                        return;

                } catch (Exception e) {
                    System.out.println("Inserire un giorno valido.");
                    sc.nextLine();
                    continue;
                }
                if (giorno > a.getScheda().size() || giorno < 1)
                    System.out.println("Inserire un giorno valido");
                else {
                    System.out.println("Stampo gli esercizi del giorno: " + giorno);
                    for (Esercizio e : a.getScheda().get(giorno - 1)) {
                        System.out.println(e);
                    }
                    sc.nextLine();
                    System.out.println("Premi [0] per aggiungere esercizi");
                    System.out.println("Premi [1] per scambiare esercizi");
                    System.out.println("Premi [2] per rimuovere un esercizio");
                    System.out.println("Premi [altro] per tornare indietro");
                    String choose = sc.nextLine();
                    String esercizio;
                    Esercizio e;
                    switch (choose) {
                        case "0":
                            System.out.println("Inserisci il nome dell'esercizio da aggiungere al giorno " + giorno);
                            esercizio = sc.nextLine();
                            e = getEsercizio(esercizio);
                            if (e == null) {
                                System.out.println("Errore: Nessun esercizio trovato");
                            } else {
                                System.out.println(e.getNameExcercise() + " aggiunto alla scheda del giorno: " + (giorno));
                                a.getScheda().get(giorno - 1).add(e);
                            }
                            break;
                        case "1":
                            e = a.getSchedaEsercizioPerScambioOrimozione(giorno - 1);
                            if (e == null) {
                                System.out.println("Errore: Nessun esercizio trovato");
                            } else {
                                System.out.println("Inserisci il nome dell'esercizio da scambiare con " + e.getNameExcercise());
                                esercizio = sc.nextLine();
                                Esercizio e1 = getEsercizio(esercizio);
                                if (e1 == null) {
                                    System.out.println("Errore: Nessun esercizio trovato");
                                } else {
                                    System.out.println(e1.getNameExcercise() + " aggiunto al posto di: " + e.getNameExcercise());
                                    a.getScheda().get(giorno - 1).remove(e);
                                    a.getScheda().get(giorno - 1).add(e1);
                                }
                            }
                            break;
                        case "2":
                            e = a.getSchedaEsercizioPerScambioOrimozione(giorno - 1);
                            if (e == null) {
                                System.out.println("Errore: Nessun esercizio trovato");
                            } else {
                                System.out.println(e.getNameExcercise() + " rimosso dalla scheda");
                                a.getScheda().get(giorno - 1).remove(e);
                            }
                            break;
                        default:
                            return;
                    }
                }
            }
        }
    }

    // Crea una nuova scheda per un atleta
    public static void creaScheda(Atleta a) {
        System.out.println("Stampo le caratteristiche dell'atleta...");
        System.out.println(a);
        int i = 0;
        ArrayList<ArrayList<Esercizio>> scheda = new ArrayList<>();
        for (int j = 0; j < a.getFrequenza(); j++) {
            scheda.add(new ArrayList<>());
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("-----------------------------------------------------------------------------------");
            System.out.println("Premi [1] per vedere gli esercizi del giorno:  " + (i + 1));
            System.out.println("Premi [2] per vedere la scheda completa");
            System.out.println();
            System.out.println("Premi [+] per andare al giorno successivo, [-] per andare a quello precedente");
            System.out.println("Premi [0] per tornare indietro al menù principale.");
            System.out.println("Oppure digita il nome dell'esercizio da aggiungere al giorno " + (i + 1) + " di frequenza");
            System.out.println("-----------------------------------------------------------------------------------");
            String choose = sc.nextLine();

            switch (choose) {
                case "+":
                    if (i < a.getFrequenza() - 1) {
                        i++;
                    } else {
                        System.out.println("Errore: già all'ultimo giorno");
                    }
                    continue;

                case "-":
                    if (i > 0) {
                        i--;
                    } else {
                        System.out.println("Errore: già al primo giorno");
                    }
                    continue;

                case "0":
                    System.out.println("Torno al menù...");
                    return;
                case "1":
                    if (scheda.get(i) != null) {
                        for (Esercizio e : scheda.get(i)) {
                            System.out.println(e);
                        }
                    } else {
                        System.out.println("Giorno " + (i + 1) + " vuoto");
                    }
                    break;
                case "2":
                    stampaScheda(a);
                    break;
                default:
                    Esercizio e = getEsercizio(choose);
                    if (e == null) {
                        System.out.println("Errore: Nessun esercizio trovato");
                    } else {
                        System.out.println(e.getNameExcercise() + " aggiunto alla scheda del giorno: " + (i + 1));
                        scheda.get(i).add(e);
                    }
                    break;
            }
            a.setScheda(scheda);
        }
    }

    // Stampa la scheda di un atleta
    public static void stampaScheda(Atleta a) {
        if (a.getScheda() == null) {
            System.out.println("L'atleta non ha ancora nessuna scheda..");
            return;
        }
        for (int i = 0; i < a.getScheda().size(); i++) {
            System.out.println("Giorno " + (i + 1) + ":");
            ArrayList<Esercizio> giorno = a.getScheda().get(i);
            if (giorno != null) {
                for (Esercizio e : giorno) {
                    System.out.println(e);
                }
            } else {
                System.out.println("Nessun esercizio per questo giorno.");
            }
        }
    }

    // Rimuovi un cliente dalla lista clienti di un personal trainer
    public static void removeClient(PersonalTrainer pt) {
        Atleta a = null;
        Scanner sc = new Scanner(System.in);
        if (!pt.getClienti().isEmpty()) {
            System.out.println("Stampo tutti i clienti:");
            for (Atleta x : pt.getClienti()) {
                System.out.println(x);
            }
            a = pt.getCliente();
            if (a == null) {
                System.out.println("Torno indietro...");
                return;
            }
            a.getScheda().clear();
            pt.getClienti().remove(a);
            System.out.println(a.getNome() + " rimosso!");
        } else {
            System.out.println("Nessun cliente.");
        }
    }

    // Menù per i personal trainer
    public static void menuPT() {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------------------------ACCEDI----------------------------");
        PersonalTrainer pt = null;
        while (pt == null) {
            System.out.println("Inserisci il tuo nome per accedere:");
            System.out.println("Premi [0] per tornare indietro");
            String nome = sc.nextLine();
            pt = getPT(nome);
            if (pt == null) {
                System.out.println("PT inesistente...");
            }
            if (Objects.equals(nome, "0"))
                return;
        }
        while (true) {
            System.out.println("----------------------------MENU'--PT----------------------------");
            System.out.println("Benvenuto " + pt.getNome());
            System.out.println("Premi [1] per aggiungere un nuovo cliente ");
            System.out.println("Premi [2] per creare una scheda per un cliente ");
            System.out.println("Premi [3] per rimuovere un cliente");
            System.out.println("Premi [4] per stampare tutti i propri clienti: ");
            System.out.println("Premi [5] per stampare la scheda di un cliente");
            System.out.println("premi [6] per modificare la scheda di un cliente");
            System.out.println("Premi [7] per stampare tutti gli esercizi per livello di difficoltà");
            System.out.println("Premi [altro] per tornare al menu' principale");
            System.out.println("----------------------------------------------------------------");
            String choose = sc.nextLine();
            switch (choose) {
                case "1":
                    pt.addClient();
                    break;
                case "2":
                    try {
                        creaScheda(pt.getCliente());
                    } catch (NullPointerException e) {
                        System.out.println("Torno al menù");
                    }
                    break;
                case "3":
                    removeClient(pt);
                    break;
                case "4":
                    if (!pt.getClienti().isEmpty()) {
                        System.out.println("Stampo tutti i clienti");
                        for (Atleta x : pt.getClienti()) {
                            System.out.println(x);
                        }
                    } else
                        System.out.println("Ancora nessun cliente.");
                    break;
                case "5":
                    Atleta a = pt.getCliente();
                    if (a.getScheda().isEmpty())
                        System.out.println("Scheda ancora non disponibile");
                    if (a != null)
                        stampaScheda(a);
                    break;
                case "6":
                    Atleta a1 = pt.getCliente();
                    if (a1 != null) {
                        modificaScheda(a1);
                    } else
                        System.out.println();
                    break;
                case "7":
                    stampaEserciziPerLivello();
                    break;
                default:
                    return;
            }
        }
    }

    // Metodo principale
    public static void main(String[] args) throws IOException {
        try {
            leggiStato();
            System.out.println("Salvataggio caricato");
        } catch (IOException | ClassNotFoundException e) {
            caricaDatabaseDaCsv();
        }
        caricaDatabaseDaCsv();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("---------------------MENU'-PRINCIPALE-----------------------");
            System.out.println("Premi [1] per accedere come admin ");
            System.out.println("Premi [2] per accedere al menù come PT");
            System.out.println("Premi [altro] per SALVARE e uscire");
            System.out.println("------------------------------------------------------------");
            String choose = sc.nextLine();
            switch (choose) {
                case "1":
                    menuAdmin();
                    break;
                case "2":
                    menuPT();
                    break;
                default:
                    System.out.println("Salvataggio in corso...");
                    salvaStato();
                    return;
            }
        }
    }
}
