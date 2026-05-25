public class Controlador {
    
    private AutomataH automata;
    
    public Controlador() {
        this.automata = new AutomataH();
    }
    
    public void iniciar() {
        System.out.println("=== Simulador de Autómata de Hormigas ===\n");
        automata.iniciarExperimento();
    }
    
    public void showAutomataH() {
        iniciar();
    }
}
