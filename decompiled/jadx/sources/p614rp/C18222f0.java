package p614rp;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import p687vo.C19614g0;

/* JADX INFO: renamed from: rp.f0 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C18222f0 {

    /* JADX INFO: renamed from: a */
    public static final Logger f93326a = Logger.getLogger("okio.Okio");

    /* JADX INFO: renamed from: b */
    public static final InterfaceC18258w0 m88575b(File file) throws FileNotFoundException {
        file.getClass();
        return C18219e0.m88566i(new FileOutputStream(file, true));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m88576c(AssertionError assertionError) {
        assertionError.getClass();
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? C19614g0.m93895a0(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC18258w0 m88577d(File file) throws FileNotFoundException {
        file.getClass();
        return m88581h(file, false, 1, null);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18258w0 m88578e(File file, boolean z10) throws FileNotFoundException {
        file.getClass();
        return C18219e0.m88566i(new FileOutputStream(file, z10));
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC18258w0 m88579f(OutputStream outputStream) {
        outputStream.getClass();
        return new C18234k0(outputStream, new C18264z0());
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC18258w0 m88580g(Socket socket) throws IOException {
        socket.getClass();
        C18260x0 c18260x0 = new C18260x0(socket);
        OutputStream outputStream = socket.getOutputStream();
        outputStream.getClass();
        return c18260x0.sink(new C18234k0(outputStream, c18260x0));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC18258w0 m88581h(File file, boolean z10, int i10, Object obj) throws FileNotFoundException {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return C18219e0.m88565h(file, z10);
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC18262y0 m88582i(File file) throws FileNotFoundException {
        file.getClass();
        return new C18263z(new FileInputStream(file), C18264z0.NONE);
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC18262y0 m88583j(InputStream inputStream) {
        inputStream.getClass();
        return new C18263z(inputStream, new C18264z0());
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC18262y0 m88584k(Socket socket) throws IOException {
        socket.getClass();
        C18260x0 c18260x0 = new C18260x0(socket);
        InputStream inputStream = socket.getInputStream();
        inputStream.getClass();
        return c18260x0.source(new C18263z(inputStream, c18260x0));
    }
}
