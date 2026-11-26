package br.com.maximus.maximusappbackend.Repositories;
import br.com.maximus.maximusappbackend.Model.HistoricoTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HistoricoTreinoRepository extends JpaRepository<HistoricoTreino, Long> {
    List<HistoricoTreino> findByAluno_IdUsuario(Long idAluno);
    boolean existsByAluno_IdUsuarioAndDataConclusao(Long idAluno, String dataConclusao);
}