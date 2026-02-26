# Country Vote Backend

Aplicación Spring Boot en Java 21 que consume la API de REST Countries y filtra los siguientes países:

- Chile
- Brazil  
- Uruguay
- Argentina
- Colombia
- Germany
- France
- Mexico
- Canada
- Spain

## Tecnologías Utilizadas

- Java 21
- Spring Boot 3.2.3
- Spring WebFlux (WebClient) 
- Maven

## Instalación y Ejecución

### Prerrequisitos

Antes de ejecutar el proyecto, necesitas tener instalado:

#### 1. Java 21
**En macOS (usando Homebrew):**
```bash
brew install openjdk@21
```

**En Windows:**
- Descargar desde [Oracle JDK 21](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html) o [OpenJDK 21](https://adoptium.net/)
- Instalar y configurar JAVA_HOME

**En Linux (Ubuntu/Debian):**
```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

**Verificar instalación:**
```bash
java --version
```

#### 2. Maven 3.6+
**En macOS (usando Homebrew):**
```bash
brew install maven
```

**En Windows:**
- Descargar desde [Apache Maven](https://maven.apache.org/download.cgi)
- Extraer y agregar al PATH

**En Linux (Ubuntu/Debian):**
```bash
sudo apt update
sudo apt install maven
```

**Verificar instalación:**
```bash
mvn --version
```

#### 3. Git (Opcional)
Para clonar el repositorio:

**En macOS:**
```bash
brew install git
```

**En Windows:**
- Descargar desde [Git for Windows](https://git-scm.com/download/win)

**En Linux:**
```bash
sudo apt install git
```

### Ejecutar la aplicación

1. **Clonar el repositorio** (si es necesario):
```bash
git clone <url-del-repositorio>
cd CountryVoteBackend
```

2. **Compilar el proyecto:**
```bash
mvn clean compile
```

3. **Ejecutar la aplicación:**
```bash
mvn spring-boot:run
```

4. **Verificar que funciona:**
La aplicación estará disponible en `http://localhost:8080`

```bash
# Health check
curl http://localhost:8080/api/countries/health

# Obtener países filtrados
curl http://localhost:8080/api/countries
```

### Herramientas opcionales para pruebas

#### cURL (para probar endpoints desde terminal)
**macOS/Linux:** Ya viene instalado
**Windows:** Descargar desde [curl.se](https://curl.se/windows/)

#### jq (para formatear JSON en terminal)
```bash
# macOS
brew install jq

# Linux
sudo apt install jq

# Windows
choco install jq
```

#### Postman (interfaz gráfica para APIs)
Descargar desde [postman.com](https://www.postman.com/downloads/)

### Comandos útiles adicionales

```bash
# Detener la aplicación
Ctrl + C (en la terminal donde está ejecutándose)

# Limpiar el proyecto (eliminar archivos compilados)
mvn clean

# Ejecutar tests (si existen)
mvn test

# Empaquetar como JAR
mvn package

# Ejecutar el JAR empaquetado
java -jar target/country-vote-backend-1.0.0.jar
```

## Endpoints

### GET /api/countries
Retorna la lista de los 10 países filtrados con la siguiente información:
- Nombre del país
- Capital
- Región
- Sub-región
- Votos (número aleatorio entre 0 y 1000)

### GET /api/countries/health
Endpoint de salud para verificar que la aplicación está funcionando.

## Ejemplo de Respuesta

```json
[
  {
    "name": "Chile",
    "capital": "Santiago",
    "region": "Americas",
    "subregion": "South America",
    "votes": 742
  },
  {
    "name": "Brazil",
    "capital": "Brasília",
    "region": "Americas", 
    "subregion": "South America",
    "votes": 856
  }
]
```

## API Externa Consumida

La aplicación consume el endpoint: `https://restcountries.com/v3.1/all?fields=name,capital,region,subregion`

## Solución de Problemas Comunes

### Error: "mvn: command not found"
- Verificar que Maven esté instalado: `mvn --version`
- En macOS: `brew install maven`
- Reiniciar terminal después de la instalación

### Error: "java: command not found"
- Verificar que Java esté instalado: `java --version`
- Configurar JAVA_HOME si es necesario

### Puerto 8080 ocupado
Si el puerto 8080 está ocupado, cambiar en [application.properties](src/main/resources/application.properties):
```properties
server.port=8081
```

### Error de conexión a REST Countries API
- Verificar conexión a internet
- La API externa podría tener problemas temporales
- Los logs mostrarán el error específico en la consola

### Warnings en Java 21+
Los warnings sobre "restricted methods" son normales y no afectan el funcionamiento.# loopstudio-back
