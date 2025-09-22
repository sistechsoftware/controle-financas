package br.com.uericlis.controleFinancas.services;

import br.com.uericlis.controleFinancas.dto.TotalPorMesDTO;
import br.com.uericlis.controleFinancas.exception.ResourceNotFoundException;
import br.com.uericlis.controleFinancas.model.DespesaReceita;
import br.com.uericlis.controleFinancas.repository.DespesaReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class DespesaReceitaServices {

    //private final AtomicLong counter = new AtomicLong();
    //private Logger logger = Logger.getLogger(DespesaReceitaServices.class.getName());

    @Autowired
    DespesaReceitaRepository repository;

    public List<DespesaReceita> findAll() {
       return repository.findAll();
    }

    public DespesaReceita findById(Long id) {

        //logger.info("Finding one Person!");

        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Não foram encontrados dados"));

    }

    public DespesaReceita create(DespesaReceita despesaReceita) {

        //logger.info("Creating one Person!");

        return repository.save(despesaReceita);

    }

    public DespesaReceita update(DespesaReceita despesaReceita) {

        //logger.info("Updating one Person!");

        DespesaReceita entity = repository.findById(despesaReceita.getId()).orElseThrow(() -> new ResourceNotFoundException("Não foram encontrados dados"));

        entity.setDescricao(despesaReceita.getDescricao());
        entity.setDataVencimento(despesaReceita.getDataVencimento());
        entity.setDespesaFixa(despesaReceita.getDespesaFixa());
        entity.setIgnorarDespesa(despesaReceita.getIgnorarDespesa());
        entity.setIdCategoria(despesaReceita.getIdCategoria());
        entity.setIdConta(despesaReceita.getIdConta());
        entity.setPago(despesaReceita.getPago());
        entity.setQtdParcelas(despesaReceita.getQtdParcelas());
        entity.setValor(despesaReceita.getValor());
        entity.setTipo(despesaReceita.getTipo());
        entity.setPago(despesaReceita.getPago());
        entity.setParcelado(despesaReceita.getParcelado());

        return repository.save(entity);

    }

    public void delete(Long id) {
        DespesaReceita entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Não foram encontrados dados"));
        repository.delete(entity);
    }

    public List<DespesaReceita> findByDataVencimentoBetween(LocalDate  dataInicio, LocalDate dataFim) {
        return repository.findByDataVencimentoBetween(dataInicio, dataFim);
    }

    public List<DespesaReceita> findByDataVencimento(LocalDate  data) {
        return repository.findByDataVencimento(data);
    }

    public TotalPorMesDTO totalPorMes(int mes) {
        Object[] resultado = repository.totalPorMes(mes).getFirst();

//        BigDecimal receitas = resultado[0];
//        BigDecimal despesas = resultado[1];

        BigDecimal receitas = BigDecimal.valueOf( (Double) resultado[0]);
        BigDecimal despesas = BigDecimal.valueOf( (Double) resultado[1]);

        return new TotalPorMesDTO(receitas, despesas, mes);

    }

}
