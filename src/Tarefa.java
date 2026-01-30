import javax.swing.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Tarefa {
    private String nome;
    private String descricao;
    private String prioridade;
    private LocalDate dataEntrega;
    private int nivelPrioridade;
    private boolean concluida;
    private String statusTarefa;

    // Construtor
    public Tarefa(String nome, String descricao, String prioridade, LocalDate dataEntrega, int nivelPrioridade, String statusTarefa) {
        this.nome = nome;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.dataEntrega = dataEntrega;
        this.nivelPrioridade = nivelPrioridade;
        this.statusTarefa = statusTarefa;
        this.concluida = false;

    }

    // construtor reduzido para escrever no Painel
    public Tarefa(String nome, String prioridade, LocalDate dataEntrega) {
        this.nome = nome;
        this.prioridade = prioridade;
        this.dataEntrega = dataEntrega;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public int getNivelPrioridade() {
        return nivelPrioridade;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public String getStatusTarefa() {
        return statusTarefa;
    }

    // Métodos
    public void concluirTarefa() {
        this.concluida = true;
    }


    public void exibirResumo() {
        System.out.println("Tarefa: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Prioridade: " + prioridade);
        System.out.println("Data de Entrega: " + dataEntrega);
    }

    public void analisarTarefa() {
        LocalDate hoje = LocalDate.now();
        long prazo = ChronoUnit.DAYS.between(hoje, dataEntrega);

        if (prioridade.equals("Alta") && prazo <= 3 && statusTarefa.equals("Pendente")) {
            JOptionPane.showMessageDialog(
                    null,
                    "Tarefa crítica! \n\nPrioridade Alta, Prazo Curto e ainda está pendente. \n\nComece imediatamente!\n\n\n\n",
                    "Análise da Tarefa", JOptionPane.WARNING_MESSAGE);
        } else if (prioridade.equals("Média") && prazo <= 5 && statusTarefa.equals("Pendente")) {
            JOptionPane.showMessageDialog(
                    null,
                    "Tarefa com prazo próximo. \n\nSugestão: Planeje execução nos próximos dias.",
                    "Análise da Tarefa", JOptionPane.INFORMATION_MESSAGE);
        } else if (statusTarefa.equals("Concluída")) {
            JOptionPane.showMessageDialog(
                    null,
                    "✅ Tarefa concluída! Nenhuma ação necessária.",
                    "Análise da Tarefa", JOptionPane.PLAIN_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Tarefa dentro do prazo. Continue monitorando.",
                    "Análise da Tarefa", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}