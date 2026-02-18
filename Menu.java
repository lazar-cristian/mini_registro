import javax.swing.JOptionPane;

public class Menu {
    // Attributo: il registro che questo menu deve gestire
    private Registro registro;
    
    // Costruttore: salva il riferimento al registro
    public Menu(Registro registro) {
        this.registro = registro;
    }
    
    // Metodo principale: avvia il menu e gestisce le scelte dell'utente
    public void avvia() {
        // Variabile per controllare se continuare a mostrare il menu
        boolean continua = true;
        
        // Ciclo principale: continua finché l'utente non sceglie "Esci"
        while (continua) {
            // JOptionPane.showInputDialog mostra una finestra con un campo di input
            // L'utente può scrivere la sua scelta
            String scelta = JOptionPane.showInputDialog(
                "=== REGISTRO VOTI - " + registro.getMateria() + " ===\n\n" +
                "1. Aggiungi studente\n" +
                "2. Visualizza elenco studenti\n" +
                "3. Assegna voto a studente\n" +
                "4. Visualizza voti di uno studente\n" +
                "5. Calcola media di uno studente\n" +
                "6. Esci\n\n" +
                "Scegli un'opzione:"
            );
            
            // Se l'utente chiude la finestra (scelta = null), esco
            if (scelta == null) {
                continua = false;
                continue;  // Torno all'inizio del while (che però finirà)
            }
            
            // Switch per gestire la scelta dell'utente
            // Confronto la stringa scelta con i vari casi
            switch (scelta) {
                case "1":
                    // L'utente ha scelto di aggiungere uno studente
                    aggiungiStudente();
                    break;
                case "2":
                    // L'utente ha scelto di visualizzare gli studenti
                    visualizzaStudenti();
                    break;
                case "3":
                    // L'utente ha scelto di assegnare un voto
                    assegnaVoto();
                    break;
                case "4":
                    // L'utente ha scelto di visualizzare i voti
                    visualizzaVotiStudente();
                    break;
                case "5":
                    // L'utente ha scelto di calcolare la media
                    calcolaMedia();
                    break;
                case "6":
                    // L'utente ha scelto di uscire
                    continua = false;  // Imposto continua a false per uscire dal ciclo
                    JOptionPane.showMessageDialog(null, "Arrivederci!");
                    break;
                default:
                    // L'utente ha inserito un'opzione non valida
                    JOptionPane.showMessageDialog(null, "Opzione non valida! Riprova.");
            }
        }
    }
    
    // Metodo privato per aggiungere uno studente
    private void aggiungiStudente() {
        // Chiedo il nome
        String nome = JOptionPane.showInputDialog("Inserisci il nome:");
        
        // Controllo se l'utente ha cliccato "Annulla"
        if (nome == null) {
            return;  // Esco dal metodo
        }
        
        // Controllo se il nome è vuoto (stringa con lunghezza 0)
        if (nome.equals("")) {
            JOptionPane.showMessageDialog(null, "Nome non valido!");
            return;
        }
        
        // Chiedo il cognome
        String cognome = JOptionPane.showInputDialog("Inserisci il cognome:");
        
        // Controllo se l'utente ha cliccato "Annulla"
        if (cognome == null) {
            return;
        }
        
        // Controllo se il cognome è vuoto
        if (cognome.equals("")) {
            JOptionPane.showMessageDialog(null, "Cognome non valido!");
            return;
        }
        
        // Creo un nuovo oggetto Studente
        Studente s = new Studente(nome, cognome);
        
        // Aggiungo lo studente al registro
        registro.aggiungiStudente(s);
        
        // Mostro un messaggio di conferma
        JOptionPane.showMessageDialog(null, 
            "Studente " + s.getNomeCompleto() + " aggiunto con successo!");
    }
    
    // Metodo privato per visualizzare l'elenco degli studenti
    private void visualizzaStudenti() {
        // Chiedo al registro di darmi l'elenco degli studenti
        String elenco = registro.visualizzaStudenti();
        
        // Mostro l'elenco in una finestra di dialogo
        JOptionPane.showMessageDialog(null, elenco);
    }
    
    // Metodo privato per assegnare un voto a uno studente
    private void assegnaVoto() {
        // Chiedo nome dello studente
        String nome = JOptionPane.showInputDialog("Inserisci il nome dello studente:");
        
        // Se l'utente annulla, esco
        if (nome == null) {
            return;
        }
        
        // Se il nome è vuoto, esco
        if (nome.equals("")) {
            return;
        }
        
        // Chiedo cognome dello studente
        String cognome = JOptionPane.showInputDialog("Inserisci il cognome dello studente:");
        
        // Se l'utente annulla, esco
        if (cognome == null) {
            return;
        }
        
        // Se il cognome è vuoto, esco
        if (cognome.equals("")) {
            return;
        }
        
        // Cerco lo studente nel registro
        Studente s = registro.cercaStudente(nome, cognome);
        if (s == null) {
            // Se non ho trovato lo studente, mostro un errore
            JOptionPane.showMessageDialog(null, "Studente non trovato!");
            return;
        }
        
        // Variabile per controllare se il voto inserito è valido
        boolean votoValido = false;
        
        // Ciclo che continua finché l'utente non inserisce un voto valido
        while (votoValido == false) {
            // Chiedo il voto
            String votoStr = JOptionPane.showInputDialog(
                "Inserisci il voto (da 1 a 10):");
            
            // Se l'utente annulla, esco
            if (votoStr == null) {
                return;
            }
            
            // Try-catch: serve per gestire errori
            // In questo caso, se l'utente scrive "abc" invece di un numero
            try {
                // Converto la stringa in un numero double
                // Double.parseDouble può lanciare un errore se la stringa non è un numero
                double voto = Double.parseDouble(votoStr);
                
                // Controllo se il voto è nel range valido
                if (voto >= 1 && voto <= 10) {
                    // Il voto è valido, lo assegno allo studente
                    registro.assegnaVoto(nome, cognome, voto);
                    JOptionPane.showMessageDialog(null, 
                        "Voto aggiunto a " + s.getNomeCompleto() + "!");
                    votoValido = true;  // Imposto a true per uscire dal ciclo
                } else {
                    // Il voto non è tra 1 e 10
                    JOptionPane.showMessageDialog(null, 
                        "Il voto deve essere tra 1 e 10!");
                }
            } catch (NumberFormatException e) {
                // Questo blocco viene eseguito se parseDouble lancia un errore
                // Significa che l'utente ha inserito qualcosa che non è un numero
                JOptionPane.showMessageDialog(null, 
                    "Inserisci un numero valido!");
            }
        }
    }
    
    // Metodo privato per visualizzare i voti di uno studente
    private void visualizzaVotiStudente() {
        // Chiedo nome
        String nome = JOptionPane.showInputDialog("Inserisci il nome dello studente:");
        
        // Se l'utente annulla, esco
        if (nome == null) {
            return;
        }
        
        // Se il nome è vuoto, esco
        if (nome.equals("")) {
            return;
        }
        
        // Chiedo cognome
        String cognome = JOptionPane.showInputDialog("Inserisci il cognome dello studente:");
        
        // Se l'utente annulla, esco
        if (cognome == null) {
            return;
        }
        
        // Se il cognome è vuoto, esco
        if (cognome.equals("")) {
            return;
        }
        
        // Chiedo al registro di darmi i voti dello studente
        String voti = registro.visualizzaVoti(nome, cognome);
        
        // Mostro i voti in una finestra
        JOptionPane.showMessageDialog(null, voti);
    }
    
    // Metodo privato per calcolare e mostrare la media di uno studente
    private void calcolaMedia() {
        // Chiedo nome
        String nome = JOptionPane.showInputDialog("Inserisci il nome dello studente:");
        
        // Se l'utente annulla, esco
        if (nome == null) {
            return;
        }
        
        // Se il nome è vuoto, esco
        if (nome.equals("")) {
            return;
        }
        
        // Chiedo cognome
        String cognome = JOptionPane.showInputDialog("Inserisci il cognome dello studente:");
        
        // Se l'utente annulla, esco
        if (cognome == null) {
            return;
        }
        
        // Se il cognome è vuoto, esco
        if (cognome.equals("")) {
            return;
        }
        
        // Cerco lo studente
        Studente s = registro.cercaStudente(nome, cognome);
        if (s == null) {
            JOptionPane.showMessageDialog(null, "Studente non trovato!");
            return;
        }
        
        // Controllo se lo studente ha voti
        if (s.getNumeroVoti() == 0) {
            JOptionPane.showMessageDialog(null, 
                s.getNomeCompleto() + " non ha ancora voti!");
        } else {
            // Calcolo la media
            double media = s.calcolaMedia();
            
            // Mostro la media con 2 decimali
            JOptionPane.showMessageDialog(null, 
                "Media di " + s.getNomeCompleto() + ": " + 
                String.format("%.2f", media));
        }
    }
}
