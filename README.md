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
- **Object Pool**: reutiliza workers de conexion para controlar recursos.
- **Hilo por conexion**: cada usuario conectado se procesa en su propio thread.

### Protocolo de Comunicacion (TCP/UDP)
- **Soporta**: TCP (conexion confiable) y UDP (sin garantia).
- **Configurable**: editar `protocol.properties` para cambiar protocolo.
- **Puerto configurable**: modificar puerto en `protocol.properties`.
- **Eventos**: PROTOCOLO (inicio/cierre de escucha).

## Configuracion

### user.properties
```properties
server.max.users=5
```

### protocol.properties
```properties
server.protocol=TCP
server.port=5000
```

Cambia `server.protocol` a `UDP` si necesitas protocolo sin garantia.

## Ejecucion

```powershell
.\mvnw.cmd spring-boot:run
```

Veras en consola:
- `INICIO`: servidor arrancado.
- `PROTOCOLO`: servidor escuchando (TCP/UDP en puerto).
- `HEARTBEAT`: pulsos periodicos.
- `CONEXION`: nuevo usuario conectado.
- `CONEXION_HILO`: hilo que procesa la conexion.
- `CONEXION_RECHAZADA`: limite alcanzado.
- `DESCONEXION`: usuario desconectado.
- `CIERRE`: servidor apagando.

## Pruebas

```powershell
.\mvnw.cmd test
```

Se ejecutan 34 pruebas unitarias:
- Observer pattern (notificacion, suscripcion, desuscripcion).
- Servicio de conexiones (limite, desconexion, excepciones).
- Object Pool de conexiones y ciclo de vida de workers.
- Protocolo de comunicacion (TCP, UDP, puerto).
- Salida en consola.

