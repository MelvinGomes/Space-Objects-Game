package br.com.joaocarloslima.model;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class Jogo {

    public Nave nave;

    public List<Asset> assets = new CopyOnWriteArrayList<>();

    private int pontos;

    private int nivel;

    public Jogo() {
        this.pontos = 0;
        this.nivel = 1;

        nave = new Nave(280, 400, 10, Direcao.DIREITA);
        assets.add(nave);
    }

    public Tiro atirar() {
        
        Tiro tiro = new Tiro (nave.getX() + 15, nave.getY(), 10, Direcao.CIMA, nivel);
        assets.add(tiro);
        return tiro;

    }

    public Meteoro criarMeteoro() {

        Meteoro meteoro = new Meteoro(new Random().nextInt(641-50), 0, 5 , Direcao.BAIXO);
        assets.add(meteoro);
        return meteoro;

    }

    public void pontuar() {

        this.pontos++;
        if (this.pontos % 10 == 0 && this.nivel < 4) {
            this.nivel++;   
        }

    }


    // getters

    public int getPontos() {
        return pontos;
    }

    public int getNivel() {
        return nivel;
    }

}
