package com.jogo;

import java.util.ArrayList;
import java.util.Collections;

public class OperacoesDoJogo {
    ArrayList<String> valoresDosBotoes = new ArrayList<>(); //armazena os valores embaralhados a serem atribuídos aos textos dos botões

    private int pontuacao;

    public OperacoesDoJogo() {
        this.pontuacao = 0;

        embaralhaNumeros();
    }

    public void embaralhaNumeros () {

        //Adiciona os valores duplicados no ArrayList e depois os embaralha
        for (int i=1; i <= 30; i++){
            valoresDosBotoes.add(String.valueOf(i));
            valoresDosBotoes.add(String.valueOf(i));
        }
        Collections.shuffle(valoresDosBotoes); //embaralha as posições
    }

    public String valorBotaoEspecifico (int posicao) {
        return this.valoresDosBotoes.get(posicao);
    }

    public boolean comparaValores (int primeiraPosicao, int segundaPosicao){
        return this.valoresDosBotoes.get(primeiraPosicao).equals(valoresDosBotoes.get(segundaPosicao));
    }

    public boolean isVenceu () {
        return this.pontuacao == 30;
    }

    public void limpa () {
        embaralhaNumeros();
        this.pontuacao = 0;
    }

    //Getters
    public ArrayList<String> getValoresDosbotoes() {
        return valoresDosBotoes;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    //Setters
    public void setValoresDosbotoes(ArrayList<String> valoresDosbotoes) {
        this.valoresDosBotoes = valoresDosbotoes;
    }
    public void setPontuacao(int pontuacao) {
        this.pontuacao = pontuacao;
    }
}
