public class Potato implements Food{
    String name = "potato";
    int price = 1000;
    @Override
    public void accept(Visitor visitor)
    {
        visitor.visit(this);
    }
    public int getPrice() {
        return price;
    }
}
