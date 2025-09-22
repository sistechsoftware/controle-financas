package br.com.uericlis.controleFinancas.repository;

import br.com.uericlis.controleFinancas.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {

}
