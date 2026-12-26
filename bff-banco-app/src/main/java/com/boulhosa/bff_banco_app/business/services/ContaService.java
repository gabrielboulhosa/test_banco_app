package com.boulhosa.bff_banco_app.business.services;

import com.boulhosa.bff_banco_app.business.DTOS.ContaDto;
import com.boulhosa.bff_banco_app.infrastructure.client.ContaClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaClient contaClient;

    public ContaDto criarConta(ContaDto contaDto, String token) {
        return contaClient.criarConta(contaDto, token);
    }

    public ContaDto buscarContaPorNumero(String numeroConta, String token) {
        return contaClient.buscarContaPorNumero(numeroConta, token);
    }

    public List<ContaDto> buscarContaPorUsuarioId(Long usuarioId, String token) {
        return contaClient.buscarContaPorUsuarioId(usuarioId, token);
    }

    public void deletarContaPorNumero(String numeroConta, String token) {
        contaClient.deletarConta(numeroConta, token);
    }

    public List<ContaDto> atualizarConta(String token) {
        return contaClient.atualizarConta(token);
    }
}
