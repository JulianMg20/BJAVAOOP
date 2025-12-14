# POLIMORFISMO - Documentación

**Estudiante:** Juian Esneyder Machado Garzon
**Programa:** SENA, JAVAOPP
**Ficha:** 32289773B
**Fecha:** Noviembre 2025

---

## 1. SOBRECARGA (Overloading)

### Métodos Sobrecargados

En la clase `GestorProductos` tenemos 3 métodos con el **mismo nombre** pero **diferentes parámetros**:

```java
// Método 1: Buscar por código
public Producto buscar(String codigo)

// Método 2: Buscar por rango de precio
public ArrayList<Producto> buscar(double precioMin, double precioMax)

// Método 3: Buscar por nombre
public ArrayList<Producto> buscar(String nombre, boolean buscarPorNombre)
```

### Justificación

**¿Por qué tiene sentido en un sistema de productos?**

- Los usuarios necesitan buscar productos de **diferentes formas**
- A veces saben el código exacto: `buscar("P001")`
- Otras veces buscan por rango de precio: `buscar(20.0, 50.0)`
- O buscan por nombre: `buscar("Laptop", true)`

**Ventaja:** Usar el mismo nombre `buscar()` es más **intuitivo** que tener `buscarPorCodigo()`, `buscarPorPrecio()`, `buscarPorNombre()`. El usuario solo recuerda "buscar" y Java decide cuál usar según los parámetros.

---

## 2. SOBRESCRITURA (Overriding)

### Métodos Sobrescritos

En el sistema de pagos, la clase padre `Pago` tiene métodos que cada subclase **modifica** con `@Override`:

```java
@Override
public boolean procesarPago(double monto)

@Override
public String getInfo()
```

### Tabla Comparativa

| Método | Clase Padre (`Pago`) | Subclase 1 (`Tarjeta`) | Subclase 2 (`PayPal`) |
|--------|----------------------|------------------------|----------------------|
| `procesarPago()` | Verifica saldo y descuenta | Verifica saldo y descuenta | Verifica saldo y descuenta |
| `getInfo()` | return titular + saldo | return "Tarjeta *" + numero + titular + saldo | return "PayPal " + email + titular + saldo |

**Diferencias:**
- Aunque `procesarPago()` hace lo mismo en todos, está disponible para que las subclases lo modifiquen si necesitan validaciones especiales
- `getInfo()` **SÍ cambia** en cada subclase para mostrar información específica (número de tarjeta vs email)

---

## 3. POLIMORFISMO DINÁMICO (Dynamic Binding)

### Ejemplo de Código

```java
// ArrayList POLIMÓRFICO: tipo padre guarda objetos hijos
ArrayList<Vehiculo> flota = new ArrayList<>();

flota.add(new Auto("Toyota", "Corolla", 4));
flota.add(new Moto("Yamaha", "R15", 150));
flota.add(new Camion("Volvo", "FH16", 25.0));

// DYNAMIC BINDING: Java decide qué método usar en tiempo de ejecución
for (Vehiculo v : flota) {
    v.acelerar();  // ← Cada vehículo acelera DIFERENTE
}
```

**Salida:**
```
🚗 El auto Toyota Corolla acelera suavemente
🏍️ La moto Yamaha R15 acelera rápidamente
🚚 El camión Volvo FH16 acelera lentamente
```

### Explicación: ¿Cómo funciona?

1. **Declaración:** La lista es de tipo `Vehiculo` (padre)
2. **Objetos reales:** Guardamos `Auto`, `Moto`, `Camion` (hijos)
3. **En tiempo de ejecución:** Cuando llamamos `v.acelerar()`, Java:
    - Revisa qué tipo de objeto es **REALMENTE** `v`
    - Si es `Auto` → ejecuta `acelerar()` de Auto
    - Si es `Moto` → ejecuta `acelerar()` de Moto
    - Si es `Camion` → ejecuta `acelerar()` de Camion

**Esto se llama "enlace dinámico" porque la decisión se toma cuando el programa CORRE, no cuando se escribe.**

---

## 4. BENEFICIOS DEL POLIMORFISMO

### ¿Qué ventajas obtienes?

✅ **Código más flexible:**
Puedo agregar nuevos tipos de vehículos (Bicicleta, Avión) sin cambiar el código que los procesa.

✅ **Menos repetición:**
Un solo bucle procesa todos los vehículos, no necesito un bucle para autos, otro para motos, etc.

✅ **Más fácil de mantener:**
Si necesito agregar una función nueva (ejemplo: `estacionar()`), solo la agrego en cada clase y automáticamente funciona en todos los bucles.

✅ **Código más limpio:**
No necesito `if-else` gigantes preguntando "¿es Auto? ¿es Moto? ¿es Camion?".

### ¿Qué sería difícil SIN polimorfismo?

❌ **Necesitarías listas separadas:**
```java
ArrayList<Auto> autos = new ArrayList<>();
ArrayList<Moto> motos = new ArrayList<>();
ArrayList<Camion> camiones = new ArrayList<>();
```

❌ **Código repetitivo:**
```java
// Procesar autos
for (Auto a : autos) {
    a.acelerar();
}
// Procesar motos
for (Moto m : motos) {
    m.acelerar();
}
// Procesar camiones
for (Camion c : camiones) {
    c.acelerar();
}
```

❌ **Difícil agregar nuevos tipos:**
Cada vez que agregas un nuevo vehículo, tienes que modificar TODAS las funciones que procesan vehículos.

❌ **Código con muchos `if-else`:**
```java
if (vehiculo.getTipo().equals("Auto")) {
    // código para auto
} else if (vehiculo.getTipo().equals("Moto")) {
    // código para moto
} else if (vehiculo.getTipo().equals("Camion")) {
    // código para camion
}
```

---

## CONCLUSIÓN

El polimorfismo nos permite:
- Escribir **menos código**
- Hacer el código **más flexible**
- **Agregar nuevas funcionalidades** fácilmente
- Mantener el código **organizado y limpio**

Es una de las características más poderosas de la Programación Orientada a Objetos (POO).