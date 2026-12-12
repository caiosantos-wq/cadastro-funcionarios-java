package exceptions;

public class FuncionarioDuplicadoException extends Exception {

    public FuncionarioDuplicadoException(String cpf) {
        super("Já existe um funcionário com o CPF " + cpf + ".");
    }
}
