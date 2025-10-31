package security.demo.produto;

public record ProdutoResponseDTO(Long id, String nome,String descricao, Double preco) {
    public ProdutoResponseDTO(Produto produto){
        this(produto.getId(), produto.getNome(), produto.getDescricao(), produto.getPreco());
    }
}