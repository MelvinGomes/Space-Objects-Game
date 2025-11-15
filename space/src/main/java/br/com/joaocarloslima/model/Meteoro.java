package br.com.joaocarloslima.model;

import java.util.Random;
import br.com.joaocarloslima.App;
import javafx.scene.image.ImageView;

public class Meteoro extends Asset {

    private int poder;

    public Meteoro(int x, int y, int velocidade, Direcao direcao) {

        super(x, y, velocidade, direcao);

        int tamanho = new Random().nextInt(8) + 1;

        this.poder = tamanho;

        this.setVelocidade(9 - tamanho);

        String path = "/br/com/joaocarloslima/images/meteoro/meteoro" + tamanho + ".png";

        ImageView imagemMeteoro = new ImageView(App.class.getResource(path).toString());

        super.setImagem(imagemMeteoro);

    }

    public void tomarTiro(Tiro tiro) {
        this.poder -= tiro.getPoder();
    }

    public int getPoder() {
        return this.poder;
    }
    
}
