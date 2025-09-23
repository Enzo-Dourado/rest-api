package med.voll.api.domain.pacientes;

import jakarta.validation.constraints.NotBlank;
import med.voll.api.domain.endereco.Endereco;

public record DadosPaciente(
    Long id,

    @NotBlank
    String nome,

    @NotBlank
    String email,

    @NotBlank
    String telefone, 

    @NotBlank
    String cpf,
    
    Endereco endereco) {

}
