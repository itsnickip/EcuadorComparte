1. **URL Repositorio GitHub:**

2. **Descripción:**
EcuadorComparte es una aplicación web institucional desarrollada con Spring Boot, Thymeleaf y PostgreSQL que funciona como la presencia digital de **EcuadorComparte**, una organización ecuatoriana enfocada en el desarrollo humano, productivo y social de personas, familias y empresas en el país. El sistema ofrece un portal público donde cualquier visitante puede consultar noticias, leer testimonios de la comunidad y enviar solicitudes de contacto indicando el motivo de su consulta. De manera paralela, cuenta con un panel administrativo protegido por autenticación basada en roles, desde el cual los administradores pueden gestionar el contenido del sitio: publicar y editar noticias, administrar testimonios y dar seguimiento a las solicitudes de contacto recibidas. El proyecto resuelve la necesidad de centralizar la comunicación y visibilidad de la organización en una sola plataforma, permitiendo que el equipo interno mantenga el contenido actualizado de forma sencilla mientras los usuarios externos acceden a información relevante sobre las actividades y servicios de EcuadorComparte.

3. **Requisitos previos:**
Antes de iniciar, asegúrate de tener instalado en tu máquina **Java 21 (JDK 21, no JRE)**, **PostgreSQL** (versión 14 o superior recomendada) y **Docker**, que puedes usar como alternativa para levantar PostgreSQL sin instalarlo directamente. Para explorar y gestionar la base de datos de forma visual se recomienda **Beekeeper Studio**. Opcionalmente puedes tener **Git** instalado si vas a clonar el proyecto desde un repositorio. El IDE recomendado es **IntelliJ IDEA** (Community o Ultimate), ya que tiene soporte nativo para proyectos Gradle y Spring Boot. No se requiere Node.js ni ninguna otra herramienta adicional.
4. **Base de datos:**
   El proyecto usa PostgreSQL. Antes de correr la aplicación debes crear la base de datos manualmente ejecutando:
CREATE DATABASE "ecuador-comparte-db"; 
Y si  prefieres usar Docker, ejecuta el siguiente comando para levantar PostgreSQL como contenedor con las credenciales ya configuradas en el proyecto:
docker run --name ecuador-comparte-db \
   -e POSTGRES_USER=postgres \
   -e POSTGRES_PASSWORD=2060 \
   -e POSTGRES_DB=ecuador-comparte-db \
   -p 5432:5432 \
   -d postgres
5. **Variables de entorno:** 
El proyecto no usa variables de entorno. La configuración está definida directamente en el archivo src/main/resources/application.properties
6. **Credenciales de prueba:**
   Las credenciales están definidas directamente en el código y no requieren configuración adicional:
Administrador: Administrador (Admin), contraseña (admin123), puerto (/admin)
Usuario: Usuario(user), contraseña (user123), puerto (/user).
7. **IDE:**
   Abre el proyecto en IntelliJ IDEA seleccionando la carpeta ecuadorcomparteproyecto. IntelliJ detectará automáticamente que es un proyecto Gradle y descargará las dependencias. Verifica que el JDK configurado sea Java 21 en File → Project Structure → SDK.Desde IntelliJ, abre la clase EcuadorcomparteproyectoApplication.java y haz clic en el botón ▶ junto al método main.
8. **URL de acceso local:**
   Una vez que la consola muestre el mensaje Started EcuadorcomparteproyectoApplication, abre tu navegador en:
   http://localhost:8080
   Para iniciar sesión accede a http://localhost:8080/login y usa las credenciales de prueba indicadas arriba.
9. **Consideraciones importantes:**
   Asegúrate de que el servicio de PostgreSQL esté activo antes de iniciar la aplicación, ya sea instalado localmente o mediante el contenedor de Docker. Si PostgreSQL no está corriendo o las credenciales son incorrectas, la aplicación fallará al arrancar. 
10. **Estructura de carpetas**
```
src/
├── main/
│   ├── java/com/example/app/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── model/
│   │   └── AppApplication.java
│   └── resources/
│       ├── templates/       
│       ├── static/
│       │   ├── css/
│       │   ├── js/
│       │   └── images/
│       └── application.properties
└── test/
    └── java/com/example/app/
```
11. **Diagrama de Clases**
```
    ┌───────────────────────────┐                                                                                                                                       
    │News                       │           ┌───────────────────────────────┐                                                                ┌─────────────────────────┐
    ├───────────────────────────┤           │ContactRequest                 │   ┌─────────────────┐                                          │Testimonial              │
    │- Long id                  │           ├───────────────────────────────┤   │Admin            │   ┌───────────────────────────────────┐  ├─────────────────────────┤
    │- String title             │           │- Long id                      │   ├─────────────────┤   │Autenticación gestionada           │  │- Long id                │
    │- String summary           │           │- String name                  │   │- Long id        │   ├───────────────────────────────────┤  │- String name            │
    │- String content           │           │- String email                 │   │- String nombre  │-- │Sin relaciones con otras entidades.│  │- String photoUrl        │
    │- String imageUrl          │           │- String phone                 │   │- String email   │   │                                   │  │- String message         │
    │- String author            │           │- ContactRequestPurpose purpose│   │- String password│   └───────────────────────────────────┘  │- String instagramUrl    │
    │- LocalDateTime publishedAt│           │- LocalDateTime createdAt      │   └─────────────────┘                                          │- String facebookUrl     │
    │- NewsState state          │           └───────────────────────────────┘                                                                │- LocalDateTime createdAt│
    └───────────────────────────┘                                                                                                            └─────────────────────────┘
    |            
    |            
    ┌─────────┐                                 ┌─────────────────────┐                                                                                         |            
    │NewsState│  ┌──────────────────────┐       │ContactRequestPurpose│   ┌──────────────────────┐                                                  ┌──────────────────────┐
    ├─────────┤  │Entidad independiente.│       ├─────────────────────┤   │Entidad independiente.│                                                  │Entidad independiente.│
    │BORRADOR │  ├──────────────────────┤       │SERVICE              │   ├──────────────────────┤                                                  ├──────────────────────┤
    │PUBLICADO│  │                      │       │EDIFICA_PROGRAM      │   │                      │                                                  │                      │
    └─────────┘  └──────────────────────┘       │SHOWS_AND_CONFERENCES│   └──────────────────────┘                                                  └──────────────────────┘
    └─────────────────────┘
```
12. **Modelo Entidad - Relación**
    ![Diagrama Modelo Entidad Relación](src/main/resources/static/screenshots/DiagramaModeloEntidadRelacion.jpeg)
13. **Endpoints o peticiones disponibles**
### Públicos

| Funcionalidad | Ruta | Método | Descripción |
|---------------|------|--------|-------------|
| Página principal | `/` | GET | Muestra noticias y testimonios publicados |
| Sobre nosotros | `/sobre-nosotros` | GET | Página informativa del proyecto |
| Login | `/login` | GET | Formulario de inicio de sesión |
| Noticias | `/noticias` | GET | Listado de noticias |
| Detalle noticia | `/noticias/{id}` | GET | Detalle de una noticia |
| Contacto | `/contacto` | GET / POST | Formulario de contacto |
| Testimonios | `/testimonios` | GET / POST | Ver y enviar testimonios |

### Panel de administrador (`/admin`)

| Funcionalidad | Ruta | Método | Descripción |
|---------------|------|--------|-------------|
| Dashboard admin | `/admin` | GET | Panel de administración |
| Listar noticias | `/admin/news` | GET | Lista todas las noticias |
| Crear noticia | `/admin/news/create` | GET / POST | Formulario de creación de noticia |
| Editar noticia | `/admin/news/edit/{id}` | GET / POST | Formulario de edición de noticia |
| Eliminar noticia | `/admin/news/delete/{id}` | GET / POST | Confirmación y eliminación |
| Listar testimonios | `/admin/testimonials` | GET | Lista todos los testimonios |
| Crear testimonio | `/admin/testimonials/create` | GET / POST | Formulario de creación |
| Editar testimonio | `/admin/testimonials/edit/{id}` | GET / POST | Formulario de edición |
| Eliminar testimonio | `/admin/testimonials/delete/{id}` | GET / POST | Confirmación y eliminación |
| Listar contactos | `/admin/contact-requests` | GET | Lista solicitudes de contacto |
| Eliminar contacto | `/admin/contact-requests/delete/{id}` | GET / POST | Confirmación y eliminación |

### Panel de usuario (`/user`)

| Funcionalidad | Ruta | Método | Descripción |
|---------------|------|--------|-------------|
| Dashboard usuario | `/user` | GET | Panel del usuario autenticado |

14. **Stack de Tecnologías**
**Backend**

Java 17 — Lenguaje principal
Spring Boot 3.x — Framework principal
Spring MVC — Manejo de peticiones web
Spring Data JPA / Hibernate — Persistencia y ORM
Spring Security — Autenticación y autorización

**Frontend**

Thymeleaf — Motor de plantillas HTML
Bootstrap 5 — Estilos y componentes UI
JavaScript / jQuery — Interactividad

**Base de datos**

PostgreSQL 15 — Base de datos relacional

**Herramientas**

IntelliJ IDEA — IDE principal
Gradle — Gestión de dependencias y build
pgAdmin — Gestión visual de PostgreSQL
Git + GitHub — Control de versiones

**Dependencias Gradle(build.gradle)**

dependencies {
implementation 'org.springframework.boot:spring-boot-starter-web:3.2.0'
implementation 'org.springframework.boot:spring-boot-starter-data-jpa:3.2.0'
implementation 'org.springframework.boot:spring-boot-starter-security:3.2.0'
implementation 'org.springframework.boot:spring-boot-starter-thymeleaf:3.2.0'
implementation 'org.thymeleaf.extras:thymeleaf-extras-springsecurity6:3.1.2'
runtimeOnly 'org.postgresql:postgresql:42.6.0'
testImplementation 'org.springframework.boot:spring-boot-starter-test:3.2.0'
}
15. **Capturas UI/UX**

### Página Principal
![Página Principal](src/main/resources/static/screenshots/PaginaPrincipal.png)

### Página Principal - Noticias
![Noticias](src/main/resources/static/screenshots/PaginaPrincipalNoticias.png)

### Página Principal - Testimonios
![Testimonios](src/main/resources/static/screenshots/PaginaPrincipalTestimonios.png)

### Página Principal - Contacto
![Contacto](src/main/resources/static/screenshots/PaginaPrincipalContacto.png)

### Login
![Login](src/main/resources/static/screenshots/Login.png)

### Dashboard
![Dashboard](src/main/resources/static/screenshots/Dashboard.png)

16. **Análisis personal**
### Retos más grandes
El reto más grande fue sin duda **Spring Security**. Configurar los roles, hacer que el admin
y el usuario normal fueran a páginas distintas después del login, y entender por qué a veces
bloqueaba hasta los archivos CSS... eso tomó mucho tiempo. Había momentos en que el
login simplemente no funcionaba y no había un error claro que decir qué estaba mal, tocaba
probar y probar.

Otro reto fue entender cómo conectar todo: el controlador con el servicio, el servicio con el
repositorio, el repositorio con la base de datos, y encima de todo eso hacer que Thymeleaf
mostrara los datos bien en el HTML. Al principio se sentía como demasiadas piezas al
mismo tiempo y no era claro dónde iba cada cosa.

La conexión con PostgreSQL también fue complicada al inicio, porque en desarrollo
usábamos H2 que funciona sola, pero al pasar a PostgreSQL había que configurar bien el
`application.properties` y entender cosas como el dialecto de Hibernate que antes ni
sabíamos que existían.

### Aprendizajes más valiosos

Lo que más nos gustó aprender fue la arquitectura en capas. Ver que tiene sentido separar el
controlador, el servicio y el repositorio, y que eso hace que el código sea más ordenado y
fácil de modificar, fue algo que al principio parecía burocrático pero luego se entiende por
qué se hace así.

También me pareció muy valioso aprender a usar **DTOs** para no exponer directamente las
entidades. Es algo que se usa en proyectos reales y no lo había visto antes.

Y en general, aprender **Spring Boot** desde cero fue lo más valioso de la asignatura. Es un
framework que se usa muchísimo en la industria y ahora tenemos una base real para seguir
aprendiéndolo.