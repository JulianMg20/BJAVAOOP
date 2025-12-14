package figuras;

import interfaces.Dibujable;
import interfaces.Redimensionable;
import interfaces.Rotable;

public class Rectangulo extends Figura implements Dibujable, Redimensionable, Rotable {
    private double ancho;
    private double alto;
    private double angulo;

    public Rectangulo(String color, double x, double y, double ancho, double alto) {
        super(color, x, y);
        this.ancho = ancho;
        this.alto = alto;
        this.angulo = 0;
    }

    // Implementación de métodos abstractos
    @Override
    public double calcularArea() {
        return ancho * alto;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (ancho + alto);
    }

    @Override
    public String obtenerInfo() {
        return String.format("Rectángulo [Color: %s, %dx%d, Pos: (%.1f, %.1f), Ángulo: %.0f°]",
                color, (int)ancho, (int)alto, posicionX, posicionY, angulo);
    }

    // Implementación de Dibujable
    @Override
    public void dibujar() {
        System.out.println("🟦 Dibujando rectángulo " + color + " en (" + posicionX + ", " + posicionY + ")");
    }

    @Override
    public void borrar() {
        System.out.println("⬜ Borrando rectángulo");
    }

    @Override
    public void cambiarColor(String nuevoColor) {
        this.color = nuevoColor;
        System.out.println("Rectángulo cambiado a color " + nuevoColor);
    }

    // Implementación de Redimensionable
    @Override
    public void escalar(double factor) {
        this.ancho *= factor;
        this.alto *= factor;
        System.out.println("Rectángulo escalado. Nuevo tamaño: " + ancho + "x" + alto);
    }

    @Override
    public void ajustarTamanio(double nuevoAncho) {
        this.ancho = nuevoAncho;
        this.alto = nuevoAncho;
        System.out.println("Tamaño ajustado a: " + nuevoAncho + "x" + nuevoAncho);
    }

    // Implementación de Rotable
    @Override
    public void rotar(double grados) {
        this.angulo = (this.angulo + grados) % 360;
        System.out.println("Rectángulo rotado " + grados + "°. Ángulo actual: " + angulo + "°");
    }

    @Override
    public double obtenerAngulo() {
        return angulo;
    }
}