package models;

import java.util.ArrayList;

public class Asteroide extends CorpoCeleste{
    private String tipo_orbital;
    private String grupo_orbital;
    private boolean eh_perigoso;


    public Asteroide(String nome,String localizacao_espaco,boolean tem_luz_propria, double massa, double diametro, ArrayList<String> composicao, String orbita,String tipo_orbital, String grupo_orbital, boolean eh_perigoso) {
        super(nome, localizacao_espaco, tem_luz_propria, massa, diametro, composicao, grupo_orbital);
        this.tipo_orbital = tipo_orbital;
        this.grupo_orbital = grupo_orbital;
        this.eh_perigoso = eh_perigoso;
    }

    public String getTipo_orbital() {
      return this.tipo_orbital;
    }
    public void setTipo_orbital(String value) {
      this.tipo_orbital = value;
    }

    public String getGrupo_orbital() {
      return this.grupo_orbital;
    }
    public void setGrupo_orbital(String value) {
      this.grupo_orbital = value;
    }

    public boolean getEh_perigoso() {
      return this.eh_perigoso;
    }
    public void setEh_perigoso(boolean value) {
      this.eh_perigoso = value;
    }

   /** Verifica critérios simples para ser perigoso.
     *  Heurística de exemplo: se pertence ao grupo "Apollo" ou "Aten" marcamos como potencialmente perigoso. */
    public void verificarPerigo(){
        boolean perigoso = false;
        String g = grupo_orbital == null ? "" : grupo_orbital.toLowerCase();

        String tipo = tipo_orbital == null ? "" : tipo_orbital.toLowerCase();

        if (g.contains("apollo") || g.contains("aten") || tipo.contains("apollo") || tipo.contains("aten")) {
            perigoso = true;
        }

        this.eh_perigoso = perigoso;
        if(perigoso) {
            System.out.println("ALERTA: " + getNome() +" foi classsificada como perigoso para a Terra!");
        } else {
            System.out.println(getNome() + " não parece apresentar nenhum risco com base nos criterios avaliados.");
        }
    } 

    @Override
    public String toString(){
        return "Asteroide: " + super.toString() + String.format(" [tipoOrbital=%s, grupo=%s, perigoso=%s]", tipo_orbital, grupo_orbital, eh_perigoso);
    }

}
