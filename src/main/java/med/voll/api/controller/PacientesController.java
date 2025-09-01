package med.voll.api.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.pacientes.DadosAtualizacaoPaciente;
import med.voll.api.pacientes.DadosListagemPaciente;
import med.voll.api.pacientes.DadosPaciente;
import med.voll.api.pacientes.Paciente;
import med.voll.api.pacientes.PacientesRepository;

@RestController
@RequestMapping("/pacientes")

public class PacientesController {
    
    @Autowired
    private PacientesRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastroPaciente(@RequestBody @Valid DadosPaciente dadosPaciente, UriComponentsBuilder uriBuilder) {
        var paciente = new Paciente(dadosPaciente);
        repository.save(paciente);
        // Criando URI
        var uri = uriBuilder.path("/pacientes/{id}").buildAndExpand(paciente.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosListagemPaciente(paciente));

    
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemPaciente>> listarPacientes(@PageableDefault(size = 10, sort = {"nome"}) Pageable pagina) {
        var page = repository.findAllByAtivoTrue(pagina).map(DadosListagemPaciente:: new);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    @Transactional
    public ResponseEntity atualizacaoPaciente(@RequestBody @Valid DadosAtualizacaoPaciente attPaciente) {
        var pacientes = repository.getReferenceById(attPaciente.id());
        pacientes.atualizarInformacoes(attPaciente);

        return ResponseEntity.ok(new DadosListagemPaciente(pacientes));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluirPaciente(@PathVariable Long id) {
        var pacientes = repository.getReferenceById(id);
        pacientes.excluir();

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity detalharPaciente(@PathVariable Long id) {
        var pacientes = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosListagemPaciente(pacientes));
    }
}
