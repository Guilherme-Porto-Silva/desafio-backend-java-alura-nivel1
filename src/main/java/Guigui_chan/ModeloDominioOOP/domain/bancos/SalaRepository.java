package Guigui_chan.ModeloDominioOOP.domain.bancos;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SalaRepository extends JpaRepository<Sala, Long> {

    Optional<Sala> findByNome(String nome);// para escrever o nome na interface e ver só uma sala aparecer

    List<Sala> findAllByNome(String nome);// para abrir uma barra de rolagem na interface com todas as salas com esse nome

    Optional<Sala> findByNomeAndAtivaTrue(String nome);

    List<Sala> findAllByNomeAndAtivaTrue(String nome);

    Optional<Sala> findByAtivaTrue(boolean ativa);// para pegar qualquer sala, desde que esteja ativa

    List<Sala> findAllByAtivaTrue(boolean ativa);// para ver todas as salas ativas em uma barra de rolagem da interface

    Optional<Sala> findByCapacidadeIsGreaterThan(int capacidade, int quantidadeDesejada);

    List<Sala> findAllByCapacidadeIsGreaterThan(int capacidade, int quantidadeDesejada);

    Optional<Sala> findByCapacidadeIsGreaterThanAndAtivaTrue(int capacidade, int quantidadeDesejada);

    List<Sala> findAllByCapacidadeIsGreaterThanAndAtivaTrue(int capacidade, int quantidadeDesejada);
}