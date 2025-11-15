package br.com.joaocarloslima.model;

public class Nave extends Asset {

    public Nave(int x, int y, int velocidade, Direcao direcao) {

        super(x, y, velocidade, direcao);

    }

    @Override
    public void mover() {

        super.mover();

        if (getX() < 0)
            this.setX(0);

        if (getX() > 640 - 50)
        this.setX(640 - 50);

    }
    
}
