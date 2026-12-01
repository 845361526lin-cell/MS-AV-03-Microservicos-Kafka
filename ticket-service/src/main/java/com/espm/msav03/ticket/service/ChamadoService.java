package com.espm.msav03.ticket.service;

import com.espm.msav03.ticket.dto.*;
import com.espm.msav03.ticket.exception.ResourceNotFoundException;
import com.espm.msav03.ticket.model.*;
import com.espm.msav03.ticket.repository.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {
 private final ChamadoRepository chamadoRepo; private final HistoricoChamadoRepository histRepo; private final KafkaTemplate<String,String> kafka; private final ObjectMapper mapper;
 public ChamadoService(ChamadoRepository c,HistoricoChamadoRepository h,KafkaTemplate<String,String> k,ObjectMapper m){chamadoRepo=c;histRepo=h;kafka=k;mapper=m;}
 @Transactional
 public Chamado abrir(AbrirChamadoRequest r){
   Chamado c=new Chamado(); c.setNomeCliente(r.getNomeCliente());c.setEmail(r.getEmail());c.setTelefone(r.getTelefone());c.setCategoria(r.getCategoria());c.setDescricao(r.getDescricao());c.setStatus(StatusChamado.ABERTO);c.setDataAbertura(LocalDateTime.now());
   c=chamadoRepo.save(c); histRepo.save(new HistoricoChamado(c.getId(),"CHAMADO_ABERTO",LocalDateTime.now()));
   String topic=c.getCategoria()==Categoria.TECNICO?"chamado-tecnico":"chamado-financeiro";
   try {String json=mapper.writeValueAsString(new ChamadoKafkaMessage(c.getId(),c.getNomeCliente(),c.getDescricao()));kafka.send(topic,String.valueOf(c.getId()),json);}
   catch(JsonProcessingException e){throw new IllegalStateException("Erro ao serializar mensagem Kafka",e);}
   histRepo.save(new HistoricoChamado(c.getId(),"ENCAMINHADO_"+c.getCategoria()+"_VIA_KAFKA",LocalDateTime.now()));
   return c;
 }
 public Chamado buscar(Long id){return chamadoRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Chamado não encontrado: "+id));}
 public List<Chamado> listar(){return chamadoRepo.findAll();}
 public List<HistoricoChamado> historico(Long id){buscar(id);return histRepo.findByChamadoIdOrderByDataEventoAsc(id);}
}
