package br.com.uericlis.controleFinancas.dto;

import java.math.BigDecimal;

public class TotalPorMesDTO {

    BigDecimal totalReceitas;
    BigDecimal totalDespesas;
    Integer mes;

    public TotalPorMesDTO(BigDecimal totalReceitas, BigDecimal totalDespesas, Integer mes) {
        this.mes = mes;
        this.totalDespesas = totalDespesas;
        this.totalReceitas = totalReceitas;
    }

    public BigDecimal getTotalReceitas() {
        return totalReceitas;
    }

    public void setTotalReceitas(BigDecimal totalReceitas) {
        this.totalReceitas = totalReceitas;
    }

    public BigDecimal getTotalDespesas() {
        return totalDespesas;
    }

    public void setTotalDespesas(BigDecimal totalDespesas) {
        this.totalDespesas = totalDespesas;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

}
