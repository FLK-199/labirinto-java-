//Gabriel Henriques Spíndola

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Etapa_1 {
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);
        
        int N, P;

        System.out.print("Informe o tamanho do labirinto: ");
        N = teclado.nextInt();
        
        while(true){
            if(7 <= N && N <= 100){
                break;
            } 
            else{
                System.out.print("tamanho invalido, informe outro: ");
                N = teclado.nextInt();
            }
        }

        System.out.println();
        
        System.out.print("Informe a porcentagem de paredes a serem geradas: ");
        P = teclado.nextInt();
        
        while(true){
            if(10 <= P && P <= 80){
                break;
            } 
            else{
                System.out.print("porcentagem de paredes invalida, informe outra: ");
                P = teclado.nextInt();
            }
        }

        gerarArquivo(N, P);
        
        teclado.close();
    }

    public static void gerarArquivo(int n, int p){
        try{
            FileWriter arq = new FileWriter("lab.txt");
            
            char mat[][] = new char[n][n];
          
            //cria o labirinto
            for(int  i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    //cria a parede do labirinto
                    if(i == 0 || i == n-1 || j == 0 || j == n-1)
                        mat[i][j] = '#';

                    //cria o interior do labirinto 
                    else{
                        int r = ((int) (Math.random()*100) + 1);
                
                        if(r <= p)
                            mat[i][j] = '#';
                        else 
                            mat[i][j] = '.';
                    }
                }
            }

            //gera a entrada e a saída do labirinto
            int e = 0, s = 0;

            while(e == s){
                e = ((int) (Math.random()*4) + 1);
                s = ((int) (Math.random()*4) + 1);
            }

            int entrada[] = posicao(e, n), saida[] = posicao(s, n); 

            mat[entrada[0]][entrada[1]] = '<';
            mat[saida[0]][saida[1]] = '>';

            //transcreve o labirinto para o arquivo "lab.txt"
            for(int  i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    arq.write(mat[i][j]);
                } 
                arq.write('\n');
            }
            
            arq.close();
        }
        catch(IOException error){
            System.out.println("Erro na abertura do arquivo");
        }
    }

    public static int[] posicao(int x, int tam){
        int pair[] = new int[2];

        switch (x) {
            case 1:
                pair[0] = 0;
                pair[1] = ((int) (Math.random()*(tam-2)) + 1);
            break;

            case 2:
                pair[0] = ((int) (Math.random()*(tam-2)) + 1);
                pair[1] = 0;
            break;

            case 3:
                pair[0] = tam-1;
                pair[1] = ((int) (Math.random()*(tam-2)) + 1);
            break;

            case 4:
                pair[0] = ((int) (Math.random()*(tam-2)) + 1);
                pair[1] = tam-1;
            break;
        }

        return pair;
    }
}