package interfaces;

public interface Dibujable {
    // Métodos que DEBEN implementar las clases
    void dibujar();
    void borrar();
    void cambiarColor(String nuevoColor);
}