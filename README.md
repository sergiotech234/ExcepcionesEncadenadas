Crea la excepción comprobada ConfiguracionException (hereda de Exception) con dos constructores: (String mensaje) y (String mensaje, Throwable causa), ambos llamando a super. Crea la clase Configuracion con el método estático int leerPuerto(String texto) throws ConfiguracionException. 
• Convierte el texto con Integer.parseInt(). 
• Si no es un entero, captura NumberFormatException y lanza ConfiguracionException con el mensaje «Puerto no válido: ...», conservando la excepción original como causa. 
• Si está fuera del rango 1-65535, lanza ConfiguracionException sin causa. 
• Si es correcto, devuelve el puerto. 
Clase de prueba: MainConfiguracion. Prueba estos casos:

Texto	            Resultado esperado
“8080”	          Devuelve 8080
“abc”	            Lanza ConfiguracionException con NumberFormatException como causa
"70000"	          Lanza ConfiguracionException sin causa

Cuando se produzca una excepción, muestra el mensaje con getMessage(), la causa con getCause() y su tipo si existe. Anota en comentarios las respuestas a estas preguntas: 
• ¿Qué es una excepción encadenada? 
• ¿Para qué sirve getCause()? 
• ¿Qué información perderíamos si lanzásemos una nueva excepción sin conservar la causa? 
• ¿Por qué ConfiguracionException es comprobada?
