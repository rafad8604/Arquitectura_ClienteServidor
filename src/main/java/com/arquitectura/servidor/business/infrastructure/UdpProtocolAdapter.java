package com.arquitectura.servidor.business.infrastructure;

import org.springframework.stereotype.Component;

@Component
public class UdpProtocolAdapter implements ProtocolAdapter {

    private boolean listening;

    @Override
    public CommunicationProtocol protocol() {
        return CommunicationProtocol.UDP;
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
        return "User Datagram Protocol - conexion sin garantia";
    }
}

