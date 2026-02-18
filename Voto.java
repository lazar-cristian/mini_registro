public class Voto {
    // Attributo: il valore numerico del voto
    private double valore;
    
    // Costruttore: crea un nuovo voto con un valore
    public Voto(double valore) {
        // Chiamo il metodo setValore per controllare che il voto sia valido
        setValore(valore);
    }
    
    // Metodo getter: restituisce il valore del voto
    public double getValore() {
        return valore;
    }
    
    // Metodo setter: imposta il valore del voto
    // Controlla che il voto sia tra 1 e 10
    public void setValore(double valore) {
        // Controllo se il voto è nel range valido (da 1 a 10)
        if (valore >= 1 && valore <= 10) {
            // Il voto è valido, lo salvo
            this.valore = valore;
        } else {
            // Il voto non è valido, metto 0
            this.valore = 0;
            System.out.println("Voto non valido! Deve essere tra 1 e 10.");
        }
    }
}
