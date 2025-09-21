package models;

import java.util.ArrayList;

public class Planeta extends CorpoCeleste {
    private int qtd_luas;
    private boolean tem_aneis;
    private boolean tem_vida;
    private String sistema;

    public Planeta(String nome, String localizacao_espaco, Boolean tem_luz_propria, double massa, double diametro, ArrayList<String> composicao, String orbita, int qtd_luas, boolean tem_aneis, boolean tem_vida, String sistema) {
        super(nome, localizacao_espaco, tem_luz_propria, massa, diametro, composicao, orbita);
        this.qtd_luas = qtd_luas;
        this.tem_aneis = tem_aneis;
        this.tem_vida = tem_vida;
        this.sistema = sistema;
    }


    public int getQtd_luas() {
      return this.qtd_luas;
    }
    public void setQtd_luas(int value) {
      this.qtd_luas = value;
    }

    public boolean getTem_aneis() {
      return this.tem_aneis;
    }
    public void setTem_aneis(boolean value) {
      this.tem_aneis = value;
    }

    public boolean getTem_vida() {
      return this.tem_vida;
    }
    public void setTem_vida(boolean value) {
      this.tem_vida = value;
    }

    public String getSistema() {
      return this.sistema;
    }
    public void setSistema(String value) {
      this.sistema = value;
    }

    @Override
    public String toString() {
        return "Planeta: " + super.toString() + String.format(" [luas=%d, aneis=%b, vida=%b, sistema=%s]",
                qtd_luas, tem_aneis, tem_vida, sistema);
    }
}
