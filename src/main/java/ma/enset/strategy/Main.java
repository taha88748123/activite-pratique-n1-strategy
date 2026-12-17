package ma.enset.strategy;

import java.util.Scanner;

/**
 * Application console : l'utilisateur saisit le nom complet d'une classe
 * d'implementation de Strategy. L'instance est creee par reflexion puis mise
 * en cache, et injectee dans le Context.
 */
public class Main {

    public static void main(String[] args) {
        Context context = new Context();
        StrategyRegistry registry = new StrategyRegistry();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Strategies disponibles :");
            System.out.println("  ma.enset.strategy.DefaultStrategy");
            System.out.println("  ma.enset.strategy.StrategyImpl1");
            System.out.println("  ma.enset.strategy.StrategyImpl2");
            System.out.println("  ma.enset.strategy.StrategyImpl3");
            System.out.println("Tapez 'quitter' pour terminer.");

            while (true) {
                System.out.println("Quelle strategie ?");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String className = scanner.nextLine().trim();
                if (className.equalsIgnoreCase("quitter") || className.equalsIgnoreCase("exit")) {
                    break;
                }
                try {
                    int before = registry.size();
                    Strategy strategy = registry.resolve(className);
                    if (registry.size() > before) {
                        System.out.println("Creation d'un nouvel objet de type " + className);
                    } else {
                        System.out.println("Reutilisation de l'instance en cache pour " + className);
                    }
                    context.setStrategy(strategy);
                    context.performOperation();
                } catch (IllegalArgumentException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
        }
        System.out.println("Fin du programme.");
    }
}
