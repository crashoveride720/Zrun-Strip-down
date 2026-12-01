package p671v2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import p416jg.C14880c;

/* JADX INFO: renamed from: v2.t */
/* JADX INFO: loaded from: classes.dex */
public class C19196t extends C19186j {

    /* JADX INFO: renamed from: b */
    public final C19189m f97087b;

    /* JADX INFO: renamed from: c */
    public final int f97088c;

    public C19196t(C19189m c19189m, int i10, int i11) {
        super(m92727b(i10, i11));
        this.f97087b = c19189m;
        this.f97088c = i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m92727b(int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            return 2001;
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static C19196t m92728c(IOException iOException, C19189m c19189m, int i10) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else {
            i11 = (message == null || !C14880c.m77251e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i11 == 2007 ? new C19195s(iOException, c19189m) : new C19196t(iOException, c19189m, i11, i10);
    }

    public C19196t(String str, C19189m c19189m, int i10, int i11) {
        super(str, m92727b(i10, i11));
        this.f97087b = c19189m;
        this.f97088c = i11;
    }

    public C19196t(IOException iOException, C19189m c19189m, int i10, int i11) {
        super(iOException, m92727b(i10, i11));
        this.f97087b = c19189m;
        this.f97088c = i11;
    }

    public C19196t(String str, IOException iOException, C19189m c19189m, int i10, int i11) {
        super(str, iOException, m92727b(i10, i11));
        this.f97087b = c19189m;
        this.f97088c = i11;
    }
}
