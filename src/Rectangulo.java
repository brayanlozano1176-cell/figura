public class Rectangulo extends Figura {
    private int base;
    private int altura;

    public Rectangulo(int base, int altura) {
        super("Rectangulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
    
}
