package Sistema_financeiro.api.domain.dto.response.usuario;

import Sistema_financeiro.api.domain.entity.Usuario;

public record DadosDetalhamentoUsuario(
        Long id,
        String login
) {
    public DadosDetalhamentoUsuario(Usuario usuario){
        this(usuario.getId(), usuario.getLogin());
    }
}
