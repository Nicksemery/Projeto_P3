package Sistema_financeiro.api.domain.dto.request.pessoa;

import Sistema_financeiro.api.domain.dto.request.endereco.DadosEndereco;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizarPessoa(
        @NotNull long id,
        String nome,
        DadosEndereco endereco
) {
}
