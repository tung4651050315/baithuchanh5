package vn.soa.product.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
@Component
public class JwtService {
  @Value("${app.jwt.secret}") private String secret;
  @Value("${app.jwt.expiration-ms}") private long expiration;
  private Key key() { return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
  public String generate(String username) {
    Date now = new Date();
    return Jwts.builder().setSubject(username).setIssuedAt(now)
      .setExpiration(new Date(now.getTime()+expiration)).signWith(key(), SignatureAlgorithm.HS256).compact();
  }
  public String extractUsername(String token) { return Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody().getSubject(); }
  public boolean valid(String token) {
    try { Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token); return true; }
    catch (JwtException | IllegalArgumentException ex) { return false; }
  }
}
