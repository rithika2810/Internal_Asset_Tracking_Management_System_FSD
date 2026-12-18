package com.example.asset.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Service
public class JwtService {
 private final SecretKey key; private final long expiration;
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expiration) {
  this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); this.expiration=expiration;
 }
 public String create(String id,String email,String role) {
  Date now=new Date(); return Jwts.builder().subject(id).claim("email",email).claim("role",role)
   .issuedAt(now).expiration(new Date(now.getTime()+expiration)).signWith(key).compact();
 }
 public ClaimsData parse(String token) {
  var c=Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
  return new ClaimsData(c.getSubject(),c.get("role",String.class),c.get("email",String.class));
 }
 public record ClaimsData(String userId,String role,String email) {}
}
