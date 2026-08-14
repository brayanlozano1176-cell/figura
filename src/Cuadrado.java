public class Cuadrado extends Figura{
    private int lado;

    public Cuadrado(int lado) {
        super("Cuadrado");
        this.lado = lado;
    }

    @Override
    public double area() {
        return lado * lado;
    }
}