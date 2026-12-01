package com.espm.msav03.ticket.controller;
import com.espm.msav03.ticket.dto.AbrirChamadoRequest; import com.espm.msav03.ticket.model.*; import com.espm.msav03.ticket.service.ChamadoService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/chamados")
public class ChamadoController {
 private final ChamadoService service; public ChamadoController(ChamadoService s){service=s;}
 @PostMapping public ResponseEntity<Chamado> abrir(@Valid @RequestBody AbrirChamadoRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.abrir(r));}
 @GetMapping("/{id}") public Chamado buscar(@PathVariable Long id){return service.buscar(id);}
 @GetMapping public List<Chamado> listar(){return service.listar();}
 @GetMapping("/{id}/historico") public List<HistoricoChamado> historico(@PathVariable Long id){return service.historico(id);}
}
