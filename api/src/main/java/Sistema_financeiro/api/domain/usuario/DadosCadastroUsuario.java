package Sistema_financeiro.api.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroUsuario (
        @NotBlank(message = "login obrigatorio") String login,

        @NotBlank(message = "Senha obrigatorio") String senha){
}
