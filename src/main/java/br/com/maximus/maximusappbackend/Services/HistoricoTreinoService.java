package br.com.maximus.maximusappbackend.Services;

import br.com.maximus.maximusappbackend.Model.Aluno;
import br.com.maximus.maximusappbackend.Model.Ficha;
import br.com.maximus.maximusappbackend.Model.HistoricoTreino;
import br.com.maximus.maximusappbackend.Repositories.AlunoRepository;
import br.com.maximus.maximusappbackend.Repositories.FichaRepository;
import br.com.maximus.maximusappbackend.Repositories.HistoricoTreinoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HistoricoTreinoService {

    private final HistoricoTreinoRepository historicoTreinoRepository;
    private final AlunoRepository alunoRepository;
    private final FichaRepository fichaRepository;

    public HistoricoTreino salvar(Long idAluno, Long idFicha, String dataConclusao, String horaConclusao) {
        if (historicoTreinoRepository.existsByAluno_IdUsuarioAndDataConclusao(idAluno, dataConclusao)) {
            throw new RuntimeException("Você já concluiu um treino hoje!");
        }

        Aluno aluno = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Ficha ficha = fichaRepository.findById(idFicha)
                .orElseThrow(() -> new RuntimeException("Ficha não encontrada"));

        HistoricoTreino historico = new HistoricoTreino();
        historico.setAluno(aluno);
        historico.setFicha(ficha);
        historico.setDataConclusao(dataConclusao);
        historico.setHoraConclusao(horaConclusao);

        return historicoTreinoRepository.save(historico);
    }

    public List<HistoricoTreino> listarPorAluno(Long idAluno) {
        return historicoTreinoRepository.findByAluno_IdUsuario(idAluno);
    }

    public void excluir(Long idHistorico) {
        historicoTreinoRepository.deleteById(idHistorico);
    }
}