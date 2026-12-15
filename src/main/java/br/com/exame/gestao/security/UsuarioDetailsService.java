package br.com.exame.gestao.security;

import br.com.exame.gestao.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {
 private final UsuarioRepository repository;
 public UsuarioDetailsService(UsuarioRepository repository){this.repository=repository;}
 @Override public UserDetails loadUserByUsername(String email){
  var u=repository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Usuário não encontrado"));
  return User.withUsername(u.getEmail()).password(u.getSenha()).roles(u.getPerfil().name()).build();
 }
}
