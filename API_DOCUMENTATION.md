# API Documentation - CitiTest

## Endpoints Disponibles

### 🔵 Users API (`/api/users`)

#### Operaciones CRUD
- `GET /api/users` - Obtener todos los usuarios
- `GET /api/users/{id}?isVip=true` - Obtener usuario por ID (con cache si es VIP)
- `POST /api/users` - Crear usuario (JSON body)
- `POST /api/users/simple?name=<nombre>` - Crear usuario por nombre
- `PUT /api/users/{id}` - Actualizar usuario (JSON body)
- `DELETE /api/users/{id}` - Eliminar usuario

#### Búsquedas y estadísticas
- `GET /api/users/search?name=<texto>` - Buscar usuarios por nombre
- `GET /api/users/count` - Contar usuarios

### 🟢 Authors API (`/api/authors`)

#### Operaciones CRUD
- `GET /api/authors` - Obtener todos los autores
- `GET /api/authors/{id}` - Obtener autor por ID (con cache)
- `POST /api/authors` - Crear autor (JSON body)
- `POST /api/authors/simple?name=<nombre>` - Crear autor por nombre
- `PUT /api/authors/{id}` - Actualizar autor (JSON body)
- `DELETE /api/authors/{id}` - Eliminar autor

#### Búsquedas y estadísticas
- `GET /api/authors/search?name=<texto>` - Buscar autores por nombre
- `GET /api/authors/count` - Contar autores

### 🟡 Tasks API (`/api/tasks`)

#### Operaciones CRUD
- `GET /api/tasks` - Obtener todas las tareas
- `GET /api/tasks/{id}` - Obtener tarea por ID (con cache)
- `POST /api/tasks` - Crear tarea (JSON body)
- `POST /api/tasks/simple?author=<autor>&content=<contenido>` - Crear tarea
- `PUT /api/tasks/{id}` - Actualizar tarea (JSON body, actualiza cache)
- `DELETE /api/tasks/{id}` - Eliminar tarea (remueve del cache)

#### Búsquedas y estadísticas
- `GET /api/tasks/by-author?author=<autor>` - Buscar tareas por autor
- `GET /api/tasks/search?content=<texto>` - Buscar tareas por contenido
- `GET /api/tasks/count` - Contar tareas

### 🔴 Cache Management (`/api/cache`)

- `DELETE /api/cache/{cacheName}` - Limpiar cache específico (users, authors, tasks)
- `DELETE /api/cache/all` - Limpiar todos los caches

### ⚙️ System Info (`/api/system`)

- `GET /api/system/info` - Información del sistema y estadísticas
- `GET /api/system/health` - Estado de salud del sistema

## Ejemplos de Uso

### Crear un Usuario
```bash
# Método simple
curl -X POST "http://localhost:8080/api/users/simple?name=Juan%20Perez"

# Método JSON
curl -X POST "http://localhost:8080/api/users" \
  -H "Content-Type: application/json" \
  -d '{"name": "Juan Perez"}'
```

### Buscar Usuario (con cache VIP)
```bash
# Usuario VIP - se cachea el resultado
curl "http://localhost:8080/api/users/550e8400-e29b-41d4-a716-446655440000?isVip=true"

# Usuario normal - no se cachea
curl "http://localhost:8080/api/users/550e8400-e29b-41d4-a716-446655440000?isVip=false"
```

### Crear y actualizar una Tarea
```bash
# Crear tarea
curl -X POST "http://localhost:8080/api/tasks/simple?author=Juan&content=Tarea%20de%20prueba"

# Actualizar tarea (actualiza cache automáticamente)
curl -X PUT "http://localhost:8080/api/tasks/{id}" \
  -H "Content-Type: application/json" \
  -d '{"author": "Juan", "content": "Tarea actualizada"}'
```

### Gestión de Cache
```bash
# Limpiar cache de usuarios
curl -X DELETE "http://localhost:8080/api/cache/users"

# Limpiar todos los caches
curl -X DELETE "http://localhost:8080/api/cache/all"
```

## Características del Cache

### UserService
- **Cache**: "users"
- **Condición**: Solo usuarios VIP (`isVip=true`)
- **Clave**: `request.id`

### AuthorService  
- **Cache**: "authors"
- **KeyGenerator**: `authorKeyGenerator` 
- **Formato de clave**: `AuthorService.findBy:<UUID>`

### TaskService
- **Cache**: "tasks"
- **Operaciones**: 
  - `@Cacheable` en `findBy`
  - `@CachePut` en `update` 
  - `@CacheEvict` en `deleteBy`

## Base de Datos H2

- **URL**: `jdbc:h2:file:./data/citidatabase`
- **Console**: `http://localhost:8080/h2-console`
- **Usuario**: `sa`
- **Contraseña**: `password`

## Ejecución

```bash
mvn compile
mvn exec:java
```

El servidor se ejecutará en `http://localhost:8080`