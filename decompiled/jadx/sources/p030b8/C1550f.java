package p030b8;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: renamed from: b8.f */
/* JADX INFO: loaded from: classes.dex */
public class C1550f {

    /* JADX INFO: renamed from: a */
    public final String f7158a;

    /* JADX INFO: renamed from: b */
    public final C1550f f7159b;

    /* JADX INFO: renamed from: c */
    public final String f7160c;

    /* JADX INFO: renamed from: d */
    public final C1550f[] f7161d;

    /* JADX INFO: renamed from: e */
    public final C1549e[] f7162e;

    public C1550f(Throwable th2, Set<Throwable> set) {
        set.add(th2);
        this.f7158a = th2.getMessage();
        if (th2.getCause() == null || set.contains(th2.getCause())) {
            this.f7159b = null;
        } else {
            this.f7159b = new C1550f(th2.getCause(), set);
        }
        this.f7160c = th2.getClass().getName();
        Throwable[] suppressed = th2.getSuppressed();
        LinkedList linkedList = new LinkedList();
        int length = suppressed.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!set.contains(suppressed[i10])) {
                linkedList.add(new C1550f(suppressed[i10], set));
            }
        }
        this.f7161d = (C1550f[]) linkedList.toArray(new C1550f[0]);
        StackTraceElement[] stackTrace = th2.getStackTrace();
        this.f7162e = new C1549e[stackTrace.length];
        int length2 = stackTrace.length;
        for (int i11 = 0; i11 < length2; i11++) {
            this.f7162e[i11] = new C1549e(stackTrace[i11]);
        }
    }

    /* JADX INFO: renamed from: a */
    public C1550f m8165a() {
        return this.f7159b;
    }

    /* JADX INFO: renamed from: b */
    public String m8166b() {
        return this.f7160c;
    }

    /* JADX INFO: renamed from: c */
    public String m8167c() {
        return this.f7158a;
    }

    /* JADX INFO: renamed from: d */
    public C1549e[] m8168d() {
        return this.f7162e;
    }

    /* JADX INFO: renamed from: e */
    public C1550f[] m8169e() {
        return this.f7161d;
    }

    public C1550f(Throwable th2) {
        this(th2, Collections.newSetFromMap(new IdentityHashMap()));
    }
}
