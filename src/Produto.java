public class Produto {
    
    //Atributos do Produto.
    private String nome;
    private String codigo;
    private int quantidade;
    
    //Métodos do Produto.
    public Produto(String nome, String codigo, int quantidadeInicial) {
    this.nome = nome;
    this.codigo = codigo;
    this.quantidade = quantidadeInicial;
    
    }
    
    //Adicionando ao estoque
    public void adicionarEstoque(int valor) {
    quantidade += valor;
    System.out.println("Entrada de " + valor + " unidades de " + nome + ". Novo estoque: " + quantidade + ".");
    
    }
    
    //Removendo do estoque e verificaçando.
    public void removerEstoque(int valor) {
    if (valor <= quantidade) {
    quantidade -= valor;
    System.out.println("Saída de " + valor + " unidades de " + nome + ". Novo estoque: " + quantidade + ".");
    
    } else {
    System.out.println("Estoque insuficiente para remover " + valor + " unidades de " + nome + ". Estoque atual: " + quantidade + ".");
    
    }
    
    }

    //Exibindo a quantidade atual em estoque.
    public void verEstoque() {
    System.out.println("Produto: " + nome + " (Código: " + codigo + ") - Estoque: " + quantidade + " unidades.");
    
    }
}