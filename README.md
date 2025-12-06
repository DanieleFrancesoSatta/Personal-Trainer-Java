# Resistance Training Planner

## Descrizione del Progetto

**Resistance Training Planner** è un sistema gestionale sviluppato in Java e progettato per supportare Personal Trainer (PT) e Atleti nella creazione, modifica e visualizzazione di schede di allenamento personalizzate. L’applicazione funziona tramite interfaccia a riga di comando ed è pensata per essere semplice, estendibile e facilmente utilizzabile in contesto universitario o didattico.

Il progetto utilizza:

* Caricamento di un *database esercizi* da file CSV
* Persistenza tramite **serializzazione** (PT e Atleti, con relative schede di allenamento)
* Un modello orientato agli oggetti che rappresenta fedelmente i ruoli e le relazioni del dominio fitness

---

## Funzionalità Principali

### Gestione Utenti

* Login come **Admin** o **Personal Trainer**
* Ruoli con privilegi differenti:

  * **Admin**: gestione dei PT
  * **PT**: gestione clienti e schede

### Gestione Personal Trainer

* Aggiunta di nuovi PT
* Rimozione di PT esistenti
* Caricamento e salvataggio della lista dei PT tramite file serializzato

### Gestione Atleti

Ogni PT può:

* Aggiungere nuovi atleti (registrazione: nome, età, livello, frequenza)
* Rimuovere atleti esistenti
* Visualizzare l’elenco dei propri clienti

### Gestione Schede di Allenamento

* Creazione automatica della scheda in base alla *frequenza settimanale* dell’atleta
* Struttura divisa per giorni (es. Giorno 1, Giorno 2, Giorno 3…)
* Operazioni supportate:

  * Aggiungere esercizi a un giorno
  * Rimuovere esercizi
  * Scambiare due esercizi nella giornata
  * Visualizzare l’intera scheda in maniera dettagliata

### Database Esercizi (da CSV)

* Caricamento da file `resist_train_planner.csv`
* Filtraggio in base a livello, gruppo muscolare, ecc.
* Struttura modellata tramite la classe `Esercizio`

### Persistenza dei Dati

* I PT e i loro atleti (con relative schede) vengono salvati in file `.dat`
* Alla riapertura dell’applicazione, tutto viene ripristinato
* Se i file non esistono, i dati vengono inizializzati da CSV

---

## Come Avviare il Progetto

### Prerequisiti

* **Java 17** o superiore
* IDE consigliato:

  * *IntelliJ IDEA*
  * *Eclipse*
* Il file CSV **deve** essere presente nella directory radice del progetto

### Istruzioni

1. Clona la repository
2. Verifica che `resist_train_planner.csv` sia nella directory principale
3. Esegui il metodo `main` nella classe `src/Main.java`
4. Al primo avvio:

   * Se `PT.dat` e `Database.dat` non esistono, verranno creati automaticamente

---

## Struttura del Codice

Il progetto è organizzato come segue:

### `src/Main.java`

* Punto di ingresso dell’applicazione
* Gestione menu Admin/PT
* Caricamento e salvataggio dei dati tramite serializzazione

### `src/PersonalTrainer.java`

* Modello del PT
* Contiene la lista dei suoi atleti
* Metodi per gestione clienti e operazioni correlate

### `src/Atleta.java`

* Modello dell’atleta
* Dati personali: nome, età, livello
* Scheda di allenamento: lista di liste di `Esercizio`

### `src/Esercizio.java`

* Modello di un esercizio
* Campi: ID, gruppo muscolare, nome, livello, tipo di movimento, attrezzo, articolazione…
* Implementa `Serializable`

### `resist_train_planner.csv`

Contiene il catalogo di tutti gli esercizi disponibili.

---

## Struttura del File CSV

Segue la seguente struttura:

| Colonna      | Descrizione                               | Esempio               |
| ------------ | ----------------------------------------- | --------------------- |
| ID           | Identificativo univoco dell’esercizio     | 163                   |
| Muscle Group | Gruppo muscolare                          | Legs - Quadriceps     |
| Exercise     | Nome dell’esercizio                       | Barbell Reverse Lunge |
| Level        | Livello di difficoltà                     | Intermediate          |
| U/L/C        | Area (Upper / Lower / Core)               | Lower                 |
| P / P        | Movimento (Push / Pull / Static)          | Push                  |
| Modality     | Attrezzatura utilizzata (FW, M, C, ecc.)  | FW                    |
| Joint        | Tipo di articolazione (M-Multi, S-Single) | M                     |

---


---

## Autore

**Daniele Francesco Satta**

Progetto realizzato per l’esame di *Programmazione Java* / *Tecnologie Software*.
