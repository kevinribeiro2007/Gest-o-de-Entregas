package modelo;

public class Motorista {

    private int id;
    private String nome;
    private String telefone;
    private String veiculo;
    private String placa;

    public Motorista() {
    }

    public Motorista(int id, String nome, String telefone,
                     String veiculo, String placa) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.veiculo = veiculo;
        this.placa = placa;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getVeiculo() {
        return veiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setVeiculo(String veiculo) {
        this.veiculo = veiculo;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
}