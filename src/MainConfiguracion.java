public class MainConfiguracion {

    public static void main(String[] args) {

        // PRUEBA 1: Puerto correcto

        try {

            int puerto = Configuracion.leerPuerto("8080");

            System.out.println("Puerto correcto: " + puerto);

        } catch (ConfiguracionException e) {

            System.out.println("Error: " + e.getMessage());

            if (e.getCause() != null) {
                System.out.println("Causa: " + e.getCause());
                System.out.println("Tipo: "
                        + e.getCause().getClass().getSimpleName());
            }
        }


        // PRUEBA 2: Texto que no es un entero

        try {

            int puerto = Configuracion.leerPuerto("abc");

            System.out.println("Puerto correcto: " + puerto);

        } catch (ConfiguracionException e) {

            System.out.println("Error: " + e.getMessage());

            if (e.getCause() != null) {
                System.out.println("Causa: " + e.getCause());
                System.out.println("Tipo: "
                        + e.getCause().getClass().getSimpleName());
            }
        }


        // PRUEBA 3: Puerto fuera del rango

        try {

            int puerto = Configuracion.leerPuerto("70000");

            System.out.println("Puerto correcto: " + puerto);

        } catch (ConfiguracionException e) {

            System.out.println("Error: " + e.getMessage());

            if (e.getCause() != null) {
                System.out.println("Causa: " + e.getCause());
                System.out.println("Tipo: "
                        + e.getCause().getClass().getSimpleName());
            } else {
                System.out.println("No tiene causa.");
            }
        }

    }

    /*
    * Primera pregunta
    * Es una excepción que contiene otra excepción como causa.
    * Permite conservar el error original cuando lanzamos una excepción nueva.
    *
    * Segunda pregunta
    * Sirve para obtener la excepción original que provocó la excepción actual.
    *
    * Tercera pregunta
    * Perderíamos la información de la excepción original,
    * como su tipo y el motivo concreto por el que se produjo.
    *
    *
    * Cuarta pregunta
    * Porque hereda de Exception y no de RuntimeException.
    * Por eso Java obliga a capturarla con try-catch o declararla con throws.
    */
}
