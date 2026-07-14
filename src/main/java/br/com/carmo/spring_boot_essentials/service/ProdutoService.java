package br.com.carmo.spring_boot_essentials.service;

import br.com.carmo.spring_boot_essentials.database.model.repository.ProdutoModel;
import br.com.carmo.spring_boot_essentials.dto.ProdutoDto;
import br.com.carmo.spring_boot_essentials.exception.NotFoundExcption;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {


    private static final List<ProdutoModel> PRODUTOS = new ArrayList<>();

         static {
            PRODUTOS.add(ProdutoModel.builder()
                    .id(1)
                    .nome("Notebook")
                    .preco(new BigDecimal(5000))
                    .quantidade(10)
                    .build());

            PRODUTOS.add(ProdutoModel.builder()
                    .id(2)
                    .nome("Iphone")
                    .preco(new BigDecimal(7000))
                    .quantidade(10)
                    .build());

            PRODUTOS.add(ProdutoModel.builder()
                    .id(3)
                    .nome("Mouse")
                    .preco(new BigDecimal(500))
                    .quantidade(10)
                    .build());

    }


    public List<ProdutoModel> findAll() {
        return new ArrayList<>(PRODUTOS) ;
    }

    // Adicione este método dentro do seu ProdutoService:
    public ProdutoModel findById(Integer id) throws NotFoundExcption {
        return PRODUTOS.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundExcption("Produto nao encontrado"));
    }

    public ProdutoModel createProduct(ProdutoDto produtoDto){

        Integer indentificador = PRODUTOS.stream()
                .mapToInt(ProdutoModel::getId)
                .max()
                .orElse(0) + 1;

        ProdutoModel novoProduto = ProdutoModel.builder()
                .id(indentificador)
                .nome(produtoDto.getNome())
                .preco(produtoDto.getPreco())
                .quantidade(produtoDto.getQuantidade())
                .build();

         PRODUTOS.add(novoProduto);
         return novoProduto;
    }


    public ProdutoModel atualizarProduto(ProdutoDto produtoDto, Integer id) throws NotFoundExcption {

             ProdutoModel produto = PRODUTOS.stream()
                     .filter(p -> p.getId().equals(id))
                     .findFirst()
                     .orElseThrow(() -> new NotFoundExcption("Produto nao encontrado"));



             produto.setNome(produtoDto.getNome());
             produto.setPreco(produtoDto.getPreco());
             produto.setQuantidade(produtoDto.getQuantidade());
             return produto;
    }

    public void removerProduto(Integer id){
             PRODUTOS.removeIf(p -> p.getId().equals(id));
    }


}

