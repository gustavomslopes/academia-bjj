package com.academia.jiujitsu.controller;

import com.academia.jiujitsu.model.Atleta;
import com.academia.jiujitsu.model.Treino;
import com.academia.jiujitsu.repository.AtletaRepository;
import com.academia.jiujitsu.repository.TreinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/atletas")
public class AtletaController {

    @Autowired
    private AtletaRepository repository;

    @GetMapping
    public List<Atleta> listar() {
        return repository.findAll();
    }

    @RequestMapping("/{id}")
    public Atleta buscarAtleta(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Atleta cadastrar(@RequestBody Atleta atleta) {
        return repository.save(atleta);
    }

    @PutMapping("/{id}")
    public Atleta atualizarAtleta(@PathVariable int id, @RequestBody Atleta dados){
        Atleta atleta = repository.findById(id).orElse(null);
        if(atleta == null)
            return null;

        atleta.setNome(dados.getNome());
        atleta.setFaixa(dados.getFaixa());
        atleta.setPeso(dados.getPeso());
        atleta.setIdade(dados.getIdade());
        return repository.save(atleta);

    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable int id) {
        repository.deleteById(id);
    }

    @Autowired
    private TreinoRepository treinoRepository;

    @PostMapping("/{id}/treinos")
    public Atleta registrarPresenca(@PathVariable int id, @RequestBody Treino treino) {
        Atleta atleta = repository.findById(id).orElse(null);
        if (atleta == null) return null;

        treinoRepository.save(treino);
        atleta.registrarPresenca(treino);
        return repository.save(atleta);
    }



}