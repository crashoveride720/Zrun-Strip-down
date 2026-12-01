package okhttp3;

import p614rp.C18241o;

/* JADX INFO: loaded from: classes5.dex */
public interface WebSocket {

    public interface Factory {
        WebSocket newWebSocket(Request request, WebSocketListener webSocketListener);
    }

    void cancel();

    boolean close(int i10, String str);

    long queueSize();

    Request request();

    boolean send(String str);

    boolean send(C18241o c18241o);
}
