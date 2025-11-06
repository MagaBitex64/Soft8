public class Lagman implements Food{
    String name = "lagman";
    int price = 1400;
    @Override
    public void accept(Visitor visitor)
    {
        visitor.visit(this);
    }

    public int getPrice() {
        return price;
    }
}
