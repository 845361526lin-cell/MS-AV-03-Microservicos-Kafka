package com.espm.msav03.ticket.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="historico_chamados")
public class HistoricoChamado {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long chamadoId;
 @Column(nullable=false) private String evento;
 @Column(nullable=false) private LocalDateTime dataEvento;
 public HistoricoChamado(){}
 public HistoricoChamado(Long chamadoId,String evento,LocalDateTime dataEvento){this.chamadoId=chamadoId;this.evento=evento;this.dataEvento=dataEvento;}
 public Long getId(){return id;} public Long getChamadoId(){return chamadoId;} public String getEvento(){return evento;} public LocalDateTime getDataEvento(){return dataEvento;}
}
