public class Number {

    public double x;
    public double y;

    public Number(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void one() throws MessageException {
        if (y == 0) {
            throw new MessageException("Знаменатель не может быть равен 0.");
        } else {
            double a = 2 * x / y;
            System.out.println("Ответ: " + a);
        }
    }
}
