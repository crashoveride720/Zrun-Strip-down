package p348g7;

import android.os.SystemClock;
import java.io.File;

/* JADX INFO: renamed from: g7.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13887j {

    /* JADX INFO: renamed from: a */
    public static final C13887j f77198a = new C13887j();

    /* JADX INFO: renamed from: b */
    public static final File f77199b = new File("/proc/self/fd");

    /* JADX INFO: renamed from: c */
    public static int f77200c = 30;

    /* JADX INFO: renamed from: d */
    public static long f77201d = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: e */
    public static boolean f77202e = true;

    /* JADX INFO: renamed from: a */
    public final boolean m73663a() {
        int i10 = f77200c;
        f77200c = i10 + 1;
        return i10 >= 30 || SystemClock.uptimeMillis() > f77201d + ((long) 30000);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m73664b(InterfaceC13897t interfaceC13897t) {
        try {
            if (m73663a()) {
                f77200c = 0;
                f77201d = SystemClock.uptimeMillis();
                String[] list = f77199b.list();
                if (list == null) {
                    list = new String[0];
                }
                int length = list.length;
                boolean z10 = length < 800;
                f77202e = z10;
                if (!z10 && interfaceC13897t != null) {
                    InterfaceC13897t.a aVar = InterfaceC13897t.a.Warn;
                    if (interfaceC13897t.m73681a().compareTo(aVar) <= 0) {
                        interfaceC13897t.m73682b("FileDescriptorCounter", aVar, "Unable to allocate more hardware bitmaps. Number of used file descriptors: " + length, null);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f77202e;
    }
}
