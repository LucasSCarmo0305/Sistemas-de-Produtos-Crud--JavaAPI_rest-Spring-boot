package br.com.carmo.spring_boot_essentials.database.model.repository;

import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProdutoModel {

    private Integer id;
    private String nome;
    private BigDecimal preco;
    private Integer quantidade;



}
