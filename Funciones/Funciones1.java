class Funciones1 {

    public static void main(String[] args) {
        boolean salida;

        salida = salud("pepe");
        System.out.println(salida);

        salida = salud("salir");
        System.out.println(salida);


        System.out.println(salud("pepe"));
        System.out.println(salud("salir"));


        System.out.println(saludo2().toLowerCase());
    }

    // Funcion Salud
    public static boolean salud(String nombre) {

        boolean resultado;

        if (!nombre.equals("salir")) {
            System.out.println("¡Hola, " + nombre + "!");
            resultado = true;
        } else {
            System.out.println("¡Hasta luego!");
            resultado = false;
        }

        return resultado;
    }

    // Funcion saludo2
    public static String saludo2() {
        return "Hola hola desde saludo2";
    }
}
