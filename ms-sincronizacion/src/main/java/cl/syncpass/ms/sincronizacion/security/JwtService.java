package cl.syncpass.ms.sincronizacion.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.Keys;
import java.util.HexFormat;
import java.util.Set;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    private static final Set<String> ROLES = Set.of("DOCENTE", "ALUMNO", "ASISTENTE");
    private final SecretKey key;

    public JwtService(@Value("${jwt.secret}") String secret) {
        byte[] bytes = HexFormat.of().parseHex(secret);
        if (bytes.length != 32) {
            throw new IllegalArgumentException("JWT_SECRET debe contener 32 bytes hexadecimales");
        }
        this.key = Keys.hmacShaKeyFor(bytes);
    }

    public Claims validarToken(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(key)
                .requireIssuer("ms-autenticacion").require("tipo", "access")
                .build().parseClaimsJws(token).getBody();
        if (claims.getExpiration() == null || claims.getSubject() == null
                || claims.get("correo", String.class) == null) {
            throw new MalformedJwtException("Token incompleto");
        }
        if (!ROLES.contains(claims.get("rol", String.class))) {
            throw new MalformedJwtException("Rol inválido");
        }
        return claims;
    }
}
