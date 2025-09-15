public class Principal {
public static void main(String[] args) {

        //Instanciando um Novo Produto.
        Produto laptop = new Produto("Laptop Gamer", "LAP-1337", 50);

        //Verificando o Estoque.
        laptop.verEstoque();
        
        //Adicionado 25 Produtos ao Estoque.
        laptop.adicionarEstoque(25);
        
        //Removendo 40 Produtos do Estoque.
        laptop.removerEstoque(40);
        
        //Verificando o Estoque.
        laptop.verEstoque();
        
        //Removendo mais 50 Produtos do Estoque.
        laptop.removerEstoque(50);
        
        //Verificando o Resultado Final do Estoque.
        laptop.verEstoque();
        
    }
}