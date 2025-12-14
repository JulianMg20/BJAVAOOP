package figuras;

import interfaces.Dibujable;
import interfaces.Redimensionable;

public class Circulo extends Figura implements Dibujable, Redimensionable {
    private double radio;

    public Circulo(String color, double x, double y, double radio) {
        super(color, x, y);
        this.radio = radio;
    }

    // Implementación de métodos abstractos de Figura
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public String obtenerInfo() {
        return String.format("Círculo [Color: %s, Radio: %.2f, Pos: (%.1f, %.1f)]",
                color, radio, posicionX, posicionY);
    }

    // Implementación de Dibujable
    @Override
    public void dibujar() {
        System.out.println("🔵 Dibujando círculo " + color + " en (" + posicionX + ", " + posicionY + ")");
    }

    @Override
    public void borrar() {
        System.out.println("⚪ Borrando círculo");
    }

    @Override
    public void cambiarColor(String nuevoColor) {
        this.color = nuevoColor;
        System.out.println("Círculo cambiado a color " + nuevoColor);
    }

    // Implementación de Redimensionable
    @Override
    public void escalar(double factor) {
        this.radio *= factor;
        System.out.println("Círculo escalado. Nuevo radio: " + radio);
    }

    @Override
    public void ajustarTamanio(double nuevoRadio) {
        this.radio = nuevoRadio;
        System.out.println("Radio ajustado a: " + nuevoRadio);
    }
}