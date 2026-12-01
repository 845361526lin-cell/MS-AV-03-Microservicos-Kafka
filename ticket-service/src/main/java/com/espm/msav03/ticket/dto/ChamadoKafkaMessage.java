package com.espm.msav03.ticket.dto;
public class ChamadoKafkaMessage {
 private Long id; private String nomeCliente; private String descricao;
 public ChamadoKafkaMessage(){}
 public ChamadoKafkaMessage(Long id,String nomeCliente,String descricao){this.id=id;this.nomeCliente=nomeCliente;this.descricao=descricao;}
 public Long getId(){return id;} public String getNomeCliente(){return nomeCliente;} public String getDescricao(){return descricao;}
 public void setId(Long v){id=v;} public void setNomeCliente(String v){nomeCliente=v;} public void setDescricao(String v){descricao=v;}
}
