package com.example.prova2.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // responsável em criar a tabela do banco
@Data // gera os getters e setters automaticamente
@NoArgsConstructor // gera o construtor vazio
@AllArgsConstructor // gera o construtor com todos os atributos
@Builder // implementa o padrão builder
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // define que o id será auto incrementado
    private Long id; // chave primária

    @Column(length = 200, nullable = false)
    private String titulo; // atributo

    @Column(nullable = false)
    private Integer duracao; // atributo

    @ManyToOne
    @JoinColumn(name = "diretor_id")
    private Diretor diretor;
}
