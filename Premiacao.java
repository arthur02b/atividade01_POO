package atividade01_POO;

public class Premiacao {
    private String titulo;
    private int ano;

    public Premiacao(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public void exibirPremiacao() {
        System.out.println("Título: " + titulo + " (" + ano + ")");
    }
}