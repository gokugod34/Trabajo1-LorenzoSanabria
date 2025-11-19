# Trabajo1-LorenzoSanabria

Herencia:
Imaginá que tenés la clase Persona, que es como el molde básico: nombre, apellido, edad y documento.
Después creás Estudiante y Profesor, que son tipos de personas, así que heredan todo eso usando extends Persona.
La idea es que no hace falta volver a escribir lo que ya está en Persona.
Solo agregás lo que hace único a cada uno:
Estudiante → carrera, promedio, materias.
Profesor → especialidad, antigüedad, materias que imparte.
Herencia = reutilizar código y evitar repetir lo mismo mil veces.

Polimorfismo

Acá lo que pasa es que todos tienen un método describir(), pero cada uno lo explica a su manera.
En Persona: una descripción común y básica.
En Estudiante: se sobrescribe para agregar datos de estudiante.
En Profesor: lo mismo pero con datos de profesor.
Ahora, cuando en la clase Universidad hacés algo como:

for(Persona p : lista)
    System.out.println(p);
    
Cada objeto se comporta según lo que realmente es:
Si p es un Estudiante → usa describir() de Estudiante.
Si p es un Profesor → usa describir() de Profesor.
Si es solo Persona → usa el genérico.
Eso es polimorfismo: mismo método, distintos resultados según el tipo de objeto.

Recursivo vs Iterativo

Recursivo

Es cuando una función se llama a sí misma.
Sirve para cosas que se resuelven por partes, como listas enlazadas o árboles.
Pros:
El código queda más limpio y fácil de leer.
Es ideal para problemas que ya son naturalmente recursivos.
Te obliga a pensar “por pasos”.
Contras:
Usa más memoria (cada llamada queda guardada).
Si la lista es gigante → te podés comer un StackOverflow.
Si te olvidás el caso base… RIP, recursión infinita.


Iterativo

Es lo de siempre: for, while, etc.
Pros:
Consume menos memoria.
Es más rápido con listas grandes.
Podés optimizarlo fácil.
Contras:
A veces queda más largo o feo.
No es tan natural para ciertos problemas
