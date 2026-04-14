package com.arquitectura.servidor.business.user;

import com.arquitectura.servidor.business.activity.ServerActivitySource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class UserConnectionService {

    private final List<UserConnection> activeConnections = new CopyOnWriteArrayList<>();
    private final UserConnectionConfig config;
    private final ServerActivitySource activitySource;

    public UserConnectionService(UserConnectionConfig config, ServerActivitySource activitySource) {
        this.config = config;
        this.activitySource = activitySource;
    }

    public UserConnection connect(String username) throws UserConnectionLimitExceededException {
        if (activeConnections.size() >= config.getMaxUsers()) {
            String message = String.format("Límite de usuarios alcanzado. Máximo: %d, Actuales: %d",
                    config.getMaxUsers(), activeConnections.size());
            activitySource.emitActivity("CONEXION_RECHAZADA", "Usuario '" + username + "' rechazado: " + message);
            throw new UserConnectionLimitExceededException(message);
        }

        UserConnection connection = UserConnection.of(username);
        activeConnections.add(connection);
        activitySource.emitActivity("CONEXION", String.format("Usuario '%s' conectado. (%d/%d)",
                username, activeConnections.size(), config.getMaxUsers()));
        return connection;
    }

    public void disconnect(String userId) {
        UserConnection removed = activeConnections.stream()
                .filter(c -> c.userId().equals(userId))
                .findFirst()
                .orElse(null);

        if (removed != null) {
            activeConnections.remove(removed);
            activitySource.emitActivity("DESCONEXION", String.format("Usuario '%s' desconectado. (%d/%d)",
                    removed.username(), activeConnections.size(), config.getMaxUsers()));
        }
    }

    public List<UserConnection> getActiveConnections() {
        return List.copyOf(activeConnections);
    }

    public int getCurrentConnectionCount() {
        return activeConnections.size();
    }

    public int getMaxConnections() {
        return config.getMaxUsers();
    }
}

