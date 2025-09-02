package med.voll.api.domain.pacientes;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.domain.endereco.ClassEndereco;

@Table(name = "pacientes")
@Entity(name = "Paciente")

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Paciente {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String telefone;
    private String cpf;

    @Embedded
    private ClassEndereco endereco;

    private boolean ativo;

    public Paciente(DadosPaciente dadosPaciente) {
        this.id = dadosPaciente.id();
        this.nome = dadosPaciente.nome();
        this.email = dadosPaciente.email();
        this.telefone = dadosPaciente.telefone();
        this.cpf = dadosPaciente.cpf();
        this.endereco = new ClassEndereco(dadosPaciente.endereco());
        this.ativo = true;
    }

    public void atualizarInformacoes(DadosAtualizacaoPaciente attPaciente) {
        if (attPaciente.nome() != null) {
            this.nome = attPaciente.nome();
        }
        if (attPaciente.telefone() != null) {
            this.telefone = attPaciente.telefone();
        }
        if (attPaciente.endereco() != null) {
            this.endereco.atualizarInformacoes(attPaciente.endereco());
        }
    }

    public void excluir() {
        this.ativo = false;
    }

}
