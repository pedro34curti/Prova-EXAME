package br.com.exame.gestao.domain;

import jakarta.persistence.*;

@Entity
@Table(name="equipamentos")
public class Equipamento {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=60) private String patrimonio;
    @Column(nullable=false, length=100) private String nome;
    @Column(length=255) private String descricao;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private StatusEquipamento status;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="categoria_id", nullable=false)
    private Categoria categoria;
    protected Equipamento() {}
    public Equipamento(String patrimonio, String nome, String descricao, StatusEquipamento status, Categoria categoria){
        this.patrimonio=patrimonio; this.nome=nome; this.descricao=descricao; this.status=status; this.categoria=categoria;
    }
    public Long getId(){return id;} public String getPatrimonio(){return patrimonio;} public String getNome(){return nome;}
    public String getDescricao(){return descricao;} public StatusEquipamento getStatus(){return status;}
    public Categoria getCategoria(){return categoria;}
    public void atualizar(String patrimonio,String nome,String descricao,StatusEquipamento status,Categoria categoria){
        this.patrimonio=patrimonio; this.nome=nome; this.descricao=descricao; this.status=status; this.categoria=categoria;
    }
    public void alterarStatus(StatusEquipamento status){this.status=status;}
}
