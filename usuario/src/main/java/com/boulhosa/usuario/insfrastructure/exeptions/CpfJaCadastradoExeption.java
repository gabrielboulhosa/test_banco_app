package com.boulhosa.usuario.insfrastructure.exeptions;

public class CpfJaCadastradoExeption extends RuntimeException {

    public CpfJaCadastradoExeption(String message) {
        super(message);
    }

    public CpfJaCadastradoExeption(String message, Throwable cause) {
        super(message, cause);
    }
}
