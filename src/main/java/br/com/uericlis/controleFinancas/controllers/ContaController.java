package br.com.uericlis.controleFinancas.controllers;

import br.com.uericlis.controleFinancas.model.Conta;
import br.com.uericlis.controleFinancas.services.ContaServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/conta")
public class ContaController {

    @Autowired
    private ContaServices contaServices;

    @GetMapping(value = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE)
    public Conta findById(@PathVariable("id") Long id) {
        return contaServices.findById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public Conta create(@RequestBody Conta conta) {
        return contaServices.create(conta);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public Conta update(@RequestBody Conta conta) {
        return contaServices.update(conta);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Conta> findAll() {
        return contaServices.findAll();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        contaServices.delete(id);
        return ResponseEntity.noContent().build();
    }

}
