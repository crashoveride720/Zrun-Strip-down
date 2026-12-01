package p614rp;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: renamed from: rp.x0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18260x0 extends C18212c {

    /* JADX INFO: renamed from: a */
    public final Socket f93414a;

    public C18260x0(Socket socket) {
        socket.getClass();
        this.f93414a = socket;
    }

    @Override // p614rp.C18212c
    public IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // p614rp.C18212c
    public void timedOut() {
        try {
            this.f93414a.close();
        } catch (AssertionError e10) {
            if (!C18219e0.m88562e(e10)) {
                throw e10;
            }
            C18222f0.f93326a.log(Level.WARNING, "Failed to close timed out socket " + this.f93414a, (Throwable) e10);
        } catch (Exception e11) {
            C18222f0.f93326a.log(Level.WARNING, "Failed to close timed out socket " + this.f93414a, (Throwable) e11);
        }
    }
}
