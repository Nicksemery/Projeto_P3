package Sistema_financeiro.api.infra.security;

import Sistema_financeiro.api.domain.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService service;
    @Autowired
    private UsuarioRepository repository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var tokenJWT = recuperarToken(request);
        if(tokenJWT != null) {
            var subject = service.getSubject(tokenJWT);//faz com que ele valide o token para procurar o nome do usuário, retorna o usuario;
            var usuario = repository.findByLogin(subject);// vai até o banco com o repository e verifica se o usuario existe. o usuario está guardado no subject/token
            //JPA vaai até o banco e assim que ele encontra o usuario o holder segura essa informação usuario;
            var authentication = new UsernamePasswordAuthenticationToken(usuario,null,usuario.getAuthorities());//aqui passamos as informações de java para o spring security segura-las com o record do usuario e senha
            SecurityContextHolder.getContext().setAuthentication(authentication);

        }
        filterChain.doFilter(request,response);
    }

    //criando um metodo para o pedido do cabeçalho que fica o token
    private String recuperarToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization"); // Use "Authorization" com 'A' maiúsculo é o padrão
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            return authorizationHeader.substring(7); // Remove os primeiros 7 caracteres ("Bearer ")
        }
        return null;
    }
}
