package okhttp3;

import java.io.IOException;
import p614rp.C18264z0;

/* JADX INFO: loaded from: classes5.dex */
public interface Call extends Cloneable {

    public interface Factory {
        Call newCall(Request request);
    }

    void cancel();

    Call clone();

    void enqueue(Callback callback);

    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();

    C18264z0 timeout();
}
