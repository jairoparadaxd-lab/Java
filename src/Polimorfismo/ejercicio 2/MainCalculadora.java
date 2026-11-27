public class MainCalculadora {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        // Sobrecargas originales
        System.out.println("2 + 3 = " + calc.sumar(2, 3));
        System.out.println("1 + 2 + 3 = " + calc.sumar(1, 2, 3));
        System.out.println("2.5 + 3.7 = " + calc.sumar(2.5, 3.7));
        System.out.println("Hola + Mundo = " + calc.sumar("Hola", "Mundo"));

        // Nuevas sobrecargas (reto de andamiaje)
        System.out.println("4 + 2.5 (int + double) = " + calc.sumar(4, 2.5));

        int[] numeros = {10, 20, 30, 40, 50};
        System.out.println("Suma del arreglo {10, 20, 30, 40, 50} = " + calc.sumar(numeros));

        int[] otros = {1, 2, 3};
        System.out.println("Suma del arreglo {1, 2, 3} = " + calc.sumar(otros));
    }
}
