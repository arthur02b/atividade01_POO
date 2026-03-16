package atividade01_POO;
import java.util.ArrayList;

public class TimeDeFutebol {
    private String nome;
    private ArrayList<Jogador> jogadores;
    private ArrayList<Premiacao> premiacoes;

    public TimeDeFutebol(String nome) {
        this.nome = nome;
        this.jogadores = new ArrayList<>();
        this.premiacoes = new ArrayList<>();
    }

    public void adicionarJogador(Jogador jogador) {
        jogadores.add(jogador);
    }

    public void adicionarPremiacao(Premiacao premiacao) {
        premiacoes.add(premiacao);
    }

    public void exibirTime() {
        System.out.println("Time: " + nome);

        System.out.println("\nJogadores:");
        for (Jogador j : jogadores) {
            j.exibirJogador();
        }

        System.out.println("\nTítulos:");
        for (Premiacao p : premiacoes) {
            p.exibirPremiacao();
        }
    }
}
