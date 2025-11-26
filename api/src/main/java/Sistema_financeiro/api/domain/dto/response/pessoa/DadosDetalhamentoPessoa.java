package Sistema_financeiro.api.domain.dto.response.pessoa;

import Sistema_financeiro.api.domain.entity.Endereco;
import Sistema_financeiro.api.domain.entity.Pessoa;

public record DadosDetalhamentoPessoa(long id, String nome, Endereco endereco) {

    public DadosDetalhamentoPessoa(Pessoa pessoa){
        this(pessoa.getId(), pessoa.getNome(), pessoa.getEndereco());
    }
}
