package models;
import java.util.ArrayList;

public class Estrela extends CorpoCeleste{
    private String tipo_espectral;
    private double luminosidade;
    private EstagioEvolutivo estagio_evolutivo;
    private String tipo_estrela;
    private double temperatura;

    public Estrela(String nome,String localizacao_espaco,boolean tem_luz_propria, double massa, double diametro, ArrayList<String> composicao, String orbita, String tipo_espectral, double luminosidade, EstagioEvolutivo estagio_evolutivo, String tipo_estrela, double temperatura) {
        super(nome, localizacao_espaco, tem_luz_propria, massa, diametro, composicao, orbita);
        this.tipo_espectral = tipo_espectral;
        this.luminosidade = luminosidade;
        this.estagio_evolutivo = estagio_evolutivo;
        this.tipo_estrela = tipo_estrela;
        this.temperatura = temperatura;
    }

    public String getTipo_espectral() {
      return this.tipo_espectral;
    }
    public void setTipo_espectral(String value) {
      this.tipo_espectral = value;
    }

    public double getLuminosidade() {
      return this.luminosidade;
    }
    public void setLuminosidade(double value) {
      this.luminosidade = value;
    }

    public EstagioEvolutivo getEstagio_evolutivo() {
      return this.estagio_evolutivo;
    }
    public void setEstagio_evolutivo(EstagioEvolutivo value) {
      this.estagio_evolutivo = value;
    }

    public String getTipo_estrela() {
      return this.tipo_estrela;
    }
    public void setTipo_estrela(String value) {
      this.tipo_estrela = value;
    }

    public double getTemperatura() {
      return this.temperatura;
    }
    public void setTemperatura(double value) {
      this.temperatura = value;
    }


    /** Atualiza o campo tipoEstrela com base em massa e tipoEspectral.
     *  (heurística simples para exemplificar) */
    public void atualizarTipo(){
        double massa = getMassa();
        String novoTipo;

        if (massa < 0.5){
            novoTipo = "Pouco massiva / Anã";
            this.estagio_evolutivo = EstagioEvolutivo.POUCO_MASSIVA;
        } else if (massa < 1.5){
            novoTipo = "Massa intermediária / Sequência principal";
            this.estagio_evolutivo = EstagioEvolutivo.MASSA_INTERMEDIARIA;
        } else {
            novoTipo = "Massiva / Gigante possível";
            this.estagio_evolutivo = EstagioEvolutivo.MASSIVA;
        }
        this.tipo_estrela = novoTipo;
        System.out.println(getNome() + " tipo atualizado para: " + this.tipo_estrela);
    } 

    /** Mostra estimativa de vida restante (heurística simplificada).
         *  Utiliza fórmula aproximada t ~ 1e10 * (M/Msun)^-2.5 anos para tempo de vida na sequência principal. */
    public void mostrarVidaUtil(){
        double massa = getMassa();
        if (massa <=0) {
            System.out.println("Massa inválida para cálculo de vida útil.");
            return;
        }
        double vidaTotalEmAnos = 1e10 * Math.pow(massa, -2.5); // anos
        System.out.printf("%s - estimativa de tempo de vida na sequência principal: %.3e anos%n", getNome(), vidaTotalEmAnos);
    }
    @Override
    public String toString(){
        return "Estrela: "+ super.toString() + String.format("[espectral=%s, lum=%.2f Lsun, estagio=%s, tipo= %s, temperatura= %.2f]", tipo_espectral, luminosidade, estagio_evolutivo, tipo_estrela, temperatura);
    }

}
