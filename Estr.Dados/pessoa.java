import java.util.Scanner;

public class pessoa {
  public static void main(String[] args) {
        //Declarando tipo do vetor
        int tam = 3;
        //Declarando scanner para receber dados do usuário
        Scanner scanner = new Scanner(System.in);
        //Criando o array do tipo Pessoas
        pessoa [] pessoa = new pessoa[tam];
        
        for(int i = 0;i <tam ; i++ ){
            pessoa[i] = new pessoa();
            System.out.println("Insira o nome da pessoa "+(i+1)+" : ");
            pessoa[i].nome = scanner.nextLine();
             System.out.println("Insira o CPF da pessoa "+(i+1)+" : ");
            pessoa[i].cpf = scanner.next();       
            System.out.println("Insira o telefone da pessoa "+(i+1)+" : ");
            pessoa[i].telefone = scanner.next();        
        }
        scanner.close();
        
        System.out.println("\n\n\n Informações das pessoa cadastradas");
        for(int i = 0;i <tam ; i++ ){
            pessoa[i].Impressao();
        }     
        
    }

    private String nome;
    private String cpf;
    private String telefone;



    //Construtor Vazio
    public pessoa(){
        this.nome = "";
        this.cpf = "";
        this.telefone = "";
    }
 
    //Construtor com parametros
    public pessoa(String nome, String cpf, String telefone){
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public void Impressao(){
        System.out.println("Nome: " + nome);
        System.out.println("CPF:" + cpf);
        System.out.println("Telefone" + telefone);
    }

    //Getters e Setters
    public String getCpf() {
        return cpf;
    }

    public void setCPF(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

}
