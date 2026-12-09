package br.com.senai.manutencao.controller;

import br.com.senai.manutencao.dto.CategoriaRequestDTO;
import br.com.senai.manutencao.dto.CategoriaResponseDTO;
import br.com.senai.manutencao.model.Categoria;
import br.com.senai.manutencao.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> cadastrar(@RequestBody @Valid CategoriaRequestDTO request) {
        CategoriaResponseDTO criada = categoriaService.cadastrar(request);
        return ResponseEntity.created(URI.create("/categorias/" + criada.getId())).body(criada);
    }

    @GetMapping
    public List<CategoriaResponseDTO> listar() {
        return categoriaService.listar();
    }
}
