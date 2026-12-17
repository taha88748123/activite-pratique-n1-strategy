package ma.enset.strategy;

public class DefaultStrategy implements Strategy {
    @Override
    public void doOperation() {
        System.out.println("++++++++++++++++++++++ Default Strategy ++++++++++++++++++++++++++");
    }
}
