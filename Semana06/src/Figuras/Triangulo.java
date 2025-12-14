package figuras;

import interfaces.Dibujable;
import interfaces.Redimensionable;

public class Triangulo extends Figura implements Dibujable, Redimensionable {
    private double base;
    private double altura;

    public Triangulo(String color, double x, double y, double base, double altura) {
        super(color, x, y);
        this.base = base;
        this.altura = altura;
    }

    // Implementación de métodos abstractos
    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        // Aproximación para triángulo equilátero
        return base * 3;
    }

    @Override
    public String obtenerInfo() {
        return String.format("Triángulo [Color: %s, Base: %.2f, Altura: %.2f, Pos: (%.1f, %.1f)]",
                color, base, altura, posicionX, posicionY);
    }

    // Implementación de Dibujable
    @Override
    public void dibujar() {
        System.out.println("🔺 Dibujando triángulo " + color + " en (" + posicionX + ", " + posicionY + ")");
    }

    @Override
    public void borrar() {
        System.out.println("⚪ Borrando triángulo");
    }

    @Override
    public void cambiarColor(String nuevoColor) {
        this.color = nuevoColor;
        System.out.println("Triángulo cambiado a color " + nuevoColor);
    }

    // Implementación de Redimensionable
    @Override
    public void escalar(double factor) {
        this.base *= factor;
        this.altura *= factor;
        System.out.println("Triángulo escalado. Nueva base: " + base + ", altura: " + altura);
    }

    @Override
    public void ajustarTamanio(double nuevoTamanio) {
        this.base = nuevoTamanio;
        this.altura = nuevoTamanio;
        System.out.println("Tamaño ajustado a: " + nuevoTamanio);
    }
}