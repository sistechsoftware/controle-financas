package br.com.uericlis.controleFinancas.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "despesaReceita")
public class DespesaReceita implements Serializable {

    private static final long serialVersionID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private Double valor;

    @Column(nullable = false, length = 100)
    private String descricao;

    @Column(nullable = false)
    private Boolean parcelado;

    @Column(nullable = false)
    private Integer qtdParcelas;

    @Column(nullable = false)
    private Boolean pago;

    @Column(nullable = false)
    private Boolean ignorarDespesa;

    @Column(nullable = false)
    private Long idCategoria;

    @Column(nullable = false)
    private Long idConta;

    @Column(nullable = false)
    private LocalDate dataVencimento;

    @Column(nullable = false)
    private Boolean despesaFixa;

    public DespesaReceita() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getParcelado() {
        return parcelado;
    }

    public void setParcelado(Boolean parcelado) {
        this.parcelado = parcelado;
    }

    public Boolean getPago() {
        return pago;
    }

    public void setPago(Boolean pago) {
        this.pago = pago;
    }

    public Boolean getIgnorarDespesa() {
        return ignorarDespesa;
    }

    public void setIgnorarDespesa(Boolean ignorarDespesa) {
        this.ignorarDespesa = ignorarDespesa;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Long getIdConta() {
        return idConta;
    }

    public void setIdConta(Long idConta) {
        this.idConta = idConta;
    }

    public LocalDate  getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate  dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getQtdParcelas() {
        return qtdParcelas;
    }

    public void setQtdParcelas(Integer qtdParcelas) {
        this.qtdParcelas = qtdParcelas;
    }

    public Boolean getDespesaFixa() {
        return despesaFixa;
    }

    public void setDespesaFixa(Boolean despesaFixa) {
        this.despesaFixa = despesaFixa;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof DespesaReceita despesaReceita)) return false;
        return Objects.equals(getId(), despesaReceita.getId()) && Objects.equals(getValor(), despesaReceita.getValor()) && Objects.equals(getDescricao(), despesaReceita.getDescricao()) && Objects.equals(getParcelado(), despesaReceita.getParcelado()) && Objects.equals(getPago(), despesaReceita.getPago()) && Objects.equals(getIgnorarDespesa(), despesaReceita.getIgnorarDespesa()) && Objects.equals(getIdCategoria(), despesaReceita.getIdCategoria()) && Objects.equals(getIdConta(), despesaReceita.getIdConta()) && Objects.equals(getDataVencimento(), despesaReceita.getDataVencimento());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getValor(), getDescricao(), getParcelado(), getPago(), getIgnorarDespesa(), getIdCategoria(), getIdConta(), getDataVencimento());
    }
}
