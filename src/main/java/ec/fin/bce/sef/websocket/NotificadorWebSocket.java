package ec.fin.bce.sef.websocket;

import jakarta.websocket.ClientEndpoint;
import jakarta.websocket.ContainerProvider;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.WebSocketContainer;

import java.net.URI;

@ClientEndpoint
public class NotificadorWebSocket {

    private Session userSession = null;

    public NotificadorWebSocket(URI endpointURI) throws Exception {
        WebSocketContainer container = ContainerProvider.getWebSocketContainer();
        container.connectToServer(this, endpointURI);
    }

    @OnOpen
    public void onOpen(Session userSession) {
        this.userSession = userSession;
    }

    @jakarta.websocket.OnMessage
    public void onMessage(String message) {
        // Ignoramos o simplemente logueamos la respuesta del servidor para que Tyrus no arroje
        // "IllegalStateException: Text message handler not found"
        System.out.println("Cliente REST recibio ack: " + message);
    }

    public void sendMessage(String message) throws Exception {
        if (this.userSession != null && this.userSession.isOpen()) {
            this.userSession.getBasicRemote().sendText(message);
        }
    }

    public void desconectar() {
        if (this.userSession != null && this.userSession.isOpen()) {
            try {
                this.userSession.close();
            } catch (Exception e) {
                System.err.println("Error al cerrar sesion WebSocket: " + e.getMessage());
            }
        }
    }
}
