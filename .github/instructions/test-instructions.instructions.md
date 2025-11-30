---
applyTo: '**'
---

# Instrucciones para Pruebas Unitarias - Proyecto CitiTest

## Configuración de Testing

### Dependencias Requeridas
- **JUnit 5** (Jupiter) - Framework principal de testing
- **Spring Boot Test** - Integración con Spring Boot
- **Mockito** - Framework de mocking
- **TestContainers** - Para pruebas de integración con BD (opcional)
- **AssertJ** - Assertions fluidas y expresivas

### Estructura de Directorios
```
src/test/java/
├── com.citi/                           # Tests para controllers
│   ├── controller/
│   │   ├── AuthorControllerTest.java
│   │   ├── CacheControllerTest.java
│   │   ├── SystemControllerTest.java
│   │   ├── TaskControllerTest.java
│   │   └── UserControllerTest.java
│   └── integration/                    # Tests de integración
│       └── DatabaseIntegrationTest.java
└── com.codility/                       # Tests para servicios y entidades
    ├── cache/
    │   ├── AuthorServiceTest.java
    │   ├── CacheServiceTest.java
    │   ├── TaskServiceTest.java
    │   └── UserServiceTest.java
    ├── entity/
    │   ├── AuthorTest.java
    │   ├── TaskTest.java
    │   └── UserTest.java
    ├── repository/
    │   ├── AuthorRepositoryTest.java
    │   ├── TaskRepositoryTest.java
    │   └── UserRepositoryTest.java
    └── exception/
        └── NotExistingTaskExceptionTest.java
```

## Convenciones de Naming

### Clases de Test
- **Unit Tests**: `ClaseTest.java` (ej: `UserServiceTest.java`)
- **Integration Tests**: `ClaseIntegrationTest.java`
- **Controller Tests**: `ControllerTest.java` con `@WebMvcTest`

### Métodos de Test
- Formato: `should_<ExpectedBehavior>_when_<StateUnderTest>()`
- Ejemplos:
  - `should_returnUser_when_validIdProvided()`
  - `should_throwException_when_userNotFound()`
  - `should_cacheResult_when_userIsVip()`

## Anotaciones y Configuración

### Tests de Servicios (Unit Tests)
```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @Mock
    private CacheManager cacheManager;
    
    @InjectMocks
    private UserService userService;
    
    // Tests aquí
}
```

### Tests de Repositorios
```java
@DataJpaTest
@TestPropertySource(properties = {
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.datasource.url=jdbc:h2:mem:testdb"
})
class UserRepositoryTest {
    
    @Autowired
    private TestEntityManager entityManager;
    
    @Autowired
    private UserRepository userRepository;
    
    // Tests aquí
}
```

### Tests de Controllers
```java
@WebMvcTest(UserController.class)
class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    // Tests aquí
}
```

### Tests de Integración
```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:integrationdb"
})
class DatabaseIntegrationTest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    // Tests aquí
}
```

## Patrones de Testing

### 1. Arrange-Act-Assert (AAA)
```java
@Test
void should_returnUser_when_validIdProvided() {
    // Arrange
    UUID userId = UUID.randomUUID();
    User expectedUser = new User(userId, "Test User");
    when(userRepository.findById(userId)).thenReturn(Optional.of(expectedUser));
    
    // Act
    Optional<User> result = userService.findById(userId);
    
    // Assert
    assertThat(result).isPresent();
    assertThat(result.get().getName()).isEqualTo("Test User");
}
```

### 2. Given-When-Then (BDD Style)
```java
@Test
void should_cacheUser_when_userIsVip() {
    // Given
    UserRequest vipRequest = new UserRequest(true, UUID.randomUUID());
    User vipUser = new User(vipRequest.getId(), "VIP User");
    given(userRepository.findById(vipRequest.getId())).willReturn(Optional.of(vipUser));
    
    // When
    User result = userService.findBy(vipRequest);
    
    // Then
    assertThat(result).isNotNull();
    verify(userRepository).findById(vipRequest.getId());
}
```

## Testing de Cache

### Verificación de Cache Hits/Misses
```java
@Test
void should_useCache_when_calledMultipleTimes() {
    // Arrange
    UUID userId = UUID.randomUUID();
    User user = new User(userId, "Cached User");
    when(userRepository.findById(userId)).thenReturn(Optional.of(user));
    
    // Act
    userService.findById(userId); // Primera llamada
    userService.findById(userId); // Segunda llamada (debe usar cache)
    
    // Assert
    verify(userRepository, times(1)).findById(userId); // Solo una llamada al repo
}
```

### Testing de Cache Eviction
```java
@Test
void should_evictCache_when_deleteByIdCalled() {
    // Arrange
    UUID taskId = UUID.randomUUID();
    
    // Act
    taskService.deleteBy(taskId);
    
    // Assert
    verify(taskRepository).deleteById(taskId);
    // Verificar que cache fue limpiado
}
```

## Testing de Excepciones

### Testing de Custom Exceptions
```java
@Test
void should_throwNotExistingTaskException_when_taskNotFound() {
    // Arrange
    UUID nonExistentId = UUID.randomUUID();
    when(taskRepository.findById(nonExistentId)).thenReturn(Optional.empty());
    
    // Act & Assert
    assertThatThrownBy(() -> taskService.findBy(nonExistentId))
        .isInstanceOf(NotExistingTaskException.class)
        .hasMessage("Task with ID " + nonExistentId + " does not exist");
}
```

## Data Builders para Testing

### User Test Data Builder
```java
public class UserTestDataBuilder {
    private UUID id = UUID.randomUUID();
    private String name = "Default User";
    
    public UserTestDataBuilder withId(UUID id) {
        this.id = id;
        return this;
    }
    
    public UserTestDataBuilder withName(String name) {
        this.name = name;
        return this;
    }
    
    public User build() {
        return new User(id, name);
    }
}
```

## Configuración de Base de Datos para Tests

### application-test.properties
```properties
# H2 Database para testing
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# Logging para debugging
logging.level.org.springframework.cache=DEBUG
logging.level.com.codility.cache=DEBUG
```

## Cobertura de Código

### Objetivos de Cobertura
- **Servicios**: Mínimo 90% de cobertura
- **Controllers**: Mínimo 80% de cobertura  
- **Repositories**: Mínimo 85% de cobertura
- **Entidades**: Mínimo 70% de cobertura

### JaCoCo Configuration (agregar al pom.xml)
```xml
<plugin>
    <groupId>org.jacoco</groupId>
    <artifactId>jacoco-maven-plugin</artifactId>
    <version>0.8.8</version>
    <executions>
        <execution>
            <goals>
                <goal>prepare-agent</goal>
            </goals>
        </execution>
        <execution>
            <id>report</id>
            <phase>test</phase>
            <goals>
                <goal>report</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

## Testing de Controllers REST

### Testing con MockMvc
```java
@Test
void should_returnAllUsers_when_getAllUsersCalled() throws Exception {
    // Arrange
    List<User> users = Arrays.asList(
        new UserTestDataBuilder().withName("User 1").build(),
        new UserTestDataBuilder().withName("User 2").build()
    );
    when(userService.findAll()).thenReturn(users);
    
    // Act & Assert
    mockMvc.perform(get("/api/users"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(2))
        .andExpect(jsonPath("$[0].name").value("User 1"))
        .andExpect(jsonPath("$[1].name").value("User 2"));
}
```

## Performance Testing

### Testing de Cache Performance
```java
@Test
@Timeout(value = 2, unit = TimeUnit.SECONDS)
void should_respondQuickly_when_usingCache() {
    // Implementar test de performance para cache
}
```

## Comandos Maven para Testing

```bash
# Ejecutar todos los tests
mvn test

# Ejecutar tests específicos
mvn test -Dtest=UserServiceTest

# Ejecutar tests con cobertura
mvn clean test jacoco:report

# Ejecutar solo tests de integración
mvn test -Dtest="*IntegrationTest"

# Ejecutar solo tests unitarios
mvn test -Dtest="*Test" -Dtest.excludes="*IntegrationTest"
```

## Best Practices

### 1. Isolation
- Cada test debe ser independiente
- Usar `@DirtiesContext` cuando sea necesario
- Limpiar estado entre tests

### 2. Readability
- Nombres descriptivos para tests
- Usar AssertJ para assertions más legibles
- Comentarios solo cuando sea necesario

### 3. Performance
- Tests rápidos (< 100ms para unit tests)
- Usar mocks apropiadamente
- Minimizar uso de base de datos real

### 4. Maintainability
- Tests simples y enfocados
- Evitar lógica compleja en tests
- Usar builders para datos de test

### 5. Coverage
- Priorizar casos edge y error scenarios
- No apuntar al 100% sino a calidad
- Incluir tests de regresión para bugs

## Debugging de Tests

### Configuración de Logging
```java
@TestPropertySource(properties = {
    "logging.level.com.codility=DEBUG",
    "logging.level.org.springframework.cache=DEBUG"
})
```

### System.out.println en Tests
- Solo para debugging temporal
- Remover antes de commit
- Preferir logging apropiado

Esta guía debe seguirse para mantener consistencia y calidad en todas las pruebas del proyecto CitiTest.