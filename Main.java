import models.Planeta;
import models.Estrela;
import models.Asteroide;
import models.EstagioEvolutivo;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // --- Planetas (dados aproximados) ---
        Planeta terra = new Planeta(
                "Terra",
                "Sistema Solar - Terra",
                false, // não produz luz própria
                1.0,   // massa relativa
                12742, // diâmetro em km
                new ArrayList<>(Arrays.asList("rochas", "metais", "agua")),
                "Sol",
                1,
                false,
                true,
                "Sistema Solar"
        );

        Planeta marte = new Planeta(
                "Marte",
                "Sistema Solar - Marte",
                false,
                0.107,
                6779,
                new ArrayList<>(Arrays.asList("rochas", "ferro", "gelo")),
                "Sol",
                2,
                false,
                false,
                "Sistema Solar"
        );

        // --- Estrelas ---
        Estrela sol = new Estrela(
                "Sol",
                "Braço de Órion, Via Láctea",
                true,
                1.0,   // massas solares
                1_392_700,
                new ArrayList<>(Arrays.asList("hidrogênio", "hélio")),
                "Centro Galáctico",
                "G2V",
                1.0,
                EstagioEvolutivo.MASSA_INTERMEDIARIA,
                "Anã Amarela",
                5778
        );

        Estrela sirius = new Estrela(
                "Sirius A",
                "Constelação de Cão Maior",
                true,
                2.063,
                2_400_000,
                new ArrayList<>(Arrays.asList("hidrogênio", "hélio")),
                "Centro Galáctico",
                "A1V",
                25.4,
                EstagioEvolutivo.MASSIVA,
                "Estrela branca",
                9940
        );

        // --- Asteroides ---
        Asteroide apophis = new Asteroide(
                "99942 Apophis",
                "Órbita próximo à Terra",
                false,
                2.7e10,
                0.37, // km
                new ArrayList<>(Arrays.asList("rochas", "metal")),
                "Sol",
                "Apollo",
                "PHA",
                false
        );

        Asteroide bennu = new Asteroide(
                "101955 Bennu",
                "Órbita próximo à Terra",
                false,
                7.329e10,
                0.492,
                new ArrayList<>(Arrays.asList("carbonáceo", "rochas")),
                "Sol",
                "Apollo",
                "PHA",
                false
        );

        // --- Testes ---
        System.out.println("=== Planetas ===");
        System.out.println(terra);
        System.out.println(marte);

        System.out.println("\n=== Estrelas (antes de atualizar tipo) ===");
        System.out.println(sol);
        System.out.println(sirius);

        System.out.println("\n === Asteroides ===");
        System.out.println(apophis);
        System.out.println(bennu);

        System.out.println("\nAtualizando tipo das estrelas e mostrando vida útil:");
        sol.atualizarTipo();
        sol.mostrarVidaUtil();

        sirius.atualizarTipo();
        sirius.mostrarVidaUtil();

        System.out.println("\n=== Asteroides (verificando perigo) ===");
        apophis.verificarPerigo();
        System.out.println(apophis);

        bennu.verificarPerigo();
        System.out.println(bennu);
    }
}
