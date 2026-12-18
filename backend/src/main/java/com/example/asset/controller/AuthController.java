package com.example.asset.controller;
import com.example.asset.model.AppUser;
import com.example.asset.model.Role;
import com.example.asset.repo.UserRepository;
import com.example.asset.security.JwtService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public record RegisterDto(@NotBlank String name,@Email @NotBlank String email,@Size(min=8) String password,Role role){}
 public record LoginDto(@Email @NotBlank String email,@NotBlank String password){}
 @PostMapping("/register") public Map<String,Object> register(@RequestBody RegisterDto d){
  if(users.findByEmailIgnoreCase(d.email()).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");
  AppUser u=new AppUser();u.setName(d.name().trim());u.setEmail(d.email().trim().toLowerCase());u.setPasswordHash(encoder.encode(d.password()));u.setRole(d.role()==null?Role.USER:d.role());
  u=users.save(u); return response(u);
 }
 @PostMapping("/login") public Map<String,Object> login(@RequestBody LoginDto d){
  AppUser u=users.findByEmailIgnoreCase(d.email()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials"));
  if(!u.isActive()||!encoder.matches(d.password(),u.getPasswordHash())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials");
  return response(u);
 }
 @GetMapping("/me") public Map<String,Object> me(java.security.Principal p){
  AppUser u=users.findById(p.getName()).orElseThrow(); return safe(u);
 }
 private Map<String,Object> response(AppUser u){return Map.of("token",jwt.create(u.getId(),u.getEmail(),u.getRole().name()),"user",safe(u));}
 private Map<String,Object> safe(AppUser u){return Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole(),"active",u.isActive());}
}
