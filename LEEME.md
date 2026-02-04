# Iteración 1
[VARIOS] Añadir interfaz para CursoServicio --> este commit deberían de ser 2 diferentes pero no se hiceron asi en su momento por 
  ser considerados pico-commits injustificables, aún asi el correcto formato sería:
  
    - [FUNC - 1] Añadida firma para addCurso
    - [FUNC - 3] Añadir firma para busqueda por id

- [VARIOS] Añadida clase abstracta para Sql del DAO del Curso --> [VARIOS] Añadida clase abstracta para Sql del DAO del Curso y metodos transversales a varias funcionalidades

- [VARIOS] implementacion findByFechaYLocalidad --> [FUNC - 2] implementacion findByFechaYLocalidad

- Update LEEME.md --> [VARIOS] correcion commits incorrectos de CursoServicio

Los siguientes tres commits:
  - [FUNC-1] Implementado dar de alta Curso en el servicio de la capa modelo
  - [FUNC-1] Implementación alta Curso y validaciones
  - [FUNC-3] Implementación buscar curso por id

Fueron realizados de forma incorrecta debido a un error al subir el primero (y a que cundiera el pánico entre los miembros del equipo), pues el primero no solo incluye la función de 
dar de alta un Curso[FUNC-1], sino que tambien la implementacion de la búsqueda de un curso por id [FUNC-3] y la funcion de eliminar un curso[VARIOS].

(esta última función es incorrecta y no debería de existir, no por lo menos en este archivo por lo que posteriormente es eliminada en el commit llamado: 
[VARIOS] Eliminación de un método incorrecto (sobre CursoServicioImpl.java)
y tambien se elimina la firma en la interfaz:
[VARIOS] Eliminación de un método incorrecto (sobre CursoServicio.java))

Debido a esto tratamos de resolver el problema borrando la función (en el segundo commit citado) y luego subiendola en su commit correspondiente
Pues no recordamos que debíamos de haberlo corregido haciendo uso de este documento.

Por ello queríamos recalcar que:
El primer commit realizado debía de haber contenido únicamente la función de dar de alta el curso, de esta forma el nombre usado sería el correcto.
El segundo commit, suponiendo que en el primero no se hubiera subido la funcion findCurso, y por tanto ignorando el hecho de haberlo borrado en este, tendría un nombre correcto. 
El tercer commit vuelve a añadir la funcion findCurso como debería de haberse hecho desde el inicio en su propio commit con la nomenclatura adecuada.

Por lo que los commits deberían de haber sido de la siguiente forma:
  - [FUNC-1] Implementado dar de alta Curso en el servicio de la capa modelo --> Se habrían declarado e implementado: 
    - La clase CursoServicioImpl junto con sus atributos privados (el dataSource y el cursoDao)
    - El método validarCurso completamente vacío
    - El método addCurso
  - [FUNC-1] Implementación alta Curso y validaciones --> Se habrían implementado y declarado:
    - validarCurso
    - validateDate
    - validateDateComienzoCurso
  - [FUNC-3] Implementación buscar curso por id --> Se habrían implementado y declarado:
    - findCurso


Añadimos a continuación unos commits que en vez de seguir el formato tal cual especifica el pdf ([FUNC-1]) lo hacen de forma minimamente diferente ([FUNC - 1] o [FUNC -1]),
no sabemos si esto se consideraría incorrecto pero, si es así, añadimos aqui la corrección por si acaso. 

  - [FUNC - 1] Añadida prueba de ejecucion correcta para dar de alta Curso --> [FUNC-1] Añadida prueba de ejecucion correcta para dar de alta Curso
  - [FUNC -1] test de add curso (+ pequeña prueba necesaria del find para poder obtener el añadido) --> [FUNC-1] test de add curso (+ pequeña prueba necesaria del find para poder obtener el añadido)
  - [FUNC - 6] Añadida Implementacion get_all SQL --> [FUNC-6] Añadida Implementacion get_all SQL
  - [FUNC - 4] Añadido find inscripcion SQL --> [FUNC-4] Añadido find inscripcion SQL
  - [FUNC - 4] Añadida Implementacion de inscripcion --> [FUNC-4] Añadida Implementacion de inscripcion
  - [FUNC - 6] Implementacion getInscripciones --> [FUNC-6] Implementacion getInscripciones
  - [FUNC - 5] Tests cancelar Inscripcion --> [FUNC-5] Tests cancelar Inscripcion
  - [FUNC - 4] Añadida implementacion create del DAO de inscripcion --> [FUNC-4] Añadida implementacion create del DAO de inscripcion

# Iteración 2

## Importante

Dependiendo de como se desee porbar o usar el software se debe de modificar el contenido del fichero siguiente
- ws-app-client/src/main/resources/ConfigurationParameters.properties

Concretamente se debe de modificar lo siguiente dependiendo si queremos usar jetty o tomcat
- RestClientCursoService.endpointAddress=http://localhost:[9090 | 8080]/ws-app-service/

### Commits erroneos
  
- [VARIOS] Implementacion del Conversor a CursoDto ---> [VARIOS] Implementacion del Conversor a RESTCursoDto
- [FUNC-6] Firma CancelarInscripcion en cliente ---> [FUNC-5] Firma CancelarInscripcion en cliente
- [VARIOS] implementacion de las funciones compresores de excepciones ---> [VARIOS] implementacion de las funciones conversoras de excepciones
- [VARIOS] Implementación de los compresores de json a excepciones del cliente ---> [VARIOS] Implementación de los conversoras de json a excepciones del cliente
    
