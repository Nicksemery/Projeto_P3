package Sistema_financeiro.api.infra.security;

import Sistema_financeiro.api.domain.entity.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;

@Service
// essa classe fará a geração e validação dos tokens
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String gerarToken(Usuario usuario) {
        try {
            var algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("api")
                    .withSubject(usuario.getLogin()) //identifica o usuario passando o login
                    .withExpiresAt(dataExpiracao()) //tempo de expiração do token
                    .sign(algorithm);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token", exception);
            // Invalid Signing configuration / Couldn't convert Claims.
        }
    }

    private Instant dataExpiracao() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }


    // specify any specific claim validations
    // reusable verifier instance
    public String getSubject(String tokenJWT) {
        try {
            //CRIA UM ALGORITMODE VERIFICAÇÃO USANDO HMAC256
            //e a chave secreta definida na aplicação
            Algorithm algorithm = Algorithm.HMAC256(secret); //chave privada que definimos no aplication properties
            return JWT.require(algorithm)
                    .withIssuer("api")
                    .build().verify(tokenJWT).getSubject();
        } catch (JWTVerificationException exception) {
            // Invalid signature/claims
            throw new RuntimeException("Token JWT inválido ou expirado!");
        }
    }

}
