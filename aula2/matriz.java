import java.util.Scanner;
import java.util.Random;
public class matriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int seed = 321;
        Random r = new Random();
        System.out.println("Bem-vindo ao gerador de matrizes\nInsira um valor para determinar o tamanho de sua matriz\nTENHA EM MENTE QUE A MATRIZ SERA NxN");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                matriz[i][j] = r.nextInt(seed);
            }
        }

        System.out.println("======================================");
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(matriz[i][j] + "  ");
            }
            System.out.println();
        }
        System.out.println("======================================");

        sc.close();
        //diagonal reversa -> for(i=0; i < n; i++){M[i] [N-1-i]}

        System.out.println("Calculo da Diagonal Reversa:\n");
        int[] valor = new int[n];
        int[] valor2 = new int[n];
        for(int i= 0; i < n; i++){
            valor[i] = matriz[i][n-1-i];
            System.out.println(valor[i]);
        }


        System.out.println("Calculo da Diagonal\n");
        for(int i = 0; i < n; i++){
            valor2[i] = matriz[i][i];
            System.out.println(valor2[i]);
        }
        
        //nao realizei os calculos ainda mas consegui compreender como navegar na matriz de certa forma :]!

    }
}
