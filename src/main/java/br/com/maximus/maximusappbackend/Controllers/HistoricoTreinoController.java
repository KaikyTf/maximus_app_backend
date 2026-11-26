package br.com.maximus.maximusappbackend.Controllers;

import br.com.maximus.maximusappbackend.Model.HistoricoTreino;
import br.com.maximus.maximusappbackend.Services.HistoricoTreinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/historico-treinos")
@CrossOrigin(origins = "*")
public class HistoricoTreinoController {

    @Autowired
    private HistoricoTreinoService historicoTreinoService;

    @PostMapping
    public ResponseEntity<?> salvar(@RequestBody Map<String, Object> payload) {
        try {
            Long idAluno = Long.parseLong(payload.get("idAluno").toString());
            Long idFicha = Long.parseLong(payload.get("idFicha").toString());
            String dataConclusao = (String) payload.get("dataConclusao");
            String horaConclusao = (String) payload.get("horaConclusao");

            HistoricoTreino salvo = historicoTreinoService.salvar(idAluno, idFicha, dataConclusao, horaConclusao);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/aluno/{idAluno}")
    public ResponseEntity<List<HistoricoTreino>> listarPorAluno(@PathVariable Long idAluno) {
        return ResponseEntity.ok(historicoTreinoService.listarPorAluno(idAluno));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        historicoTreinoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}