package com.espm.msav03.ticket.repository;
import com.espm.msav03.ticket.model.HistoricoChamado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HistoricoChamadoRepository extends JpaRepository<HistoricoChamado,Long>{
 List<HistoricoChamado> findByChamadoIdOrderByDataEventoAsc(Long chamadoId);
}
