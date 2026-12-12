package exceptions;

public class ArquivoFuncionariosException extends Exception {

    public ArquivoFuncionariosException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
