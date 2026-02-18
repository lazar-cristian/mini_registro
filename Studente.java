public class Studente {
    // Attributi dello studente
    private String nome;
    private String cognome;
    private Voto[] voti;              // Array di voti (massimo 50 voti)
    private int numeroVoti;           // Contatore: quanti voti ha effettivamente lo studente
    
    // Costruttore: crea un nuovo studente
    public Studente(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        this.voti = new Voto[50];     // Creo un array che può contenere max 50 voti
        this.numeroVoti = 0;          // All'inizio lo studente non ha ancora voti
    }
    
    // Metodo getter: restituisce il nome
    public String getNome() {
        return nome;
    }
    
    // Metodo getter: restituisce il cognome
    public String getCognome() {
        return cognome;
    }
    
    // Metodo getter: restituisce l'array dei voti
    public Voto[] getVoti() {
        return voti;
    }
    
    // Metodo getter: restituisce quanti voti ha lo studente
    public int getNumeroVoti() {
        return numeroVoti;
    }
    
    // Metodo per aggiungere un voto allo studente
    public void aggiungiVoto(Voto v) {
        // Controllo se c'è ancora spazio nell'array
        if (numeroVoti < 50) {
            // Aggiungo il voto nella prima posizione libera
            voti[numeroVoti] = v;
            // Aumento il contatore dei voti
            numeroVoti++;
        } else {
            // L'array è pieno, non posso aggiungere altri voti
            System.out.println("Attenzione: raggiunto il numero massimo di voti!");
        }
    }
    
    // Metodo per calcolare la media dei voti
    public double calcolaMedia() {
        // Se lo studente non ha voti, la media è 0
        if (numeroVoti == 0) {
            return 0;
        }
        
        // Variabile per sommare tutti i voti
        double somma = 0;
        
        // Ciclo per sommare tutti i voti dello studente
        // Parto da 0 e arrivo a numeroVoti (escluso)
        for (int i = 0; i < numeroVoti; i++) {
            somma = somma + voti[i].getValore();
        }
        
        // Calcolo la media: somma diviso numero di voti
        double media = somma / numeroVoti;
        return media;
    }
    
    // Metodo per ottenere nome e cognome completi
    public String getNomeCompleto() {
        return nome + " " + cognome;
    }
}
