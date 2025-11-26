package Sistema_financeiro.api.domain.dto.response.token;

import Sistema_financeiro.api.domain.entity.Usuario;

public record DadosTokenResponse(Long id, String token) {

    public DadosTokenResponse(Usuario usuario) {
        this(usuario.getId(),usuario.getLogin());
    }
}
