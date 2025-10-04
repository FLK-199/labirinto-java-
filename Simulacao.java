//Gabriel Henriques Spíndola

public class Simulacao {
    public static void main(String args[]){
        Labirinto l = new Labirinto("lab.txt");
        
        l.exibirLabirinto();
        l.anotacao();
        l.extracao();
        l.simular();
    }
}
