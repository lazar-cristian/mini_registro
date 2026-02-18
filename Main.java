public class Main {
    // Metodo main: punto di partenza del programma
    // Quando esegui il programma, parte da qui
    public static void main(String[] args) {
        
        // 1. Creo un nuovo registro per la materia "Matematica"
        Registro registro = new Registro("Matematica");
        
        // 2. Creo il menu e gli passo il registro
        Menu menu = new Menu(registro);
        
        // 3. Avvio il menu
        // Da qui in poi l'utente potrà usare il programma
        menu.avvia();
    }
}
