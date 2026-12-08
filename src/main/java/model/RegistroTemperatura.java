package model;

import java.time.LocalDateTime;

public class RegistroTemperatura
{
    private int id;
    private int colmeiaId;
    private double temperatura;
    private double umidade;
    private String responsavel;
    private LocalDateTime dataHora;
    private String observacao;

    public RegistroTemperatura() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getColmeiaId() { return colmeiaId; }
    public void setColmeiaId(int colmeiaId) { this.colmeiaId = colmeiaId; }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    public double getUmidade() { return umidade; }
    public void setUmidade(double umidade) { this.umidade = umidade; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}