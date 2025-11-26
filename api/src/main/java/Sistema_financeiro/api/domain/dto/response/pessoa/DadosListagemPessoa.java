package Sistema_financeiro.api.domain.dto.response.pessoa;

import Sistema_financeiro.api.domain.entity.Endereco;
import Sistema_financeiro.api.domain.entity.Pessoa;

public record DadosListagemPessoa(
        long id,
        String nome,
        Endereco endereco
) {

    public DadosListagemPessoa (Pessoa pessoa) {
        this(pessoa.getId(), pessoa.getNome(), pessoa.getEndereco());
}
}

