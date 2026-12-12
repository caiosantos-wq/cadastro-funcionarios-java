import exceptions.ArquivoFuncionariosException;
import exceptions.DadosInvalidosException;
import exceptions.FuncionarioDuplicadoException;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class ProgramaFuncionarios {

    private static final String ARQUIVO = "funcionariosHoristas.txt";

    public static void main(String[] args) {
        GravadorDeFuncionariosHoristas gravador = new GravadorDeFuncionariosHoristas(ARQUIVO);
        List<FuncionarioHorista> funcionarios = new ArrayList<>();

        if (new File(ARQUIVO).exists()) {
            try {
                funcionarios = gravador.lerFuncionarios();
            } catch (ArquivoFuncionariosException e) {
                mostrarErro(e.getMessage());
                return;
            }
        } else {
            mostrarErro(ARQUIVO + " não encontrado. Começando com uma lista vazia.");
        }

        mostrarLista("Funcionários lidos", funcionarios);

        FuncionarioHorista novo = lerNovoFuncionario(funcionarios);
        if (novo == null) {
            JOptionPane.showMessageDialog(null, "Cadastro cancelado. Nada foi gravado.");
            return;
        }
        funcionarios.add(novo);

        try {
            gravador.gravarFuncionarios(funcionarios);
            mostrarLista("Lista atualizada e gravada", funcionarios);
        } catch (ArquivoFuncionariosException e) {
            mostrarErro(e.getMessage());
        }
    }

    private static FuncionarioHorista lerNovoFuncionario(List<FuncionarioHorista> funcionarios) {
        while (true) {
            try {
                String nome = perguntar("Nome:");
                if (nome == null) {
                    return null;
                }
                String cpf = perguntar("CPF:");
                if (cpf == null) {
                    return null;
                }
                String data = perguntar("Data de nascimento (dd/mm/aaaa):");
                if (data == null) {
                    return null;
                }
                String valor = perguntar("Valor da hora:");
                if (valor == null) {
                    return null;
                }
                String horas = perguntar("Horas trabalhadas:");
                if (horas == null) {
                    return null;
                }

                LocalDate dataNascimento = Funcionario.converterData(data);
                FuncionarioHorista novo = new FuncionarioHorista(nome, cpf, dataNascimento,
                        Double.parseDouble(valor.replace(',', '.')), Integer.parseInt(horas));

                if (funcionarios.contains(novo)) {
                    throw new FuncionarioDuplicadoException(novo.getCpf());
                }
                return novo;
            } catch (DadosInvalidosException | FuncionarioDuplicadoException e) {
                mostrarErro(e.getMessage());
            } catch (NumberFormatException e) {
                mostrarErro("Valor da hora e horas trabalhadas devem ser números.");
            }
        }
    }

    private static String perguntar(String mensagem) {
        String texto = JOptionPane.showInputDialog(null, mensagem,
                "Novo funcionário horista", JOptionPane.QUESTION_MESSAGE);
        return (texto == null) ? null : texto.trim();
    }

    private static void mostrarLista(String titulo, List<FuncionarioHorista> funcionarios) {
        String texto = "";
        for (FuncionarioHorista f : funcionarios) {
            texto += f + "\n";
        }
        if (funcionarios.isEmpty()) {
            texto = "Nenhum funcionário.";
        }
        JTextArea area = new JTextArea(texto, 12, 70);
        area.setEditable(false);
        JOptionPane.showMessageDialog(null, new JScrollPane(area),
                titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    private static void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Atenção", JOptionPane.ERROR_MESSAGE);
    }
}
