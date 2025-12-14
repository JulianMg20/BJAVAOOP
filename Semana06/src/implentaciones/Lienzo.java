package implementaciones;

import figuras.Figura;
import interfaces.Dibujable;
import interfaces.Redimensionable;
import java.util.ArrayList;

public class Lienzo {
    private ArrayList<Figura> figuras;
    private String nombreLienzo;

    public Lienzo(String nombre) {
        this.nombreLienzo = nombre;
        this.figuras = new ArrayList<>();
    }

    public void agregarFigura(Figura figura) {
        figuras.add(figura);
        System.out.println("✓ Figura agregada al lienzo");
    }

    public void dibujarTodo() {
        System.out.println("\n========== LIENZO: " + nombreLienzo + " ==========");
        for (Figura figura : figuras) {
            if (figura instanceof Dibujable) {
                ((Dibujable) figura).dibujar();
            }
        }
    }

    public void mostrarInformacion() {
        System.out.println("\n--- Información de Figuras ---");
        for (Figura figura : figuras) {
            System.out.println(figura.obtenerInfo());
            System.out.println("  Área: " + figura.calcularArea());
            System.out.println("  Perímetro: " + figura.calcularPerimetro());
        }
    }

    public void escalarTodo(double factor) {
        System.out.println("\n--- Escalando todas las figuras ---");
        for (Figura figura : figuras) {
            if (figura instanceof Redimensionable) {
                ((Redimensionable) figura).escalar(factor);
            }
        }
    }

    public int contarFiguras() {
        return figuras.size();
    }
}