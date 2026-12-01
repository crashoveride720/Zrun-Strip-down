package p671v2;

import java.io.IOException;

/* JADX INFO: renamed from: v2.j */
/* JADX INFO: loaded from: classes.dex */
public class C19186j extends IOException {

    /* JADX INFO: renamed from: a */
    public final int f97015a;

    public C19186j(int i10) {
        this.f97015a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m92683a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof C19186j) && ((C19186j) cause).f97015a == 2008) {
                return true;
            }
        }
        return false;
    }

    public C19186j(Throwable th2, int i10) {
        super(th2);
        this.f97015a = i10;
    }

    public C19186j(String str, int i10) {
        super(str);
        this.f97015a = i10;
    }

    public C19186j(String str, Throwable th2, int i10) {
        super(str, th2);
        this.f97015a = i10;
    }
}
