package com.br.pdvfrontend.service;

import com.br.pdvfrontend.model.Pessoa;
import com.br.pdvfrontend.model.PessoaRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class PessoaService {
    private final String BASE_URL = "http://localhost:8080/api/v1/pessoas";

    private final RestTemplate restTemplate;

    public PessoaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Pessoa> listar() {
        try {
            ResponseEntity<Pessoa[]> response = restTemplate.getForEntity(BASE_URL, Pessoa[].class);
            return Arrays.asList(response.getBody());
        } catch (Exception e) {
            System.err.println("Erro ao listar pessoas: " + e.getMessage());
            return List.of();
        }
    }

    public Pessoa buscarPorId(Long id) {
        // (Este método não está sendo usado na sua tela, mas está correto)
        try {
            return restTemplate.getForObject(BASE_URL + "/" + id, Pessoa.class);
        } catch (Exception e) {
            System.err.println("Erro ao buscar pessoa por ID: " + e.getMessage());
            return null;
        }
    }

    public Pessoa salvar(com.br.pdvfrontend.service.PessoaRequest pessoaRequest) {
        try {
            ResponseEntity<Pessoa> response = restTemplate.postForEntity(BASE_URL, pessoaRequest, Pessoa.class);
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Erro ao salvar pessoa: " + e.getMessage());
            return null;
        }
    }

    public void atualizar(Long id, PessoaRequest pessoaRequest) {
        try {
            restTemplate.put(BASE_URL + "/" + id, pessoaRequest);
        } catch (Exception e) {
            System.err.println("Erro ao atualizar pessoa: " + e.getMessage());
        }
    }

    public void deletar(Long id) {
        try {
            restTemplate.delete(BASE_URL + "/" + id);
        } catch (Exception e) {
            System.err.println("Erro ao deletar pessoa: " + e.getMessage());
        }
    }

    public void atualizar(Long id, com.br.pdvfrontend.service.PessoaRequest requestDTO) {
    }
}