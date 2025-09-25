package com.example.prova2.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor // gera o construtor vazio
@AllArgsConstructor // gera o construtor com todos os atributos
@Builder // implementa o padrão builder
public class Diretor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200, nullable = false)
    private String nome;

    @OneToMany(mappedBy = "diretor") // tipo de relacionamento que mapeia o atributo da chave estrangeira
    @ToString.Exclude
    private List<Filme> filmes; // nesse tipo de relacionamento é onde eu crio a lista

}
