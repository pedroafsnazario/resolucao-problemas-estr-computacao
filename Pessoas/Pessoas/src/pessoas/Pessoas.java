package pessoas;
import java.util.Scanner;

public class Pessoas {

    public static void main(String[] args) {
        //Declarando tipo do vetor
        int tam = 3;
        //Declarando scanner para receber dados do usuário
        Scanner scanner = new Scanner(System.in);
        //Criando o array do tipo Pessoas
        Pessoas [] pessoas = new Pessoas[tam];
        
        for(int i = 0;i <tam ; i++ ){
            pessoas[i] = new Pessoas();
            System.out.println("Insira o nome da pessoa "+(i+1)+" : ");
            pessoas[i].nome = scanner.nextLine();
             System.out.println("Insira o CPF da pessoa "+(i+1)+" : ");
            pessoas[i].CPF = scanner.next();       
            System.out.println("Insira o telefone da pessoa "+(i+1)+" : ");
            pessoas[i].Telefone = scanner.next();        
        }
        scanner.close();
        
        System.out.println("\n\n\n Informações das pessoas cadastradas");
        for(int i = 0;i <tam ; i++ ){
            pessoas[i].Impressao();
        }     
        
    }
    
    private String nome;
    private String CPF;
    private String Telefone;
    
    //Construtor com os parâmetros vazios
   public Pessoas(){
       this.nome = "";
       this.CPF = "";
       this.Telefone = "";
   } 
   //Construtor com parâmetros
   public Pessoas(String nome, String CPF, String Telefone){
       this.nome = nome;
       this.CPF = CPF;
       this.Telefone = Telefone;
   } 
   //Impressão das pessoas
   public void Impressao(){
   System.out.println("Nome: " + nome);
   System.out.println("CPF:" + CPF);
   System.out.println("Telefone" + Telefone);
   }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public String getTelefone() {
        return Telefone;
    }

    public void setTelefone(String Telefone) {
        this.Telefone = Telefone;
    }
   
    
    
    
}