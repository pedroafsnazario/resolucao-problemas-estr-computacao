class Pilha {
    private int capacidade;
    private int topo;
    private int[] dados;
    
    public Pilha(int capacidade){
    this.capacidade = capacidade;
    this.topo = 0;
    this.dados = new int[capacidade];
    }
    
    void insere(int valor){
    if(!this.cheia()) this.dados[this.topo++] = valor;
    else System.out.println("Erro ao inserir: Pilha cheia!");
    }
    
    int remove() {
    if (this.vazia()) return -1;
    return this.dados[--this.topo];
    }
    
    boolean vazia(){
    return this.topo == 0;
    }
    
    boolean cheia(){
    return this.topo == this.capacidade;
    }
    
    void imprime(){
    System.out.println("Pilha: ");
    for(int i = 0; i < this.topo; i++){
    System.out.println(i + ": " + this.dados[this.capacidade - 1 - i]);
    }
    }
    }