package med.voll.api.domain.pacientes;

import med.voll.api.domain.endereco.Endereco;

public record DadosPaciente(
    Long id,
    String nome,
    String email,
    String telefone, 
    String cpf,
    Endereco endereco) {

}
