<!-- Use este archivo para proporcionar instrucciones personalizadas específicas del workspace para Copilot. Para más detalles, visite https://code.visualstudio.com/docs/copilot/copilot-customization#_use-a-githubcopilotinstructionsmd-file -->

# Instrucciones del Proyecto CitiTest

## Descripción del Proyecto
Proyecto Java con Spring Boot configurado con base de datos H2 embebida y sistema de cache avanzado. Incluye implementaciones de servicios con anotaciones de cache (@Cacheable, @CachePut, @CacheEvict) y repositorios usando Spring Data JPA.

## Arquitectura y Tecnologías

### Stack Tecnológico
- **Java 21** - Lenguaje principal
- **Spring Boot 3.5.0** - Framework principal
- **Spring Data JPA** - Para acceso a datos
- **Spring Cache** - Sistema de cache
- **Base de datos H2** - Base de datos embebida (modo archivo: `./data/citidatabase`)
- **Maven** - Herramienta de construcción
- **Lombok** - Reducción de código boilerplate

### Estructura del Proyecto
```
src/main/java/
├── com.citi/
│   ├── Main.java                    # Aplicación Spring Boot principal
│   └── controller/
│       └── DatabaseTestController.java  # Endpoints REST para pruebas
├── com.codility/
│   ├── entity/                      # Entidades JPA
│   │   ├── User.java               # Usuario con tabla USERS
│   │   ├── Author.java             # Autor con tabla AUTHORS  
│   │   └── Task.java               # Tarea con tabla TASKS
│   ├── repository/                  # Repositorios Spring Data
│   │   ├── UserRepository.java     # CrudRepository<User, UUID>
│   │   ├── AuthorRepository.java   # CrudRepository<Author, UUID>
│   │   └── TaskRepository.java     # CrudRepository<Task, UUID>
│   ├── cache/                       # Servicios con cache
│   │   ├── CacheConfig.java        # Configuración de cache
│   │   ├── UserService.java        # Servicio con cache "users"
│   │   ├── AuthorService.java      # Servicio con cache "authors"
│   │   ├── TaskService.java        # Servicio con cache "tasks"
│   │   └── CacheService.java       # Servicio para limpieza de cache
│   ├── dto/
│   │   └── UserRequest.java        # DTO con isVip y UUID id
│   ├── exception/
│   │   └── NotExistingTaskException.java  # Excepción personalizada
│   └── config/
│       └── DatabaseConfig.java     # Configuración de BD
```

### Configuración de Base de Datos H2
- **URL**: `jdbc:h2:file:./data/citidatabase`
- **Usuario**: sa
- **Contraseña**: password
- **Console H2**: Habilitada en `/h2-console`
- **Modo DDL**: `update` (crea/actualiza esquema automáticamente)
- **Datos iniciales**: `src/main/resources/data.sql` con datos de prueba

### Sistema de Cache
- **CacheManager**: `ConcurrentMapCacheManager`
- **Caches configurados**: "users", "authors", "tasks"
- **KeyGenerator personalizado**: `authorKeyGenerator` para formato `AuthorService.findBy:<UUID>`

#### Implementación de Cache por Servicio:

**UserService.findBy(UserRequest)**
- Cache: "users"
- Clave: `#request.id`
- Condición: Solo cachea si `UserRequest.isVip = true` y usuario encontrado
- Logging: Debug con System.out.println

**AuthorService.findBy(UUID)**
- Cache: "authors" 
- KeyGenerator: `authorKeyGenerator` (formato: `AuthorService.findBy:<UUID>`)
- Condición: No cachea si resultado es null
- Logging: Debug con System.out.println

**TaskService**
- `findBy(UUID)`: @Cacheable con cache "tasks", lanza NotExistingTaskException si no existe
- `update(Task)`: @CachePut actualiza cache automáticamente
- `deleteBy(UUID)`: @CacheEvict remueve del cache
- Logging: Debug completo en todos los métodos

**CacheService**
- `evict(String cacheName)`: @CacheEvict con allEntries=true para limpiar cache específico
- `evictAll()`: @CacheEvict para todos los caches del sistema

### Endpoints REST Disponibles
- `GET /api/users` - Obtener todos los usuarios
- `GET /api/authors` - Obtener todos los autores  
- `GET /api/tasks` - Obtener todas las tareas
- `POST /api/users?name=<nombre>` - Crear usuario
- `POST /api/authors?name=<nombre>` - Crear autor
- `POST /api/tasks?author=<autor>&content=<contenido>` - Crear tarea
- `GET /api/database-info` - Información de estado de la BD

### Comandos Maven
```bash
# Compilar proyecto
mvn compile

# Ejecutar aplicación
mvn exec:java

# Ejecutar tests
mvn test

# Limpiar y compilar
mvn clean compile
```

### Notas de Desarrollo

#### Convenciones de Código
- Todas las entidades usan UUID como clave primaria
- Repositorios extienden `CrudRepository<Entity, UUID>`
- Servicios incluyen logging con `System.out.println()` para debugging
- Manejo de excepciones con `NotExistingTaskException(UUID id)`

#### Cache Patterns Implementados
1. **Cache-aside**: UserService y AuthorService
2. **Write-through**: TaskService.update con @CachePut
3. **Cache eviction**: TaskService.deleteBy y CacheService

#### Configuraciones Específicas
- Spring Boot escanea packages: `{"com.citi", "com.codility"}`
- Entidades JPA en: `"com.codility.entity"`
- Repositorios en: `"com.codility.repository"`
- Cache habilitado con `@EnableCaching`

### Estructura de Datos
- **Users**: UUID id, String name
- **Authors**: UUID id, String name  
- **Tasks**: UUID id, String author, String content (@Lob)
- **UserRequest**: boolean isVip, UUID id