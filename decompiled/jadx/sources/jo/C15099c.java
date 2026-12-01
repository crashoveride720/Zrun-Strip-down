package jo;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p739xn.C20220e;

/* JADX INFO: renamed from: jo.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15099c {
    /* JADX INFO: renamed from: a */
    public static final void m78093a(Closeable closeable, Throwable th2) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                C20220e.m95598a(th2, th3);
            }
        }
    }
}
