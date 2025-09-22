package br.com.uericlis.controleFinancas.repository;

import br.com.uericlis.controleFinancas.model.DespesaReceita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface DespesaReceitaRepository extends JpaRepository<DespesaReceita, Long> {

    List<DespesaReceita> findByDataVencimentoBetween(LocalDate dataInicio, LocalDate  dataFim);

    List<DespesaReceita> findByDataVencimento(LocalDate data);

//    @Query("SELECT " +
//           "       COALESCE(SUM(valor), 0) AS total_mes " +
//           "FROM DespesaReceita " +
//           "WHERE tipo = :tipo AND MONTH(dataVencimento) = :mes ")
    @Query("SELECT " +
            "       COALESCE(SUM(CASE WHEN tipo = 'R' THEN valor END), 0) AS totalReceitas, " +
            "       COALESCE(SUM(CASE WHEN tipo = 'D' THEN valor END), 0) AS totalDespesas " +
            "FROM DespesaReceita " +
            "WHERE MONTH(dataVencimento) = :mes ")
    List<Object[]> totalPorMes(@Param("mes") int mes);

}
