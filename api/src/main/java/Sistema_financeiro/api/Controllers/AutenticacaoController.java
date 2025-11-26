package Sistema_financeiro.api.Controllers;

import Sistema_financeiro.api.domain.dto.request.autenticacao.DadosAutenticacao;
import Sistema_financeiro.api.domain.dto.response.token.DadosTokenJWT;
import Sistema_financeiro.api.domain.entity.Usuario;
import Sistema_financeiro.api.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;
    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity efetuarLogin (@RequestBody @Valid DadosAutenticacao dados) throws Exception {

        var token = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(token);
        var tokenJWT = tokenService.gerarToken((Usuario)//2
                authentication.getPrincipal());//1
        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));//3

        /*
        1 Obtém o usuário autenticado a partir do objeto Authentication e faz cast (o
         objeto authentication é do tipo Authentication , que é uma interface)para
         Usuario.

        2 Chama o serviço de token para gerar um novo token com base no usuário
          autenticado.

        3 Retorna uma resposta HTTP 200 (OK) contendo o token gerado para o usuário autenticado.
         */
    }
}
