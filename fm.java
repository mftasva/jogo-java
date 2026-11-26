import java.util.ArrayList;

public class fm {
    static String[] jogadores = {"Rui", "Tiago", "Mika", "Nuno", "Dani"};
    static int[] ataque = {68, 75, 82, 61, 72};
    static int[] meioCampo = {74, 67, 71, 80, 65};
    static int[] defesa = {78, 70, 63, 76, 69};
    static String[] adversarios = {"Atlético do Norte", "União da Serra", "Sporting da Vila"};
    static int[] forcaAdversarios = {72, 66, 77};
    static String[] clubes = {"A tua equipa", "Atlético do Norte", "União da Serra", "Sporting da Vila"};
    static int[] pontos = new int[4];
    static int[] golosMarcados = new int[4];
    static int[] golosSofridos = new int[4];
    static ArrayList<String> resultados = new ArrayList<>();
    static String tatica = "Equilibrada";

    public static void main(String[] args) {
        IO.println("========================================");
        IO.println("       FM DE BOLSO — O TEU CLUBE");
        IO.println("========================================");
        String treinador = IO.readln("Nome do treinador: ");
        String clube = IO.readln("Nome do teu clube: ");
        clubes[0] = clube;
        IO.println("\nBem-vindo, " + treinador + ". Tens 6 jornadas para levar " + clube + " ao título!");

        for (int jornada = 1; jornada <= 6; jornada++) {
            IO.println("\n--- JORNADA " + jornada + " DE 6 ---");
            mostrarPlantel();
            prepararEquipa();
            jogarJornada(jornada);
            mostrarClassificacao();
        }

        IO.println("\n========== FIM DA ÉPOCA ==========");
        int lugar = obterLugar();
        if (lugar == 1) {
            IO.println("CAMPEÕES! " + clubes[0] + " conquistou o campeonato!");
        } else if (lugar <= 2) {
            IO.println("Grande época! " + clubes[0] + " terminou no " + lugar + ".º lugar.");
        } else {
            IO.println("A época terminou no " + lugar + ".º lugar. Para o ano há mais!");
        }
        IO.println("Pontos: " + pontos[0] + " | Golos: " + golosMarcados[0] + " marcados, " + golosSofridos[0] + " sofridos");
        IO.println("Obrigado por jogares!");
    }

    static void mostrarPlantel() {
        IO.println("\nPLANTEL — treino melhora um atributo em 2 pontos");
        for (int i = 0; i < jogadores.length; i++) {
            IO.println((i + 1) + ". " + jogadores[i] + " | Ataque " + ataque[i]
                    + " | Meio-campo " + meioCampo[i] + " | Defesa " + defesa[i]);
        }
    }

    static void prepararEquipa() {
        IO.println("\nEscolhe como preparar a equipa:");
        IO.println("1. Treinar um jogador");
        IO.println("2. Mudar a tática (atual: " + tatica + ")");
        IO.println("3. Manter o plano e avançar para o jogo");
        int escolha = lerInteiroEntre("Opção: ", 1, 3);

        if (escolha == 1) {
            treinarJogador();
        } else if (escolha == 2) {
            escolherTatica();
        } else {
            IO.println("A equipa mantém o plano atual.");
        }
    }

    static void treinarJogador() {
        int jogador = lerInteiroEntre("Número do jogador a treinar (1-" + jogadores.length + "): ", 1, jogadores.length) - 1;
        IO.println("Treino para " + jogadores[jogador] + ": 1. Ataque  2. Meio-campo  3. Defesa");
        int atributo = lerInteiroEntre("Escolha: ", 1, 3);
        if (atributo == 1) {
            ataque[jogador] += 2;
            IO.println(jogadores[jogador] + " melhorou o ataque para " + ataque[jogador] + "!");
        } else if (atributo == 2) {
            meioCampo[jogador] += 2;
            IO.println(jogadores[jogador] + " melhorou o meio-campo para " + meioCampo[jogador] + "!");
        } else {
            defesa[jogador] += 2;
            IO.println(jogadores[jogador] + " melhorou a defesa para " + defesa[jogador] + "!");
        }
    }

    static void escolherTatica() {
        IO.println("1. Ofensiva (+10 ataque, -5 defesa)");
        IO.println("2. Equilibrada (sem alterações)");
        IO.println("3. Defensiva (-5 ataque, +10 defesa)");
        int escolha = lerInteiroEntre("Tática: ", 1, 3);
        if (escolha == 1) {
            tatica = "Ofensiva";
        } else if (escolha == 2) {
            tatica = "Equilibrada";
        } else {
            tatica = "Defensiva";
        }
        IO.println("A equipa vai jogar com a tática " + tatica + ".");
    }

    static void jogarJornada(int jornada) {
        int indice = (jornada - 1) % adversarios.length;
        boolean emCasa = jornada <= adversarios.length;
        String adversario = adversarios[indice];
        int ataqueEquipa = media(ataque) + bonusAtaque();
        int defesaEquipa = media(defesa) + bonusDefesa();
        int meioEquipa = media(meioCampo);
        int vantagemCasa = emCasa ? 5 : 0;
        int golosCasa;
        int golosFora;

        IO.println("\n" + (emCasa ? "EM CASA" : "FORA") + ": " + clubes[0] + " vs " + adversario);
        golosCasa = calcularGolos(ataqueEquipa + (meioEquipa / 2) + vantagemCasa, forcaAdversarios[indice]);
        golosFora = calcularGolos(forcaAdversarios[indice], defesaEquipa + (meioEquipa / 2) + vantagemCasa);

        if (emCasa) {
            registarResultado(0, indice + 1, golosCasa, golosFora);
        } else {
            registarResultado(indice + 1, 0, golosFora, golosCasa);
        }
        IO.println("APITO FINAL: " + clubes[0] + " " + golosCasa + " - " + golosFora + " " + adversario);
    }

    static int calcularGolos(int forcaAtaque, int forcaDefesa) {
        double probabilidade = 0.18 + (forcaAtaque - forcaDefesa + 50) / 180.0;
        if (probabilidade < 0.12) {
            probabilidade = 0.12;
        } else if (probabilidade > 0.68) {
            probabilidade = 0.68;
        }
        int golos = 0;
        for (int tentativa = 0; tentativa < 5; tentativa++) {
            if (Math.random() < probabilidade) {
                golos++;
            }
        }
        return golos;
    }

    static void registarResultado(int casa, int fora, int golosCasa, int golosFora) {
        golosMarcados[casa] += golosCasa;
        golosSofridos[casa] += golosFora;
        golosMarcados[fora] += golosFora;
        golosSofridos[fora] += golosCasa;
        if (golosCasa > golosFora) {
            pontos[casa] += 3;
        } else if (golosFora > golosCasa) {
            pontos[fora] += 3;
        } else {
            pontos[casa]++;
            pontos[fora]++;
        }
        resultados.add(clubes[casa] + " " + golosCasa + " - " + golosFora + " " + clubes[fora]);
    }

    static void mostrarClassificacao() {
        int[] ordem = {0, 1, 2, 3};
        for (int i = 0; i < ordem.length - 1; i++) {
            for (int j = i + 1; j < ordem.length; j++) {
                int atual = ordem[i];
                int seguinte = ordem[j];
                int diferencaAtual = golosMarcados[atual] - golosSofridos[atual];
                int diferencaSeguinte = golosMarcados[seguinte] - golosSofridos[seguinte];
                if (pontos[seguinte] > pontos[atual]
                        || (pontos[seguinte] == pontos[atual] && diferencaSeguinte > diferencaAtual)) {
                    ordem[i] = seguinte;
                    ordem[j] = atual;
                }
            }
        }
        IO.println("\nCLASSIFICAÇÃO");
        for (int i = 0; i < ordem.length; i++) {
            int equipa = ordem[i];
            int diferenca = golosMarcados[equipa] - golosSofridos[equipa];
            IO.println((i + 1) + ". " + clubes[equipa] + " | " + pontos[equipa]
                    + " pts | DG " + diferenca);
        }
        IO.println("Últimos resultados:");
        for (String resultado : resultados) {
            IO.println("- " + resultado);
        }
    }

    static int obterLugar() {
        int lugar = 1;
        int diferencaTua = golosMarcados[0] - golosSofridos[0];
        for (int i = 1; i < pontos.length; i++) {
            int diferencaOutra = golosMarcados[i] - golosSofridos[i];
            if (pontos[i] > pontos[0] || (pontos[i] == pontos[0] && diferencaOutra > diferencaTua)) {
                lugar++;
            }
        }
        return lugar;
    }

    static int bonusAtaque() {
        if (tatica.equals("Ofensiva")) {
            return 10;
        } else if (tatica.equals("Defensiva")) {
            return -5;
        }
        return 0;
    }

    static int bonusDefesa() {
        if (tatica.equals("Defensiva")) {
            return 10;
        } else if (tatica.equals("Ofensiva")) {
            return -5;
        }
        return 0;
    }

    static int media(int[] valores) {
        int soma = 0;
        for (int valor : valores) {
            soma += valor;
        }
        return soma / valores.length;
    }

    static int lerInteiroEntre(String pergunta, int minimo, int maximo) {
        while (true) {
            try {
                int valor = Integer.parseInt(IO.readln(pergunta));
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                IO.println("Escolhe um número entre " + minimo + " e " + maximo + ".");
            } catch (NumberFormatException e) {
                IO.println("Isso não é um número. Tenta outra vez.");
            }
        }
    }
}
