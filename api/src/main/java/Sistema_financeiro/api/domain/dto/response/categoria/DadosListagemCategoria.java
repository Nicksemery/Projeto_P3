package Sistema_financeiro.api.domain.dto.response.categoria;

import Sistema_financeiro.api.domain.entity.Categoria;

public record DadosListagemCategoria(
        Long id,
        String nome
) {

    public DadosListagemCategoria(Categoria categoria){
        this(categoria.getId(), categoria.getNome());
    }
}
