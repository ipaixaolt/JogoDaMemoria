package com.controllers;

import com.jogo.OperacoesDoJogo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.GridPane;

import java.net.URL;

import java.util.ResourceBundle;

public class TabuleiroController implements Initializable {
    private static boolean primeiroBotaoSelecionado = false; //Fará o controle para armazenar a posição do botão selecionado
    //As posições são armazenadas na ordem: linha, coluna
    private static int posicaoPrimeiroBotao = -1; //Posição do 1o botão selecionado
    private static int posicaoSegundoBotao = -1; //Posição do 2o botão selecionado

    private ToggleButton[] botoes;
    private OperacoesDoJogo operacoesDoJogo = new OperacoesDoJogo();


    @FXML
    private ToggleButton botao1;
    @FXML
    private ToggleButton botao2;
    @FXML
    private ToggleButton botao3;
    @FXML
    private ToggleButton botao4;
    @FXML
    private ToggleButton botao5;
    @FXML
    private ToggleButton botao6;
    @FXML
    private ToggleButton botao7;
    @FXML
    private ToggleButton botao8;
    @FXML
    private ToggleButton botao9;
    @FXML
    private ToggleButton botao10;
    @FXML
    private ToggleButton botao11;
    @FXML
    private ToggleButton botao12;
    @FXML
    private ToggleButton botao13;
    @FXML
    private ToggleButton botao14;
    @FXML
    private ToggleButton botao15;
    @FXML
    private ToggleButton botao16;
    @FXML
    private ToggleButton botao17;
    @FXML
    private ToggleButton botao18;
    @FXML
    private ToggleButton botao19;
    @FXML
    private ToggleButton botao20;
    @FXML
    private ToggleButton botao21;
    @FXML
    private ToggleButton botao22;
    @FXML
    private ToggleButton botao23;
    @FXML
    private ToggleButton botao24;
    @FXML
    private ToggleButton botao25;
    @FXML
    private ToggleButton botao26;
    @FXML
    private ToggleButton botao27;
    @FXML
    private ToggleButton botao28;
    @FXML
    private ToggleButton botao29;
    @FXML
    private ToggleButton botao30;
    @FXML
    private ToggleButton botao31;
    @FXML
    private ToggleButton botao32;
    @FXML
    private ToggleButton botao33;
    @FXML
    private ToggleButton botao34;
    @FXML
    private ToggleButton botao35;
    @FXML
    private ToggleButton botao36;
    @FXML
    private ToggleButton botao37;
    @FXML
    private ToggleButton botao38;
    @FXML
    private ToggleButton botao39;
    @FXML
    private ToggleButton botao40;
    @FXML
    private ToggleButton botao41;
    @FXML
    private ToggleButton botao42;
    @FXML
    private ToggleButton botao43;
    @FXML
    private ToggleButton botao44;
    @FXML
    private ToggleButton botao45;
    @FXML
    private ToggleButton botao46;
    @FXML
    private ToggleButton botao47;
    @FXML
    private ToggleButton botao48;
    @FXML
    private ToggleButton botao49;
    @FXML
    private ToggleButton botao50;
    @FXML
    private ToggleButton botao51;
    @FXML
    private ToggleButton botao52;
    @FXML
    private ToggleButton botao53;
    @FXML
    private ToggleButton botao54;
    @FXML
    private ToggleButton botao55;
    @FXML
    private ToggleButton botao56;
    @FXML
    private ToggleButton botao57;
    @FXML
    private ToggleButton botao58;
    @FXML
    private ToggleButton botao59;
    @FXML
    private ToggleButton botao60;
    @FXML
    private Button botaoNovo;
    @FXML
    private Button botaoSair;
    @FXML
    private GridPane gridPaneBotoes;
    @FXML
    private Label pontuacaoLabel;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        botoes = new ToggleButton[]{
                botao1, botao2, botao3, botao4, botao5, botao6, botao7, botao8, botao9, botao10,
                botao11, botao12, botao13, botao14, botao15, botao16, botao17, botao18, botao19, botao20,
                botao21, botao22, botao23, botao24, botao25, botao26, botao27, botao28, botao29, botao30,
                botao31, botao32, botao33, botao34, botao35, botao36, botao37, botao38, botao39, botao40,
                botao41, botao42, botao43, botao44, botao45, botao46, botao47, botao48, botao49, botao50,
                botao51, botao52, botao53, botao54, botao55, botao56, botao57, botao58, botao59, botao60
        };

    }

    @FXML
    private void handlerBotao(ActionEvent event) {
        Button botaoEvento = (Button) event.getSource();

        if (botaoEvento.equals(botaoSair))
            System.exit(1);
        else if (botaoEvento.equals(botaoNovo))
            reiniciaJogo();
    }

    @FXML
    private void handlerBotaoTabuleiro(ActionEvent event) {
        ToggleButton botaoEvento = (ToggleButton) event.getSource();

        //Verifica qual botão do tabuleiro foi acionado e se ele foi o primeiro botão
        for (int i = 0; i < botoes.length; i++)
            if (botoes[i].equals(botaoEvento)) {
                botoes[i].setDisable(true);
                botoes[i].setText(operacoesDoJogo.valorBotaoEspecifico(i));
                if (!primeiroBotaoSelecionado) {
                    primeiroBotaoSelecionado = true;
                    posicaoPrimeiroBotao = i;

                } else {
                    posicaoSegundoBotao = i;
                    compararBotoes();
                }
            }
    }

    private void compararBotoes() {
        if (!operacoesDoJogo.comparaValores(posicaoPrimeiroBotao, posicaoSegundoBotao)) {
            //Retornará os botões para o estado inicial caso os botões não formem um par
            botoes[posicaoPrimeiroBotao].setText("?");
            botoes[posicaoSegundoBotao].setDisable(false);

            botoes[posicaoSegundoBotao].setText("?");
            botoes[posicaoPrimeiroBotao].setDisable(false);

        } else {
            //Atualiza a pontuação e verifica se o jogo acabou caso os botões formem um par
            operacoesDoJogo.setPontuacao(operacoesDoJogo.getPontuacao() + 1);
            pontuacaoLabel.setText("Você tem: " + operacoesDoJogo.getPontuacao() + " pontos");
        }

        botoes[posicaoPrimeiroBotao].setSelected(false);
        botoes[posicaoSegundoBotao].setSelected(false);

        primeiroBotaoSelecionado = false;
        posicaoPrimeiroBotao = -1;
        posicaoSegundoBotao = -1;

        verificarFimDeJogo();
    }

    private void verificarFimDeJogo() {
        if (operacoesDoJogo.isVenceu()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Vitória");
            alert.setHeaderText("PARABÉNS! Você venceu!");

            alert.show();
            reiniciaJogo();
        }
    }

    private void reiniciaJogo() {
        operacoesDoJogo.limpa();
        pontuacaoLabel.setText("Você tem: " + operacoesDoJogo.getPontuacao() + " pontos");

        for (ToggleButton botao : botoes) {
            botao.setText("?");
            botao.setDisable(false);
            botao.setSelected(false);
        }
    }

}
