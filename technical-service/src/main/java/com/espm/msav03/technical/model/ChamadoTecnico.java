package com.espm.msav03.technical.model;
import jakarta.persistence.*;
@Entity @Table(name="chamados_tecnicos")
public class ChamadoTecnico {
 @Id private Long id; @Column(nullable=false) private String nomeCliente; @Column(nullable=false,length=1000) private String descricao;
 @Enumerated(EnumType.STRING) private TipoConexao tipoConexao; private Integer velocidadeContratada; private Integer velocidadeInformada; private Boolean possuiSinal; private String enderecoInstalacao; private Boolean necessitaVisita;
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getNomeCliente(){return nomeCliente;} public void setNomeCliente(String v){nomeCliente=v;} public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
 public TipoConexao getTipoConexao(){return tipoConexao;} public void setTipoConexao(TipoConexao v){tipoConexao=v;} public Integer getVelocidadeContratada(){return velocidadeContratada;} public void setVelocidadeContratada(Integer v){velocidadeContratada=v;} public Integer getVelocidadeInformada(){return velocidadeInformada;} public void setVelocidadeInformada(Integer v){velocidadeInformada=v;} public Boolean getPossuiSinal(){return possuiSinal;} public void setPossuiSinal(Boolean v){possuiSinal=v;} public String getEnderecoInstalacao(){return enderecoInstalacao;} public void setEnderecoInstalacao(String v){enderecoInstalacao=v;} public Boolean getNecessitaVisita(){return necessitaVisita;} public void setNecessitaVisita(Boolean v){necessitaVisita=v;}
}
