public class Registro {
    // Attributi del registro
    private Studente[] studenti;      // Array di studenti (massimo 100 studenti)
    private int numeroStudenti;       // Contatore: quanti studenti ci sono nel registro
    private String materia;           // Nome della materia del registro
    
    // Costruttore: crea un nuovo registro per una materia
    public Registro(String materia) {
        this.materia = materia;
        this.studenti = new Studente[100];  // Creo un array che può contenere max 100 studenti
        this.numeroStudenti = 0;            // All'inizio il registro è vuoto
    }
    
    // Metodo getter: restituisce il nome della materia
    public String getMateria() {
        return materia;
    }
    
    // Metodo per aggiungere uno studente al registro
    public void aggiungiStudente(Studente s) {
        // Controllo se c'è ancora spazio nell'array
        if (numeroStudenti < 100) {
            // Aggiungo lo studente nella prima posizione libera
            studenti[numeroStudenti] = s;
            // Aumento il contatore degli studenti
            numeroStudenti++;
        } else {
            // L'array è pieno, non posso aggiungere altri studenti
            System.out.println("Attenzione: raggiunto il numero massimo di studenti!");
        }
    }
    
    // Metodo per cercare uno studente nel registro
    // Restituisce lo studente se lo trova, altrimenti null
    public Studente cercaStudente(String nome, String cognome) {
        // Ciclo per controllare tutti gli studenti nel registro
        for (int i = 0; i < numeroStudenti; i++) {
            // Prendo lo studente in posizione i
            Studente s = studenti[i];
            
            // equalsIgnoreCase confronta due stringhe ignorando maiuscole/minuscole
            // Esempio: "Mario" == "mario" restituisce true
            boolean nomeUguale = s.getNome().equalsIgnoreCase(nome);
            boolean cognomeUguale = s.getCognome().equalsIgnoreCase(cognome);
            
            // Se nome E cognome corrispondono, ho trovato lo studente
            if (nomeUguale && cognomeUguale) {
                return s;  // Restituisco lo studente trovato
            }
        }
        
        // Se arrivo qui, non ho trovato lo studente
        return null;
    }
    
    // Metodo per assegnare un voto a uno studente
    public void assegnaVoto(String nome, String cognome, double valore) {
        // Cerco lo studente nel registro
        Studente s = cercaStudente(nome, cognome);
        
        // Se ho trovato lo studente (s non è null)
        if (s != null) {
            // Creo un nuovo voto
            Voto v = new Voto(valore);
            
            // Controllo che il voto sia valido (diverso da 0)
            if (v.getValore() != 0) {
                // Aggiungo il voto allo studente
                s.aggiungiVoto(v);
            }
        }
    }
    
    // Metodo per visualizzare l'elenco degli studenti
    // Restituisce una stringa con tutti i nomi
    public String visualizzaStudenti() {
        // Se non ci sono studenti nel registro
        if (numeroStudenti == 0) {
            return "Nessuno studente presente nel registro.";
        }
        
        // Creo una stringa con l'elenco
        String elenco = "ELENCO STUDENTI:\n\n";
        
        // Ciclo per aggiungere ogni studente all'elenco
        for (int i = 0; i < numeroStudenti; i++) {
            // Aggiungo il numero progressivo e il nome completo
            elenco = elenco + (i + 1) + ". " + studenti[i].getNomeCompleto() + "\n";
        }
        
        return elenco;
    }
    
    // Metodo per visualizzare i voti di uno studente
    // Restituisce una stringa con tutti i voti e la media
    public String visualizzaVoti(String nome, String cognome) {
        // Cerco lo studente
        Studente s = cercaStudente(nome, cognome);
        
        // Se non ho trovato lo studente
        if (s == null) {
            return "Studente non trovato!";
        }
        
        // Se lo studente non ha ancora voti
        if (s.getNumeroVoti() == 0) {
            return s.getNomeCompleto() + " non ha ancora voti.";
        }
        
        // Creo la stringa con i voti
        String risultato = "VOTI DI " + s.getNomeCompleto() + ":\n\n";
        
        // Ciclo per aggiungere ogni voto
        for (int i = 0; i < s.getNumeroVoti(); i++) {
            risultato = risultato + "Voto " + (i + 1) + ": " + 
                       s.getVoti()[i].getValore() + "\n";
        }
        
        // Aggiungo la media
        // String.format("%.2f", ...) serve per mostrare solo 2 decimali
        // Esempio: 7.666666 diventa 7.67
        risultato = risultato + "\nMedia: " + String.format("%.2f", s.calcolaMedia());
        
        return risultato;
    }
}
