package br.com.uericlis.controleFinancas.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "conta")
public class Conta implements Serializable {

    private static final long serialVersionID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nmConta;

    @Column(nullable = false, length = 100)
    private String descricao;

    @Column(nullable = false)
    private TipoConta tpConta;

    public Conta() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNmConta() {
        return nmConta;
    }

    public void setNmConta(String nmConta) {
        this.nmConta = nmConta;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public TipoConta getTpConta() {
        return tpConta;
    }

    public void setTpConta(TipoConta tpConta) {
        this.tpConta = tpConta;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Conta conta)) return false;
        return Objects.equals(getId(), conta.getId()) && Objects.equals(getNmConta(), conta.getNmConta()) && Objects.equals(getDescricao(), conta.getDescricao()) && getTpConta() == conta.getTpConta();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNmConta(), getDescricao(), getTpConta());
    }
}
