package Sistema_financeiro.api.domain.dto.response.lancamento;

import Sistema_financeiro.api.domain.dto.request.lancamento.TipoLancamento;
import Sistema_financeiro.api.domain.entity.Lancamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DadosListagemLancamento(
        Long id,
        String descricao,
        LocalDate data_vencimento,
        LocalDate data_pagamento,
        BigDecimal valor,
        String observacao,
        TipoLancamento tipo
) {

    public DadosListagemLancamento (Lancamento lancamento){
        this(lancamento.getId(),lancamento.getDescricao(),lancamento.getData_vencimento(),lancamento.getData_pagamento(),lancamento.getValor(),lancamento.getObservacao(),lancamento.getTipo());
    }
}
