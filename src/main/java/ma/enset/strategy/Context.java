package ma.enset.strategy;

/**
 * Contexte : detient une reference vers une abstraction Strategy et lui
 * delegue le traitement. La strategie active peut etre remplacee a tout moment.
 */
public class Context {

    /** Strategie par defaut : le contexte est toujours dans un etat valide. */
    private Strategy strategy = new DefaultStrategy();

    public void setStrategy(Strategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("La strategie ne peut pas etre nulle");
        }
        this.strategy = strategy;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void performOperation() {
        System.out.println("**********************************");
        this.strategy.doOperation();
        System.out.println("===================================");
    }
}
