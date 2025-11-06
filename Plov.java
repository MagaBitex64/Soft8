public class Plov implements Food{
    String name ="Plov";
    int price = 1200;
    @Override
    public void accept(Visitor visitor)
    {
        visitor.visit(this);
    }
    public int getPrice() {
        return price;
    }
}
