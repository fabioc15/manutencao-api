package br.com.senai.manutencao.controller;

import br.com.senai.manutencao.dto.ChamadoRequestDTO;
import br.com.senai.manutencao.dto.ChamadoResponseDTO;
import br.com.senai.manutencao.dto.ChamadoUpdateDTO;
import br.com.senai.manutencao.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> cadastrar(@RequestBody @Valid ChamadoRequestDTO request) {
        ChamadoResponseDTO criado = chamadoService.cadastrar(request);
        return ResponseEntity.created(URI.create("/chamados/" + criado.getId())).body(criado);
    }

    @GetMapping
    public List<ChamadoResponseDTO> listar() {
        return chamadoService.listar();
    }

    @GetMapping("/{id}")
    public ChamadoResponseDTO buscarPorId(@PathVariable Long id) {
        return chamadoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ChamadoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid ChamadoUpdateDTO request) {
        return chamadoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        chamadoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
