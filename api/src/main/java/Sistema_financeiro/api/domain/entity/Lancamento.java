package Sistema_financeiro.api.domain.entity;


import Sistema_financeiro.api.domain.dto.request.lancamento.DadosAtualizarLancamento;
import Sistema_financeiro.api.domain.dto.request.lancamento.DadosCadastroLancamento;
import Sistema_financeiro.api.domain.dto.request.lancamento.TipoLancamento;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity(name = "Lancamento")
@Table(name = "Lancamento")
@Data
public class Lancamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Enumerated(EnumType.STRING)
    private TipoLancamento tipo;

    private String descricao;

    private LocalDate data_vencimento;
    private LocalDate data_pagamento;
    private BigDecimal valor;
    private String observacao;


    @ManyToOne
    @JoinColumn(name = "codigo_categoria")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "codigo_pessoa")
    private Pessoa pessoa;

    private boolean ativo;


    public Lancamento() {}

    public Lancamento(DadosCadastroLancamento dados) {
        this.descricao = dados.descricao();
        this.tipo = dados.tipo();
        this.data_vencimento = dados.data_vencimento();
        this.data_pagamento = dados.data_pagamento();
        this.valor = dados.valor();
        this.observacao = dados.observacao();
        this.pessoa = dados.pessoa();
        this.categoria = dados.categoria();
        this.ativo = true;

    }


    public void AtualizarInformacao(DadosAtualizarLancamento dados) {
        if (dados.descricao() != null) {
            this.descricao = dados.descricao();
        }
        if (dados.tipo() != null){
            this.tipo = dados.tipo();
        }
        if (dados.data_vencimento() != null) {
            this.data_vencimento = dados.data_vencimento();
        }
        if (dados.data_pagamento() != null) {
            this.data_pagamento = dados.data_pagamento();
        }
        if (dados.valor() != null){
            this.valor = dados.valor();
        }
        if (dados.observacao() != null) {
            this.observacao = dados.observacao();
        }
    }

    public void excluir() {
        this.ativo = false;
    }
}
