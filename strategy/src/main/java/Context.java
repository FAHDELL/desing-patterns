public class Context {

    private Strategy strategy = new DefaultStrategyImpl();

    public  void appStrategy(){

        System.out.println("**********************");
        strategy.perform();
        System.out.println("**********************");
    }

    public  void setStrategy(Strategy strategy){
        this.strategy = strategy;
    }

}
