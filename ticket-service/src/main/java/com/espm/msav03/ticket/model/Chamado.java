package com.espm.msav03.ticket.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="chamados")
public class Chamado {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String nomeCliente;
 @Column(nullable=false) private String email;
 @Column(nullable=false) private String telefone;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Categoria categoria;
 @Column(nullable=false,length=1000) private String descricao;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private StatusChamado status;
 @Column(nullable=false) private LocalDateTime dataAbertura;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getNomeCliente(){return nomeCliente;} public void setNomeCliente(String v){nomeCliente=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getTelefone(){return telefone;} public void setTelefone(String v){telefone=v;}
 public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria v){categoria=v;}
 public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
 public StatusChamado getStatus(){return status;} public void setStatus(StatusChamado v){status=v;}
 public LocalDateTime getDataAbertura(){return dataAbertura;} public void setDataAbertura(LocalDateTime v){dataAbertura=v;}
}
