# CineLista

**Java 17 · Spring Boot · Spring MVC · Thymeleaf · React · DataTables**

[Español](#español) · [English](#english) · [Rutas / Routes](#routes)

## Capturas · Screenshots

![Mi lista · Watchlist](docs/screenshots/mi-lista.png)

<details>
<summary>Añadir título y estrenos · Add a title and browse releases</summary>

![Añadir título · Add a title](docs/screenshots/anadir-titulo.png)

![Estrenos · Releases](docs/screenshots/estrenos.png)

</details>

<details>
<summary>Estadísticas y exportación CSV · Statistics and CSV export</summary>

![Estadísticas · Statistics](docs/screenshots/estadisticas.png)

</details>

<details>
<summary>API REST · Swagger UI</summary>

![Documentación de la API · API documentation](docs/screenshots/swagger.png)

</details>

## Español

CineLista permite organizar películas y series por género, plataforma, estado y valoración. Es un proyecto de 2.º de DAM desarrollado a partir de una plantilla de la asignatura Desarrollo de Interfaces.

### Prueba la aplicación

1. En **Añadir título**, introduce una película, selecciona varios géneros y puntúala del 1 al 10. En **Mi lista** comprueba los datos y prueba a borrarla.
2. En **Estrenos**, pulsa la estrella de una tarjeta. Cada componente React mantiene su propio estado hasta que recargas la página.
3. En **Estadísticas**, busca «Drama», observa cómo cambia la suma de taquilla y exporta el resultado a CSV.

### Cómo se gestionan los datos

Spring MVC recibe el formulario y devuelve vistas de Thymeleaf. El [repositorio](src/main/java/com/example/cinelista/repository/PeliculaRepository.java) asigna identificadores con AtomicLong y guarda los títulos en un ConcurrentHashMap. La lista se comparte entre visitantes y se vacía al reiniciar el servidor.

Los [controladores](src/main/java/com/example/cinelista/controller) también exponen dos rutas JSON. React y DataTables consumen datos de ejemplo independientes de la lista personal. El informe no calcula estadísticas a partir de los títulos guardados.

### Ejecución local

Necesitas JDK 17 o compatible y conexión a Internet para descargar las dependencias y cargar las bibliotecas del navegador. Se incluye Maven Wrapper. No necesitas instalar una base de datos ni Node.js.

Desde la carpeta que contiene pom.xml, ejecuta el comando de tu sistema y abre [localhost:8080](http://localhost:8080/). La interfaz está en español.

| Sistema | Iniciar | Ejecutar pruebas |
|---|---|---|
| Windows PowerShell | `.\mvnw.cmd spring-boot:run` | `.\mvnw.cmd test` |
| Linux / macOS | `sh mvnw spring-boot:run` | `sh mvnw test` |

Las pruebas Java cubren el arranque del contexto, el repositorio y las validaciones. Para comprobar la tarjeta de React, abre la [prueba manual](http://localhost:8080/js/componentes/test.html) con el servidor activo y revisa la consola del navegador.

## English

CineLista helps you organise films and TV shows by genre, streaming platform, viewing status and rating. I built it from a starter project for my second-year User Interface Development course in Spain's DAM programme.

### Try it out

1. Open **Añadir título**, add a film, select multiple genres and give it a rating from 1 to 10. Check the entry in **Mi lista**, then remove it.
2. Open **Estrenos** and click a star. Each React card tracks its own selection until the page reloads.
3. Open **Estadísticas**, search for “Drama”, check the updated box office total and export the filtered report as CSV.

### Data flow

Spring MVC handles form submissions and renders Thymeleaf views. The [repository](src/main/java/com/example/cinelista/repository/PeliculaRepository.java) assigns IDs with AtomicLong and stores entries in a ConcurrentHashMap. All visitors share the same list. Restarting the server clears it.

The [controllers](src/main/java/com/example/cinelista/controller) also expose two JSON endpoints. React and DataTables use fixed sample data, so changes to the watchlist do not affect the releases or the report.

### Run locally

Use JDK 17 or a compatible version. You need internet access for dependencies and browser libraries. The Maven Wrapper is included. No database or Node.js installation is required.

Run the appropriate command from the directory containing pom.xml and open [localhost:8080](http://localhost:8080/). The interface is in Spanish.

| System | Start | Run tests |
|---|---|---|
| Windows PowerShell | `.\mvnw.cmd spring-boot:run` | `.\mvnw.cmd test` |
| Linux / macOS | `sh mvnw spring-boot:run` | `sh mvnw test` |

Java tests cover application context startup, repository operations and validation. With the server running, open the [manual React test](http://localhost:8080/js/componentes/test.html) and check the browser console for assertion failures.

## Routes

[Swagger UI](http://localhost:8080/swagger-ui/index.html) · [OpenAPI JSON](http://localhost:8080/v3/api-docs)

| HTTP | Ruta / Path | Función / Purpose |
|---|---|---|
| GET | / | Redirección a la lista / Redirect to watchlist |
| GET | /mi-lista | Lista / Watchlist |
| GET, POST | /anadir-titulo | Formulario y alta / Display form and save |
| POST | /mi-lista/eliminar/{id} | Borrar título / Delete entry |
| GET | /estrenos | Tarjetas / Release cards |
| GET | /estadisticas | Informe / Report |
| GET | [/api/estrenos](http://localhost:8080/api/estrenos) | Estrenos / Releases (JSON) |
| GET | [/api/estadisticas](http://localhost:8080/api/estadisticas) | Taquilla y notas / Box office and ratings (JSON) |

[Mariano Clavero](https://github.com/orom2603)
