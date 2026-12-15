package br.com.exame.gestao.service;
import br.com.exame.gestao.dto.*;
import br.com.exame.gestao.security.JwtService;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final AuthenticationManager manager; private final JwtService jwt;
 public AuthService(AuthenticationManager manager,JwtService jwt){this.manager=manager;this.jwt=jwt;}
 public LoginResponse login(LoginRequest request){
  var auth=manager.authenticate(new UsernamePasswordAuthenticationToken(request.email(),request.senha()));
  return new LoginResponse(jwt.gerar((UserDetails)auth.getPrincipal()),"Bearer");
 }
}
