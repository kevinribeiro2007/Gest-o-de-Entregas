package modelo;

public class Entrega {

    private int id;
    private int clienteId;
    private int motoristaId;
    private String origem;
    private String destino;
    private String descricaoCarga;
    private double valorFrete;
    private String status;
    private String dataSaida;
    private String dataEntrega;

    public Entrega(int id, int clienteId, int motoristaId, String origem, String destino,
                   String descricaoCarga, double valorFrete, String status,
                   String dataSaida, String dataEntrega) {

        this.id = id;
        this.clienteId = clienteId;
        this.motoristaId = motoristaId;
        this.origem = origem;
        this.destino = destino;
        this.descricaoCarga = descricaoCarga;
        this.valorFrete = valorFrete;
        this.status = status;
        this.dataSaida = dataSaida;
        this.dataEntrega = dataEntrega;
    }

    public int getId() {
        return id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public int getMotoristaId() {
        return motoristaId;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public String getDescricaoCarga() {
        return descricaoCarga;
    }

    public double getValorFrete() {
        return valorFrete;
    }

    public String getStatus() {
        return status;
    }

    public String getDataSaida() {
        return dataSaida;
    }

    public String getDataEntrega() {
        return dataEntrega;
    }
}