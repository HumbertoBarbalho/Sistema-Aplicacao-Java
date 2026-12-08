package model;

public class Colmeia
{
    private int id;
    private String identificacao;
    private String especieAbelha;
    private String status;

    public Colmeia() {}

    public Colmeia(String identificacao, String especieAbelha, String status)
    {
        this.identificacao = identificacao;
        this.especieAbelha = especieAbelha;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIdentificacao() { return identificacao; }
    public void setIdentificacao(String identificacao) { this.identificacao = identificacao; }

    public String getEspecieAbelha() { return especieAbelha; }
    public void setEspecieAbelha(String especieAbelha) { this.especieAbelha = especieAbelha; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString()
    {
        return identificacao + " (" + especieAbelha + ")";
    }
}