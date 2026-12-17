package ma.enset.strategy;

public class StrategyImpl1 implements Strategy {
    @Override
    public void doOperation() {
        System.out.println("++++++++++++++++++++++ Strategy 1 ++++++++++++++++++++++++++");
    }
}
