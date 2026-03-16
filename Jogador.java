package atividade01_POO;

public class Jogador {
    private String nome;
    private int idade;
    private String posicao;

    public Jogador(String nome, int idade, String posicao) {
        this.nome = nome;
        this.idade = idade;
        this.posicao = posicao;
    }

    public void exibirJogador() {
        System.out.println("Nome: " + nome + " | Idade: " + idade + " | Posição: " + posicao);
    }
    
}
