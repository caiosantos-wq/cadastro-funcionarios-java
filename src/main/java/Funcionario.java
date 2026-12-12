import exceptions.DadosInvalidosException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Objects;

public abstract class Funcionario {

    public static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public Funcionario(String nome, String cpf, LocalDate dataNascimento)
            throws DadosInvalidosException {
        setNome(nome);
        setCpf(cpf);
        setDataNascimento(dataNascimento);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws DadosInvalidosException {
        if (nome == null || nome.trim().isEmpty() || nome.contains("#")) {
            throw new DadosInvalidosException("Nome não pode ser vazio nem conter '#'.");
        }
        this.nome = nome.trim();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) throws DadosInvalidosException {
        String digitos = (cpf == null) ? "" : cpf.replaceAll("[.\\-\\s]", "");
        if (!digitos.matches("\\d{11}")) {
            throw new DadosInvalidosException("CPF deve ter 11 dígitos.");
        }
        this.cpf = digitos;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) throws DadosInvalidosException {
        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
            throw new DadosInvalidosException("Data de nascimento inválida.");
        }
        this.dataNascimento = dataNascimento;
    }

    public static LocalDate converterData(String texto) throws DadosInvalidosException {
        try {
            return LocalDate.parse(texto, FORMATO_DATA);
        } catch (DateTimeParseException e) {
            throw new DadosInvalidosException("Data inválida: use dd/mm/aaaa.");
        }
    }

    public abstract double calcularSalario();

    @Override
    public String toString() {
        return "Nome: " + nome
                + ", CPF: " + cpf
                + ", Data de nascimento: " + dataNascimento.format(FORMATO_DATA);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Funcionario)) {
            return false;
        }
        Funcionario outro = (Funcionario) obj;
        return Objects.equals(cpf, outro.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }
}