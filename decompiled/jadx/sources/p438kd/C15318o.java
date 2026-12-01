package p438kd;

import java.io.IOException;

/* JADX INFO: renamed from: kd.o */
/* JADX INFO: loaded from: classes3.dex */
public class C15318o extends IOException {

    /* JADX INFO: renamed from: a */
    public final int f82788a;

    public C15318o(int i10) {
        this.f82788a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79221a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof C15318o) && ((C15318o) cause).f82788a == 2008) {
                return true;
            }
        }
        return false;
    }

    public C15318o(Throwable th2, int i10) {
        super(th2);
        this.f82788a = i10;
    }

    public C15318o(String str, int i10) {
        super(str);
        this.f82788a = i10;
    }

    public C15318o(String str, Throwable th2, int i10) {
        super(str, th2);
        this.f82788a = i10;
    }
}
