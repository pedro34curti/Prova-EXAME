package br.com.exame.gestao.service;

import br.com.exame.gestao.domain.*;
import br.com.exame.gestao.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UsuarioSeed {
 @Bean CommandLineRunner criarUsuariosDeTeste(UsuarioRepository repo,PasswordEncoder encoder){
  return args->{
   if(repo.findByEmail("admin@empresa.com").isEmpty())
    repo.save(new Usuario("Administrador","admin@empresa.com",encoder.encode("123456"),Perfil.ADMIN));
   if(repo.findByEmail("usuario@empresa.com").isEmpty())
    repo.save(new Usuario("Usuário de teste","usuario@empresa.com",encoder.encode("123456"),Perfil.USUARIO));
  };
 }
}
