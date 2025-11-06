public class Discount implements Visitor{
    @Override
    public void visit(Lagman lagman)
    {
        System.out.println("Total price of lagman after discount "+lagman.getPrice()*0.9);
    }
    @Override
    public void visit(Potato potato)
    {
        System.out.println("Total price of potato after discount "+potato.getPrice()*0.85);
    }
    @Override
    public void visit(Plov plov)
    {
        System.out.println("Total price of plov after discount "+plov.getPrice()*0.8);
    }
}
