# Relazione di Progetto: Gym Subscription Manager in Java (MVC)

## 1. Descrizione Generale del Progetto
Il progetto consiste nello sviluppo di un sistema gestionale per le iscrizioni ai corsi di una palestra, implementato in **Java** seguendo il pattern architetturale **Model-View-Controller (MVC)**. 

Il software gestisce l'intero ciclo di vita delle iscrizioni: inserimento con validazione dinamica, visualizzazione ordinata, ricerca con filtri multipli ed eliminazione con ricompattamento in memoria.

---

## 2. Architettura del Software (Pattern MVC)

Il sistema è suddiviso in moduli indipendenti per garantire manutenibilità e disaccoppiamento del codice:

* **Model (Archivio, Iscrizione):**
  * Iscrizione: implementata come **Java Record** immutabile; implementa `Comparable<Iscrizione>` per definire l'ordinamento naturale per cognome e, a parità, per nome del corso.
  * Archivio: incapsula l'array delle iscrizioni, gestisce la generazione univoca degli ID casuali (tra 1 e 2000) tramite `HashSet` per evitare collisioni, e implementa le logiche di ricerca ed eliminazione con traslazione dell'array.
* **View (View):**
  * Gestisce l'interfaccia utente testuale da riga di comando (CLI).
  * Si occupa dell'acquisizione dell'input da console (`Scanner`) e della formattazione tabellare dei dati tramite `String.format` e `System.out.printf`.
* **Controller (`Controller`):**
  * Coordina il flusso dell'applicazione e la navigazione del menu.
  * Valida l'input dell'utente intercettando le eccezioni prima di inoltrare i dati al Model.
* **Main Entry Point (`E_19_06_2026`):**
  * Istanzia il Controller e avvia il loop principale del programma.

---

## 3. Funzionalità Implementate

* **1. Inserimento Iscrizioni con Validazione:**
  * Generazione automatica di un ID univoco casuale compreso tra 1 e 2000.
  * Assegnazione automatica della fascia d'età: junior(<18), adulto(18 > && < 60), senior (>60).
  * Controllo di validità sul formato data a 10 caratteri (`dd-mm-aaaa`) e sull'età (valore numerico > 0).
* **2. Visualizzazione Ordinata:**
  * Ordinamento dell'elenco per cognome del cliente mediante interfaccia `Comparable`.
* **3. Ricerca Filtrata:**
  * Ricerca per sottostringa nel nome del corso e per soglia minima di età.
* **4. Eliminazione Iscrizione:**
  * Ricerca dei record per cognome con visualizzazione numerata dei candidati.
  * Eliminazione puntuale con traslazione (shift a sinistra) e ridimensionamento dell'array.

---

## 4. Dettagli Tecnici e Best Practices Applicate

* **Java Records:** Utilizzo dei record per i Data Transfer Objects (DTO), garantendo immutabilità strutturale e generazione nativa di `toString`, `equals` e `hashCode`.
* **Robust Input Handling:** Cicli di acquisizione protetti da blocchi `try-catch` (`NumberFormatException`) e controlli personalizzati con `IllegalArgumentException` per prevenire campi vuoti o formati non validi.
* **Manipolazione Dinamica degli Array:** Uso di `Arrays.copyOf` e algoritmi di traslazione manuale per la cancellazione in-place degli elementi.

---

## 5. Come Compilare ed Eseguire

### Requisiti
* Java Development Kit (JDK 17 o superiore)
** Esecuzione **
Bash
java -cp bin com.mycompany.e_19_06_2026.E_19_06_2026

### Compilazione da Terminale
```bash
javac -d bin *.java
