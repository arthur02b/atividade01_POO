package atividade01_POO;

public class Main {
    public static void main(String[] args) {

        TimeDeFutebol time = new TimeDeFutebol("Flamengo");

        time.adicionarJogador(new Jogador("Arthur", 24, "Zagueiro"));
        time.adicionarJogador(new Jogador("Jeferson", 27, "Atacante"));

        time.adicionarPremiacao(new Premiacao("Brasileirão", 2025));
        time.adicionarPremiacao(new Premiacao("Libertadores", 2025));

        time.exibirTime();
    }
}
