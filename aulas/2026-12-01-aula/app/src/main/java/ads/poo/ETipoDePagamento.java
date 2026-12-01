package ads.poo;

import java.time.LocalDate;

public enum ETipoDePagamento {
    CREDITO(0.),
    DEBITO,
    PIX,
    BOLETO,
    BITCOIN;

    public ETipoDePagamento(int taxa, LocalDate tempoDeRecebimento){}


}
