package cl.syncpass.ms.autenticacion.security;

import cl.syncpass.ms.autenticacion.model.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.HexFormat;
import java.util.Set;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    public static final String EMISOR = "ms-autenticacion";
    private static final Set<String> ROLES = Set.of("DOCENTE", "ALUMNO", "ASISTENTE");

    private final SecretKey key;
    private final long validezMs;

    public JwtService(@Value("${jwt.secret}") String secret, @Value("${jwt.horas-validez}") long horas) {
        byte[] bytes = HexFormat.of().parseHex(secret);
        if (bytes.length != 32) {
            throw new IllegalArgumentException("JWT_SECRET debe contener 32 bytes hexadecimales");
        }
        this.key = Keys.hmacShaKeyFor(bytes);
        this.validezMs = horas * 60 * 60 * 1000;
    }

    public long calcularExpiracion() {
        return System.currentTimeMillis() + validezMs;
    }

    public String generarToken(Usuario usuario, long expiraEn) {
        return Jwts.builder()
                .setSubject(String.valueOf(usuario.getId()))
                .setIssuer(EMISOR)
                .claim("tipo", "access")
                .claim("correo", usuario.getEmail())
                .claim("nombre", usuario.getNombre())
                .claim("rol", usuario.getRol().name())
                .claim("codigo", usuario.getCodigoParticipante())
                .setIssuedAt(new Date())
                .setExpiration(new Date(expiraEn))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims validarToken(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(key)
                .requireIssuer(EMISOR).require("tipo", "access")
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
