package com.example.prova2;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.prova2.models.Diretor;
import com.example.prova2.models.Filme;
import com.example.prova2.repository.DiretorRepository;
import com.example.prova2.repository.FilmeRepository;

@SpringBootApplication
public class Prova2Application {

	@Bean
	public CommandLineRunner init(@Autowired FilmeRepository filmeRepository,
			@Autowired DiretorRepository diretorRepository) {
		return args -> {
		
			// Inserir diretor
			Diretor diretor1 = diretorRepository.save(new Diretor(null, "Pedro", null));
			Diretor diretor2 = diretorRepository.save(new Diretor(null, "Christopher Nolan", null));

			// Lista diretores
			List<Diretor> listaDiretores = diretorRepository.findAll();
			listaDiretores.forEach(System.out::println);
			System.out.println("--Diretores que começam com P--");
			diretorRepository.findByNomeLike("P%").forEach(System.out::println);

			// Inserir filmes
			Filme filme1 = filmeRepository.save(new Filme(null, "A culpa das estrelas", 2, diretor1));
			Filme filme2 = filmeRepository.save(new Filme(null, "Interestrelar", 3, diretor2));
			Filme filme3 = filmeRepository.save(new Filme(null, "A branca de neve", 2, diretor1));
			diretor1.setFilmes(Arrays.asList(filme1));
			diretor2.setFilmes(Arrays.asList(filme2, filme3));
			diretorRepository.save(diretor1);
			diretorRepository.save(diretor2);

			// Lista filmes
			List<Filme> listaFilmes = filmeRepository.findAll();
			listaFilmes.forEach(System.out::println);
			System.out.println("Filmes que começam com A");
			filmeRepository.findByTituloLike("A%").forEach(System.out::println);
			System.out.println("--Filmes com duração maior que 2--");
			filmeRepository.findByDuracaoGreaterThan(2).forEach(System.out::println);
			System.out.println("--Filmes com duração menor ou igual a 2--");
			filmeRepository.findByDuracaoLessThanEqual(2).forEach(System.out::println);

			System.out.println("--Filmes com diretor com id 2--");
			Diretor diretor = diretorRepository.findByIdWithFilmes(2);
			diretor.getFilmes().forEach(System.out::println);
		};
	}

	public static void main(String[] args) {
		SpringApplication.run(Prova2Application.class, args);
	}

}
