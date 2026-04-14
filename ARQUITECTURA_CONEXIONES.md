# Arquitectura - Funcionalidad de Conexiones

## Resumen de Cambios

Se agregó la funcionalidad de **gestión de conexiones de usuarios** con límite configurable, manteniendo el patrón **Observer** como base.

## Componentes Nuevos

### 1. `UserConnection` (record)
**Ubicación**: `com.arquitectura.servidor.business.user`

Representa una conexión activa de usuario:
- `userId`: identificador único (UUID).
- `username`: nombre de usuario.
- `connectedAt`: timestamp de conexión.

**Por qué**: estructura limpia e inmutable para manejar datos de conexión.

### 2. `UserConnectionConfig` (componente Spring)
**Ubicación**: `com.arquitectura.servidor.business.user`

Lee la configuración desde `user.properties`:
- Propiedad: `server.max.users=5`
- Método: `getMaxUsers()` / `setMaxUsers(int)`

**Por qué**: centraliza la configuración y permite cambiarla sin recompilar.

### 3. `UserConnectionService` (servicio)
**Ubicación**: `com.arquitectura.servidor.business.user`

Gestiona conexiones y valida límite:
- `connect(username)`: agrega usuario si hay espacio, lanza excepción si se excede límite.
- `disconnect(userId)`: remueve usuario.
- `getActiveConnections()`: lista de conexiones activas (inmutable).
- `getCurrentConnectionCount()` / `getMaxConnections()`: estado actual.

**Integración Observer**: emite eventos `CONEXION`, `DESCONEXION`, `CONEXION_RECHAZADA` al `ServerActivitySource`.

**Por qué**: centraliza lógica de conexión y comunica cambios via Observer para que la consola vea todo en tiempo real.

### 4. `UserConnectionLimitExceededException`
**Ubicación**: `com.arquitectura.servidor.business.user`

Excepción lanzada cuando se intenta conectar usuario pero el límite está completo.

**Por qué**: distingue errores de límite de otros errores para mejor manejo.

### 5. `UserConnectionDemoRunner` (CommandLineRunner)
**Ubicación**: `com.arquitectura.servidor.presentation.console`

Simula conexiones/desconexiones al arrancar el servidor para demo.

**Por qué**: visualizar la funcionalidad sin cliente real.

## Flujo de Funcionamiento

1. **Arranque**: `ServerConsoleRunner` registra observador.
2. **Demo**: `UserConnectionDemoRunner` intenta conectar 6 usuarios (5 éxito, 1 rechazado).
3. **Observación**: cada evento se emite via `ServerActivitySource`.
4. **Consola**: `ConsoleActivityObserver` imprime todos los eventos en tiempo real.

## Archivos de Configuración

### `user.properties` (nuevo)
```properties
server.max.users=5
```

Cambiar este valor para ajustar límite de usuarios simultáneamente conectados.

## Pruebas Nuevas

`UserConnectionServiceTest`: 6 pruebas unitarias.
- Conexión bajo límite.
- Múltiples conexiones hasta límite.
- Rechazo cuando se excede.
- Desconexión y reasignación de espacio.
- Inmutabilidad de lista de conexiones.
- Validación de configuración.

## Cómo Modificar el Límite

Edita `src/main/resources/user.properties`:
```properties
server.max.users=10
```
Ejecuta el servidor y verás cómo permite hasta 10 conexiones simultáneamente.

