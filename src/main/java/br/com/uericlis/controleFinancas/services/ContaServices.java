package br.com.uericlis.controleFinancas.services;

import br.com.uericlis.controleFinancas.exception.ResourceNotFoundException;
import br.com.uericlis.controleFinancas.model.Conta;
import br.com.uericlis.controleFinancas.repository.ContaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContaServices {

    @Autowired
    ContaRepository repository;

    public List<Conta> findAll() {
       return repository.findAll();
    }

    public Conta findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Não foram encontrados dados"));
    }

    public Conta create(Conta conta) {
        return repository.save(conta);
    }

    public Conta update(Conta conta) {

        Conta entity = repository.findById(conta.getId()).orElseThrow(() -> new ResourceNotFoundException("Não foram encontrados dados"));

        entity.setId(conta.getId());
        entity.setDescricao(conta.getDescricao());
        entity.setNmConta(conta.getNmConta());
        entity.setTpConta(conta.getTpConta());

        return repository.save(entity);

    }

    public void delete(Long id) {
        Conta entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Não foram encontrados dados"));
        repository.delete(entity);
    }
}
