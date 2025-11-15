package br.com.joaocarloslima.model;

import br.com.joaocarloslima.App;
import javafx.scene.image.ImageView;

public class Tiro extends Asset {

    private int poder;

    public Tiro(int x, int y, int velocidade, Direcao direcao, int poder) {

        super(x, y, velocidade, direcao);
        this.poder = poder;

        String path = "/br/com/joaocarloslima/images/laser/laser" + poder + ".png";

        ImageView imagemTiro = new ImageView(App.class.getResource(path).toString());

        super.setImagem(imagemTiro);

    }

    public int getPoder() {
        return poder;
    }
    
}
