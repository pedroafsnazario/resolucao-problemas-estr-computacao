
import java.util.Scanner;

public class fila {
    private int pri, ult, tamanho, capacidade;
    private int[] dados;

    public fila(int capacidade){
        this.capacidade = capacidade;
        this.dados = new int [capacidade];
        this.pri = 0;
        this.ult = -1;
        this.tamanho = 0;
    }

    Scanner sc = new Scanner(System.in);

    boolean vazia(){
      return this.tamanho == 0;
    }

    boolean cheia(){
      return this.tamanho == this.capacidade;
    }

    public void insere() {
       System.out.println("Insira o valor que queira inserir");
       int valor = sc.nextInt();
       
       if(cheia()){
        System.out.println("Fila cheia!");
       }
       else {
        ult = (ult + 1) % capacidade;
        dados[ult] = valor;
        tamanho++;
        System.out.println("Valor inserido: " + valor);
       }
    }

    public int remove() {
        if(vazia()){
            System.err.println("A Fila está vazia!");
            return -1;
        }
        else {
            int valorRemovido = dados[pri];
            pri = (pri + 1) % capacidade;
            tamanho--;
            System.out.println("Valor removido: " + valorRemovido);
            return valorRemovido;
        }

    }

    void imprime() {
        if(vazia()) {
            System.out.println("A Fila esta vazia..");
        }
        
        System.out.print("Fila: ");
        for (int i = 0; i < tamanho; i++) {
            int index = (pri + i) % capacidade;
            System.out.print(dados[index] + " ");
        }
        System.out.println();

        System.out.println("Primeiro valor da fila: " + dados[pri]);
        System.out.println("Ultimo valor da fila " + dados[ult]);
    }

    public static void main(String[] args) {
        fila Filatest = new fila(3);

        Filatest.insere();
        Filatest.insere();
        Filatest.insere();

        Filatest.insere();//dar pitaco.


        Filatest.remove();
        Filatest.remove();
        Filatest.remove();

        Filatest.remove();//dar pitaco2.


        //so pra testar o imprimir, colocar uns valor novamente
        Filatest.insere();
        Filatest.insere();
        Filatest.insere();

        Filatest.imprime();
        


    }

}


