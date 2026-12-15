package br.com.exame.gestao.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=120) private String nome;
    @Column(nullable=false, unique=true, length=180) private String email;
    @Column(name="senha", nullable=false) private String senha;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private Perfil perfil;
    protected Usuario() {}
    public Usuario(String nome, String email, String senha, Perfil perfil) {
        this.nome=nome; this.email=email; this.senha=senha; this.perfil=perfil;
    }
    public Long getId(){return id;} public String getNome(){return nome;}
    public String getEmail(){return email;} public String getSenha(){return senha;}
    public Perfil getPerfil(){return perfil;}
}
