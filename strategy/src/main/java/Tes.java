public class Tes {
    public static void main(String [] args){
        Context context = new Context();
        context.appStrategy();

        System.out.println("-----------------");

        context.setStrategy(new StrategyImpl1());
        context.appStrategy();
        System.out.println("-----------------");

        context.setStrategy(new StrategyImpl2());
        context.appStrategy();
        System.out.println("-----------------");

        context.setStrategy(new StrategyImpl5());
        context.appStrategy();
    }
}
