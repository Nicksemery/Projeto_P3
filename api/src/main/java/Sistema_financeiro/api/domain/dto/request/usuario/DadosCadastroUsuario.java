package Sistema_financeiro.api.domain.dto.request.usuario;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroUsuario(
        @NotBlank(message = "Login não pode estar em branco") String login,
        @NotBlank(message = "senha não pode estar em branco") String senha
) {
}
