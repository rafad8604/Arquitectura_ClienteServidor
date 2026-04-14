# Servidor (Consola) - Observer

Este modulo implementa un servidor de consola usando el patron **Observer** de forma simple:

## Patrones de Diseno

### Observer Pattern
- `Observable`: contrato para registrar, remover y notificar observadores.
- `Observer`: contrato para recibir cambios.
- `ServerActivitySource`: observado concreto que emite eventos de actividad.
- `ConsoleActivityObserver`: observador concreto que imprime en consola.

## Funcionalidades

### Gestion de Conexiones de Usuarios
- **Limite de usuarios**: máximo 5 conectados simultáneamente.
- **Configurable**: editar `user.properties` para cambiar el limite.
- **Eventos**: CONEXION, DESCONEXION, CONEXION_RECHAZADA.
- **Servicio**: `UserConnectionService` maneja conexiones/desconexiones.

## Configuracion

### user.properties
```properties
server.max.users=5
```

Cambia el valor para ajustar el maximo de usuarios permitidos.

## Ejecucion

```powershell
.\mvnw.cmd spring-boot:run
```

Veras en consola:
- `INICIO`: servidor arrancado.
- `HEARTBEAT`: pulsos periodicos.
- `CONEXION`: nuevo usuario conectado.
- `CONEXION_RECHAZADA`: limite alcanzado.
- `DESCONEXION`: usuario desconectado.
- `CIERRE`: servidor apagando.

## Pruebas

```powershell
.\mvnw.cmd test
```

Se ejecutan 10 pruebas unitarias:
- Observer pattern (notificación, suscripción, desuscripción).
- Servicio de conexiones (limite, desconexión, excepciones).
- Salida en consola.

