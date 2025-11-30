# CitiTest - Proyecto Java

Este es un proyecto Java básico configurado con Maven para el workspace CitiTest.

## Descripción

Proyecto de demostración que incluye:
- Configuración Maven estándar
- Clase principal con funcionalidad básica
- Tests unitarios con JUnit 5
- Estructura de directorios siguiendo convenciones Maven

## Estructura del Proyecto

```
CitiTest/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── citi/
│   │               └── Main.java
│   └── test/
│       └── java/
│           └── com/
│               └── citi/
│                   └── MainTest.java
└── README.md
```

## Requisitos

- Java 17 o superior
- Maven 3.6 o superior

## Comandos Útiles

### Compilar el proyecto
```bash
mvn compile
```

### Ejecutar tests
```bash
mvn test
```

### Ejecutar la aplicación
```bash
mvn exec:java
```

### Limpiar y compilar
```bash
mvn clean compile
```

### Crear JAR ejecutable
```bash
mvn clean package
```

## Ejecución

Para ejecutar la aplicación directamente:
```bash
mvn exec:java -Dexec.mainClass="com.citi.Main"
```

## Testing

El proyecto incluye tests unitarios que pueden ejecutarse con:
```bash
mvn test
```

## Desarrollo

1. El punto de entrada está en `src/main/java/com/citi/Main.java`
2. Los tests están en `src/test/java/com/citi/MainTest.java`
3. Todas las dependencias están gestionadas por Maven en `pom.xml`