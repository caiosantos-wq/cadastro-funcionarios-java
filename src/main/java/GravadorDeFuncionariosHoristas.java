import exceptions.ArquivoFuncionariosException;
import exceptions.DadosInvalidosException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class GravadorDeFuncionariosHoristas {

    private static final String SEPARADOR = "###";

    private final String nomeArquivo;

    public GravadorDeFuncionariosHoristas(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public List<FuncionarioHorista> lerFuncionarios() throws ArquivoFuncionariosException {
        List<FuncionarioHorista> funcionarios = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(
                new FileReader(nomeArquivo, StandardCharsets.UTF_8))) {
            String linha;
            int numeroLinha = 0;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) {
                    continue;
                }
                try {
                    funcionarios.add(converterLinha(linha));
                } catch (DadosInvalidosException | NumberFormatException e) {
                    throw new ArquivoFuncionariosException(
                            "Linha " + numeroLinha + " inválida: " + e.getMessage(), e);
                }
            }
        } catch (IOException e) {
            throw new ArquivoFuncionariosException("Erro ao ler " + nomeArquivo, e);
        }
        return funcionarios;
    }

    public void gravarFuncionarios(List<FuncionarioHorista> funcionarios)
            throws ArquivoFuncionariosException {
        try (BufferedWriter escritor = new BufferedWriter(
                new FileWriter(nomeArquivo, StandardCharsets.UTF_8))) {
            for (FuncionarioHorista f : funcionarios) {
                escritor.write(String.join(SEPARADOR,
                        f.getNome(),
                        f.getCpf(),
                        f.getDataNascimento().format(Funcionario.FORMATO_DATA),
                        String.valueOf(f.getValorHora()),
                        String.valueOf(f.getHorasTrabalhadas())));
                escritor.newLine();
            }
        } catch (IOException e) {
            throw new ArquivoFuncionariosException("Erro ao gravar " + nomeArquivo, e);
        }
    }

    private FuncionarioHorista converterLinha(String linha) throws DadosInvalidosException {
        String[] dados = linha.split(SEPARADOR);
        if (dados.length != 5) {
            throw new DadosInvalidosException("esperados 5 campos, encontrados " + dados.length);
        }
        return new FuncionarioHorista(
                dados[0],
                dados[1],
                Funcionario.converterData(dados[2]),
                Double.parseDouble(dados[3]),
                Integer.parseInt(dados[4]));
    }
}
