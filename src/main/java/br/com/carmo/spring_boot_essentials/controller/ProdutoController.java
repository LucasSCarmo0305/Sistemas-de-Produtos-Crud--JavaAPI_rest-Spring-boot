package br.com.carmo.spring_boot_essentials.controller;

import br.com.carmo.spring_boot_essentials.database.model.repository.ProdutoModel;
import br.com.carmo.spring_boot_essentials.dto.ProdutoDto;
import br.com.carmo.spring_boot_essentials.exception.NotFoundExcption;
import br.com.carmo.spring_boot_essentials.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProdutoController {

    private final ProdutoService produtoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutoModel> findAll() {
        return produtoService.findAll();

        }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoModel createdProduct(@RequestBody ProdutoDto produtoDto){
        return produtoService.createProduct(produtoDto);

    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoModel updateProduct(@PathVariable Integer id,
                                      @RequestBody ProdutoDto produtoDto) throws NotFoundExcption {
        return produtoService.atualizarProduto(produtoDto, id);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Integer id){
        produtoService.removerProduto(id);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutoModel findById(@PathVariable Integer id) throws NotFoundExcption {
        return produtoService.findById(id);
    }

}
