package security.demo.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProdutoRequestDTO(
    @NotBlank
    String nome,
    @NotBlank
    String descriçao,
    @NotNull
    Double Preco
){
}

