package com.arquitectura.servidor.business.infrastructure;

import org.springframework.stereotype.Component;

@Component
public class TcpProtocolAdapter implements ProtocolAdapter {

    private boolean listening;

    @Override
    public CommunicationProtocol protocol() {
        return CommunicationProtocol.TCP;
    }

    @Override
    public void start(int port) {
        listening = true;
    }

    @Override
    public void stop() {
        listening = false;
    }

    @Override
    public boolean isListening() {
        return listening;
    }

    @Override
    public String description() {
        return "Transmission Control Protocol - conexion confiable";
    }
}

