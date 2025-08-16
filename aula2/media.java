import java.util.Scanner;

public class media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bem vindo a AritModa :]\n");
        System.out.println("Vamos começar pela criação da Array\nprimeiramente me diga, qual o tamanho da array?");
        int n = sc.nextInt();

        int[] array = new int[n];

        for(int i = 0; i < n; i++){
            System.out.println("Agora preencha o valor " + (i + 1) + " :");
            array[i] = sc.nextInt(); 
        }
        
        
        double mediaArit = aritmetico(array, n);
        System.out.println("Média aritmética: " + mediaArit);

        
        String resultadoModa = moda(array, n);
        System.out.println("Moda: " + resultadoModa);

        sc.close();

    }

    public static double aritmetico(int[] array, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            soma += array[i];
        }
        return (double) soma / n;
    }


    public static String moda(int[] array, int n) {
        int moda = array[0];
        int maxContagem = 0;
        int contagem;

        boolean maisDeUmaModa = false;

        for (int i = 0; i < n; i++) {
            contagem = 0;
            for (int j = 0; j < n; j++) {
                if (array[j] == array[i]) {
                    contagem++;
                }
            }

            if (contagem > maxContagem) {
                moda = array[i];
                maxContagem = contagem;
                maisDeUmaModa = false; 
            } else if (contagem == maxContagem && array[i] != moda) {
                maisDeUmaModa = true;
            }
        }

        if (maxContagem == 1) {
            return "Array não tem moda";
        } else if (maisDeUmaModa) {
            return "array tem mais de uma moda";
        } else {
            return "Tem uma moda que é: " + String.valueOf(moda);
        }
    
    }



}
