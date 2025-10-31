package security.demo.produto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "product")
@Entity(name = "product")
@Getter
@Setter
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private Double preco;

    public Produto() {
        super();
    }

    public Produto(ProdutoRequestDTO body) {
        this.nome = body.nome();
        this.descricao = body.descriçao();
        this.preco = body.Preco();
    }
}
