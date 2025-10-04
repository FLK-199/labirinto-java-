//Gabriel Henriques Spíndola

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Stack;

public class Labirinto {
    private int lab[][];
    private int N;

    public Labirinto(String arquivo){
        if(ehLabirinto(arquivo)){
            configurarLabirinto(arquivo);
        }
    }

    private Stack<Pair> acharCaminho() {
        int mat[][] = lab;
        Stack<Pair> caminho = new Stack<>();
        Stack<Pair> p = new Stack<>();

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        Pair saida = encontrarSaida();
        caminho.add(saida);
        for(int k = 0; k < 4; k++){
            int nx = saida.getX() + dx[k];
            int ny = saida.getY() + dy[k];

            if((0 < nx && nx < N-1) && (0 < ny && ny < N-1)){
                if(mat[nx][ny] == -4){
                    caminho.add(new Pair(nx, ny));
                    p.add(new Pair(nx, ny));
                    break;
                }
            }
        } 

        while (!p.empty()) {
            Pair temp = p.pop();

            for (int k = 0; k < 4; k++) {
                int nx = temp.getX() + dx[k];
                int ny = temp.getY() + dy[k];

                 if((0 < nx && nx < N-1) && (0 < ny && ny < N-1))
                    if (mat[nx][ny] == -4) {
                        Pair par = new Pair(nx, ny);
                        mat[temp.getX()][temp.getY()] = -5;

                        p.add(par);

                        if(!caminho.contains(par))
                        caminho.add(par);
                        break;
                    }
            }
        }

        Pair entrada = encontrarEntrada();

        for (int k =0; k < 4; k++) {
            int nx = entrada.getX() + dx[k];
            int ny = entrada.getY() + dy[k];

            if((0 < nx && nx < N-1) && (0 < ny && ny < N-1)){
                if (mat[nx][ny] == -4) { 
                    caminho.add(new Pair(nx, ny)); 
                    break;
                }
            }
        }

        caminho.add(entrada);

        return caminho;
    }

    public void anotacao(){
        //imprime e cria o arquivo da figura F2a
        System.out.println("\nF2a:");

        char a[][] = new char[N][N];
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                switch (lab[i][j]) {
                    case -1:
                        System.out.printf("%2c", '#');
                        a[i][j] = '#';
                    break;
                    
                    case 0:
                        System.out.printf("%2c", ' ');
                        a[i][j] = ' ';
                    break;

                    case -2:
                        System.out.printf("%2c", '<');
                        a[i][j] = '<';
                    break;
                    
                    case -3:
                        System.out.printf("%2c", '>');
                        a[i][j] = '>';
                    break;
                }

                System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println();

        criarArquivo(a, "F2a.txt");

        //imprime e cria o arquivo da figura F2b
        System.out.println("F2b:");

        int b[][] = new int[N][N];
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                System.out.printf("%3d", lab[i][j]);

                b[i][j] = lab[i][j];
            }
            System.out.println();
        }
        System.out.println();

        criarArquivo(b, "F2b.txt");

        //anota os "passos" necessário para chegar a determinada possição do labirinto
        int dx[] = {1, -1, 0, 0}, dy[] = {0, 0, 1, -1};
        
        //criei uma classe pair para facilitar a manipulação dos dados
        ArrayDeque<Pair> fila = new ArrayDeque<>();

        Pair entrada = encontrarEntrada();
        for(int k = 0; k < 4; k++){
            int nx = entrada.getX() + dx[k];
            int ny = entrada.getY() + dy[k];

            if((0 < nx && nx < N-1) && (0 < ny && ny < N-1))
                if(lab[nx][ny] == 0){
                    fila.add(new Pair(nx, ny));
                    lab[nx][ny] = 1;
                }
        }
                
        
        //faz a anotação na matriz lab[][]
        while(!fila.isEmpty()){
            Pair p = fila.poll();

            for(int i = 0; i < 4; i++){
                int nx = p.getX() + dx[i];
                int ny = p.getY() + dy[i];
                
                if((0 < nx && nx < N-1) && (0 < ny && ny < N-1))
                    if(lab[nx][ny] == 0 || lab[nx][ny] > lab[p.getX()][p.getY()] + 1){
                        lab[nx][ny] = lab[p.getX()][p.getY()] + 1;

                        fila.add(new Pair(nx, ny));
                    }
            }
        }

        //imprime e cria o arquivo da figura F2c
        System.out.println("F2c:");

        int c[][] = new int[N][N];
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                System.out.printf("%3d", lab[i][j]);

                c[i][j] = lab[i][j];
            }
            System.out.println();
        }
        System.out.println();

        criarArquivo(c, "F2c.txt");
    }

    private void configurarLabirinto(String arquivo){
        try{
            FileReader r1 = new FileReader(arquivo);

            int leitura, i = 0, j = 0;
            char caracter_atual;

            while((leitura = r1.read()) != -1){
                caracter_atual = (char) leitura;
                
                switch (caracter_atual) {
                    case '\n':
                        N++;
                    break;
                }
            }

            lab = new int[N][N];

            FileReader r2 = new FileReader(arquivo);

            while((leitura = r2.read()) != -1){
                caracter_atual = (char) leitura;

                switch (caracter_atual) {
                    case '#':
                        lab[i][j] = -1; 
                        j++;
                    break;
                    
                    case '.':
                        lab[i][j] = 0;
                        j++;
                    break;

                    case '<':
                        lab[i][j] = -2;
                        j++;
                    break;
                    
                    case '>':
                        lab[i][j] = -3;
                        j++;
                    break;

                    case '\n':
                        i++;
                        j = 0;
                    break;
                }
            }

            r1.close();
            r2.close();
        }
        catch(IOException error){
            return;
        }
    }

    private void criarArquivo(char mat[][], String arquivo){
        try{
            FileWriter arq = new FileWriter(arquivo);

            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    arq.write(mat[i][j] + " ");
                }
                arq.write('\n');
            }

            arq.close();
        }
        catch(IOException error){
            System.out.println("erro ao criar o arquivo " + arquivo);
        }
    }

    private void criarArquivo(int mat[][], String arquivo){
        try{
            FileWriter arq = new FileWriter(arquivo);

            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    arq.write(String.format("%3d", mat[i][j]));
                }
                arq.write('\n');
            }

            arq.close();
        }
        catch(IOException error){
            System.out.println("erro ao criar o arquivo " + arquivo);
        }
    }

    private boolean ehLabirinto(String arquivo){        
        try{
            FileReader r = new FileReader(arquivo);

            int leitura, num_linhas = 0, num_colunas = 0, entrada = 0, saida = 0, x = 0, y = 0, tam = 0;
            int pos_e[] = new int[2], pos_s[] = new int[2];
            char caracter_atual;
            boolean flag = true;

            while((leitura = r.read()) != -1) {
                caracter_atual = (char) leitura;

                if(caracter_atual == '\n'){ 
                    num_linhas++;
                    x++;
                    y = -1;
                    flag = false;
                    tam = num_colunas-1;
                }
                else if(caracter_atual == '<'){
                    pos_e[0] = x;
                    pos_e[1] = y;
                    entrada++;
                }
                else if(caracter_atual == '>'){
                    pos_s[0] = x;
                    pos_s[1] = y;
                    saida++;
                }
                //verifica se não há algum carácter que difere dos padrões do labirinto
                else if(caracter_atual != '.' && caracter_atual != '#'){
                    r.close();
                    return false;
                }

                if(flag)
                    num_colunas++;
                y++;
            }
            //verifica se não há mais de uma entrada ou saída e se o labirinto é de tamanho NxN
            if(num_linhas != num_colunas || entrada != 1 || saida != 1){
                r.close();    
                return false;
            }
            //verifica se a entrada não está em um dos cantos
            if((pos_e[0] == 0 && pos_e[1] == 0) || (pos_e[0] == 0 && pos_e[1] == tam) 
            || (pos_e[0] == tam && pos_e[1] == 0) || (pos_e[0] == tam && pos_e[1] == tam)){
                r.close();    
                return false;
            }
            //verifica se a saida não está em um dos cantos
            if((pos_s[0] == 0 && pos_s[1] == 0) || (pos_s[0] == 0 && pos_s[1] == tam) 
            || (pos_s[0] == tam && pos_s[1] == 0) || (pos_s[0] == tam && pos_s[1] == tam)){
                r.close();    
                return false;
            }
            //verifica se a saída e a entrada não estão na mesma parede
            if((pos_e[0] == 0 && pos_s[0] == 0) || (pos_e[1] == 0 && pos_s[1] == 0)
            || (pos_e[0] == tam && pos_s[0] == tam) || (pos_e[1] == tam && pos_s[1] == tam)){
                r.close();    
                return false;
            }

            r.close();
            return true;
        }
        catch(IOException error){
            return false;
        }
    }

    private Pair encontrarEntrada() {
        for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (lab[i][j] == -2) { 
                        return new Pair(i, j);
                    }
                }
            }
        return null;
    }

    private Pair encontrarSaida() {
        for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (lab[i][j] == -3) { 
                        return new Pair(i, j);
                    }
                }
            }
        return null;
    }

    public void extracao(){
        if(!valido()){
            Cor.mudarCor(Cor.RED);
            System.out.println("nao há caminho válido!\n");
            Cor.mudarCor(Cor.RESET);

            return;
        }

        //anota os "passos" necessário para chegar a determinada possição do labirinto
        int dx[] = {1, -1, 0, 0}, dy[] = {0, 0, 1, -1};
        
        //criei uma classe Pair para facilitar a manipulação dos dados
        Stack<Pair> pilha = new Stack<>();

        Pair saida = encontrarSaida();
        for(int k = 0; k < 4; k++){
            int nx = saida.getX() + dx[k];
            int ny = saida.getY() + dy[k];

            if((0 < nx && nx < N-1) && (0 < ny && ny < N-1)){
                if(lab[nx][ny] != -1){
                    pilha.add(new Pair(nx, ny));
                    break;
                }
            }
        }      

        while(!pilha.isEmpty()){
            Pair p = pilha.pop();

            for(int i = 0; i < 4; i++){
                int nx = p.getX() + dx[i];
                int ny = p.getY() + dy[i];
                
                if((0 < nx && nx < N-1) && (0 < ny && ny < N-1))
                    if(lab[nx][ny] == lab[p.getX()][p.getY()] - 1){
                        lab[p.getX()][p.getY()] = -4;

                        pilha.add(new Pair(nx, ny));
                        break;
                    }
            }
        }

        Pair entrada = encontrarEntrada();
        for (int k = 0; k < 4; k++) {
            int nx = entrada.getX() + dx[k];
            int ny = entrada.getY() + dy[k];

            if (nx >= 0 && nx < N && ny >= 0 && ny < N) {
                if (lab[nx][ny] == 1) { 
                    lab[nx][ny] = -4;
                    pilha.add(new Pair(nx, ny)); 
                    break;
                }
            }
        }

        //imprime e cria o arquivo da figura F3b
        System.out.println("F3b:");

        int b[][] = new int[N][N];
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                System.out.printf("%3d", lab[i][j]);

                b[i][j] = lab[i][j];
            }
            System.out.println();
        }
        System.out.println();

        criarArquivo(b, "F3b.txt");

        //imprime a figura F3c
        System.out.println("F3c:");

        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){

                switch (lab[i][j]) {
                    case -1:
                        Cor.mudarCor(Cor.BLACK);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    case -2:
                        Cor.mudarCor(Cor.GREEN);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;
                    
                    case -3:
                        Cor.mudarCor(Cor.RED);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    case -4: 
                        Cor.mudarCor(Cor.RED);
                        System.out.print(" X");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    default:
                        System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public void exibirLabirinto(){
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                switch (lab[i][j]) {
                    case -1:
                        Cor.mudarCor(Cor.BLACK);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    case -2:
                        Cor.mudarCor(Cor.GREEN);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;
                    
                    case -3:
                        Cor.mudarCor(Cor.RED);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;
            
                    case -6:
                        Cor.mudarCor(Cor.YELLOW);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    default: 
                           System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public void exibirLabirintoComCaminho(){
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                switch (lab[i][j]) {
                    case -1:
                        Cor.mudarCor(Cor.BLACK);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    case -2:
                        Cor.mudarCor(Cor.GREEN);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;
                    
                    case -3:
                        Cor.mudarCor(Cor.RED);
                        System.out.print("██");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    case -4: 
                        Cor.mudarCor(Cor.RED);
                        System.out.print(" X");
                        Cor.mudarCor(Cor.RESET);
                    break;

                    default:
                        System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public void simular() {
        if(valido()){
            System.out.println("INICIANDO SIMULACAO");
            Utilitaria.esperar(2000);
            Tela.limpar();
    
            anotacao();
            extracao();
            Tela.limpar();
    
            exibirLabirinto();
            Utilitaria.esperar(1000);
            Tela.limpar();
    
            Stack<Pair> caminho = acharCaminho();
    
            while (!caminho.empty()) {
                Pair p = caminho.pop();
                lab[p.getX()][p.getY()] = -6;
    
                exibirLabirinto();
                Utilitaria.esperar(200);
                Tela.limpar();
            }
        }
    }

    private boolean valido() {
        boolean[][] visitado = new boolean[N][N];
        int[] dx = {1, -1, 0, 0}, dy = {0, 0, 1, -1};

        Pair entrada = encontrarEntrada();
        if (entrada == null) return false;

        ArrayDeque<Pair> fila = new ArrayDeque<>();

        // Pode começar diretamente da entrada
        fila.add(entrada);
        visitado[entrada.getX()][entrada.getY()] = true;

        while (!fila.isEmpty()) {
            Pair p = fila.poll();

            for (int i = 0; i < 4; i++) {
                int nx = p.getX() + dx[i];
                int ny = p.getY() + dy[i];

                if ((0 <= nx && nx < N) && (0 <= ny && ny < N)) {
                    if (lab[nx][ny] == -3) {
                        return true;
                    }

                    if (lab[nx][ny] != -1 && !visitado[nx][ny]) {
                        fila.add(new Pair(nx, ny));
                        visitado[nx][ny] = true;
                    }
                }
            }
        }

        return false;
    }
}