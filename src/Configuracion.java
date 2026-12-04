public class Configuracion {
    public static int leerPuerto(String texto)
        throws ConfiguracionException{
        int puerto;

        try {
            puerto= Integer.parseInt(texto);
        }catch (NumberFormatException e){
            throw new ConfiguracionException(
                    "Puerto no valido: " + texto, e
            );
        }

        if (puerto<1||puerto>65535){
            throw new ConfiguracionException(
                    "Puerto fuera del rango permitido: " + puerto
            );
        }
        return puerto;
    }
}
