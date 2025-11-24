package br.com.fiap.globalsolution.exception;

public class RegisterFailedException extends RuntimeException
{
    public RegisterFailedException(String message) {
        super(message);
    }

    public RegisterFailedException() {
        super("Erro no registro, usuário já cadastrado");
    }
}
