# Servidor (Consola) - Observer

Este modulo implementa un servidor de consola usando el patron **Observer** de forma simple:

- `Observable`: contrato para registrar, remover y notificar observadores.
- `Observer`: contrato para recibir cambios.
- `ServerActivitySource`: observado concreto que emite eventos de actividad.
- `ConsoleActivityObserver`: observador concreto que imprime en consola.

## Ejecucion

```powershell
.\mvnw.cmd spring-boot:run
```

Veras en consola eventos como `INICIO`, `HEARTBEAT` y `CIERRE`.

## Pruebas

```powershell
.\mvnw.cmd test
```

