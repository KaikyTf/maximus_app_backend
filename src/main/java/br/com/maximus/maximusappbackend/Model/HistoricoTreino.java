package br.com.maximus.maximusappbackend.Model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class HistoricoTreino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHistorico;

    @ManyToOne
    @JoinColumn(name = "ALUNO_idUsuario")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "FICHA_idFicha")
    private Ficha ficha;

    private String dataConclusao;
    private String horaConclusao;
}