package security.demo.controller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import security.demo.produto.Produto;
import security.demo.produto.ProdutoRequestDTO;
import security.demo.produto.ProdutoResponseDTO;
import security.demo.repository.ProdutoRepository;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    ProdutoRepository produtoRepository;

    @PostMapping
    public ResponseEntity addProduto(@RequestBody @Valid ProdutoRequestDTO body) {
        Produto produto = new Produto(body);

        this.produtoRepository.save(produto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @RequestMapping("/lista")
    public ResponseEntity findAll() {
        List<ProdutoResponseDTO> produtoList = this.produtoRepository.findAll().stream()
                .map(ProdutoResponseDTO::new)
                .toList();
        return ResponseEntity.ok(produtoList);
    }
}
