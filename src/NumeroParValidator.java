public class NumeroParValidator {

    // Método que lanza excepción si el número es impar
    public static void verificarNumeroPar(int numero) throws Exception {
        if (numero % 2 != 0) {
            throw new Exception("El número es impar. Solo se permiten números pares.");
        }
    }

    public static void main(String[] args) {
        try {
            verificarNumeroPar(5);  // Cambia este valor para probar
            System.out.println("El número es par.");
        } catch (Exception e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }
    }
}
