public class tienda {

    // 1. Declarar el método
    public static double calcularTotal(double precio, int cantidad) {
        // 2. Recibe dos parámetros: precio y cantidad
        // 3. Realiza el cálculo
        double total = precio * cantidad;
        // 4. Retorna el resultado
        return total;
    }

    // 5. Método main para ejecutar el programa
    public static void main(String[] args) {
        double precio = 10.0;   // precio del producto
        int cantidad = 3;       // cantidad comprada

        // Llamada al método
        double resultado = calcularTotal(precio, cantidad);

        // Mostrar el resultado en consola
        System.out.println("El total de la compra es: $" + resultado);
    }
}