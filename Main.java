public class Main {
    public static void main(String[] args) {
        Food p = new Plov();
        Food l = new Lagman();
        Food po = new Potato();
        Visitor dv = new Discount();

        p.accept(dv);
        l.accept(dv);
        po.accept(dv);

    }
}