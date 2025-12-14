package implentaciones;

// Clase ABSTRACTA: no se puede crear objetos de tipo Figura directamente
public abstract class Figura {
    protected String color;
    protected double posicionX;
    protected double posicionY;

    public Figura(String color, double x, double y) {
        this.color = color;
        this.posicionX = x;
        this.posicionY = y;
    }

    // Método concreto (todas las figuras lo heredan)
    public void mover(double nuevaX, double nuevaY) {
        this.posicionX = nuevaX;
        this.posicionY = nuevaY;
        System.out.println("Figura movida a (" + nuevaX + ", " + nuevaY + ")");
    }

    // Métodos ABSTRACTOS (cada figura DEBE implementarlos)
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
    public abstract String obtenerInfo();

    // Getters
    public String getColor() { return color; }
    public double getPosicionX() { return posicionX; }
    public double getPosicionY() { return posicionY; }
}