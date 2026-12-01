package com.espm.msav03.technical.service;
import com.espm.msav03.technical.dto.*; import com.espm.msav03.technical.exception.ResourceNotFoundException; import com.espm.msav03.technical.model.ChamadoTecnico; import com.espm.msav03.technical.repository.ChamadoTecnicoRepository;
import com.fasterxml.jackson.databind.ObjectMapper; import org.springframework.kafka.annotation.KafkaListener; import org.springframework.stereotype.Service; import java.util.List;
@Service public class ChamadoTecnicoService {
 private final ChamadoTecnicoRepository repo; private final ObjectMapper mapper; public ChamadoTecnicoService(ChamadoTecnicoRepository r,ObjectMapper m){repo=r;mapper=m;}
 @KafkaListener(topics="chamado-tecnico") public void consumir(String json) throws Exception { ChamadoKafkaMessage m=mapper.readValue(json,ChamadoKafkaMessage.class); if(repo.existsById(m.getId())) return; ChamadoTecnico c=new ChamadoTecnico();c.setId(m.getId());c.setNomeCliente(m.getNomeCliente());c.setDescricao(m.getDescricao());repo.save(c); }
 public ChamadoTecnico buscar(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Chamado técnico não encontrado: "+id));}
 public List<ChamadoTecnico> listar(){return repo.findAll();}
 public ChamadoTecnico atualizar(Long id,AtualizarTecnicoRequest r){ChamadoTecnico c=buscar(id);c.setTipoConexao(r.getTipoConexao());c.setVelocidadeContratada(r.getVelocidadeContratada());c.setVelocidadeInformada(r.getVelocidadeInformada());c.setPossuiSinal(r.getPossuiSinal());c.setEnderecoInstalacao(r.getEnderecoInstalacao());c.setNecessitaVisita(r.getNecessitaVisita());return repo.save(c);}
}
