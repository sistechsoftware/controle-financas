package br.com.uericlis.controleFinancas.controllers;

import br.com.uericlis.controleFinancas.dto.TotalPorMesDTO;
import br.com.uericlis.controleFinancas.services.DespesaReceitaServices;
import br.com.uericlis.controleFinancas.model.DespesaReceita;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/despesa-receita")
public class DespesaReceitaController {

    @Autowired
    private DespesaReceitaServices despesaReceitaServices;

    @GetMapping(value = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE)
    public DespesaReceita findById(@PathVariable("id") Long id) {
        return despesaReceitaServices.findById(id);
    }

//    @RequestMapping(
//        method = RequestMethod.POST,
//        consumes = MediaType.APPLICATION_JSON_VALUE,
//        produces = MediaType.APPLICATION_JSON_VALUE)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DespesaReceita> create(@RequestBody DespesaReceita despesaReceita) {
        DespesaReceita nova = despesaReceitaServices.create(despesaReceita);
        URI location = URI.create("/despesas-receitas/" + nova.getId());
        return ResponseEntity.created(location).build();
    }

//    @RequestMapping(
//            method = RequestMethod.PUT,
//            consumes = MediaType.APPLICATION_JSON_VALUE,
//            produces = MediaType.APPLICATION_JSON_VALUE)
    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public DespesaReceita update(@RequestBody DespesaReceita despesaReceita) {
        return despesaReceitaServices.update(despesaReceita);
    }

//    @RequestMapping(
//            method = RequestMethod.GET,
//            produces = MediaType.APPLICATION_JSON_VALUE)
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<DespesaReceita> findAll() {
        return despesaReceitaServices.findAll();
    }

    @GetMapping(path = "/totaisPorMes", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TotalPorMesDTO> totalDespesasPorMes(@RequestParam Integer mes) {

        TotalPorMesDTO dto = despesaReceitaServices.totalPorMes(mes);

        return ResponseEntity.ok(dto);
    }

    @GetMapping(path = "/dataVencimentoEntre", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<DespesaReceita> findByDataVencimentoBetween(@RequestParam LocalDate dataInicio, @RequestParam LocalDate  dataFim) {
        return despesaReceitaServices.findByDataVencimentoBetween(dataInicio, dataFim);
    }

    @GetMapping(path = "/dataVencimento", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<DespesaReceita> findByDataVencimento(@RequestParam LocalDate data) {
        return despesaReceitaServices.findByDataVencimento(data);
    }

//    @RequestMapping(value = "/{id}",
//            method = RequestMethod.DELETE,
//            produces = MediaType.APPLICATION_JSON_VALUE)
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        despesaReceitaServices.delete(id);
        return ResponseEntity.noContent().build();
    }

}
