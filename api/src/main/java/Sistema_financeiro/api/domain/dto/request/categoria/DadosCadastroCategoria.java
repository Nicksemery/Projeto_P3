package Sistema_financeiro.api.domain.dto.request.categoria;

import jakarta.validation.constraints.NotNull;

public record DadosCadastroCategoria(
       @NotNull String nome
) {
}
