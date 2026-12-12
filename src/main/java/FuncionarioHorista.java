import exceptions.DadosInvalidosException;

import java.time.LocalDate;

public class FuncionarioHorista extends Funcionario {

    private double valorHora;
    private int horasTrabalhadas;

    public FuncionarioHorista(String nome, String cpf, LocalDate dataNascimento,
                              double valorHora, int horasTrabalhadas)
            throws DadosInvalidosException {
        super(nome, cpf, dataNascimento);
        setValorHora(valorHora);
        setHorasTrabalhadas(horasTrabalhadas);
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) throws DadosInvalidosException {
        if (!Double.isFinite(valorHora) || valorHora < 0) {
            throw new DadosInvalidosException("Valor da hora inválido.");
        }
        this.valorHora = valorHora;
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) throws DadosInvalidosException {
        if (horasTrabalhadas < 0) {
            throw new DadosInvalidosException("Horas trabalhadas não podem ser negativas.");
        }
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularSalario() {
        return valorHora * horasTrabalhadas;
    }

    @Override
    public String toString() {
        return super.toString()
                + String.format(", Valor/hora: R$ %.2f, Horas: %d, Salário: R$ %.2f",
                valorHora, horasTrabalhadas, calcularSalario());
    }
}
