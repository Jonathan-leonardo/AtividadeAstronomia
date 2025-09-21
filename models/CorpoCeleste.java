package models;

import java.util.ArrayList;

public abstract class CorpoCeleste {
    private String nome;
    private String localizacao_espaco;
    private Boolean tem_luz_propria;
    private double massa;
    private double diametro;
    private ArrayList<String> composicao;
    private String orbita;

    public CorpoCeleste(String nome, String localizacao_espaco, Boolean tem_luz_propria, double massa, double diametro, ArrayList<String> composicao, String orbita) {
        this.nome = nome;
        this.localizacao_espaco = localizacao_espaco;
        this.tem_luz_propria = tem_luz_propria;
        this.massa = massa;
        this.diametro = diametro;
        this.composicao = composicao;
        this.orbita = orbita;
    }    
    

    public String getNome() {
      return this.nome;
    }
    public void setNome(String value) {
      this.nome = value;
    }

    public String getLocalizacao_espaco() {
      return this.localizacao_espaco;
    }
    public void setLocalizacao_espaco(String value) {
      this.localizacao_espaco = value;
    }

    public Boolean getTem_luz_propria() {
      return this.tem_luz_propria;
    }
    public void setTem_luz_propria(Boolean value) {
      this.tem_luz_propria = value;
    }

    public double getMassa() {
      return this.massa;
    }
    public void setMassa(double value) {
      this.massa = value;
    }

    public double getDiametro() {
      return this.diametro;
    }
    public void setDiametro(double value) {
      this.diametro = value;
    }

    public ArrayList<String> getComposicao() {
      return this.composicao;
    }
    public void setComposicao(ArrayList<String> value) {
      this.composicao = value;
    }

    public String getOrbita() {
      return this.orbita;
    }
    public void setOrbita(String value) {
      this.orbita = value;
    }

    @Override
    public String toString(){
        return String.format("%s [local: %s, luzPropria: %b, massa: %.4f, diametro: %.4f, composicao: %s, orbita: %s]", nome, localizacao_espaco, tem_luz_propria, massa, diametro, composicao, orbita);
    }
}
