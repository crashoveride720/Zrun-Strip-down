package p471m2;

import com.baidu.p057b.p065d.C3573d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p272d2.C12946b;
import p739xn.C20221e0;
import p765yn.C20808w;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: m2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C15856f {

    /* JADX INFO: renamed from: a */
    public final C15855e f84130a;

    /* JADX INFO: renamed from: b */
    public final Map<String, AutoCloseable> f84131b;

    /* JADX INFO: renamed from: c */
    public final Set<AutoCloseable> f84132c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f84133d;

    public C15856f(InterfaceC20877n0 interfaceC20877n0, AutoCloseable... autoCloseableArr) {
        interfaceC20877n0.getClass();
        autoCloseableArr.getClass();
        this.f84130a = new C15855e();
        this.f84131b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f84132c = linkedHashSet;
        m81091e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", C15852b.m81084a(interfaceC20877n0));
        C20808w.m97741B(linkedHashSet, autoCloseableArr);
    }

    /* JADX INFO: renamed from: d */
    public final void m81090d(AutoCloseable autoCloseable) {
        autoCloseable.getClass();
        if (this.f84133d) {
            m81093g(autoCloseable);
            return;
        }
        synchronized (this.f84130a) {
            this.f84132c.add(autoCloseable);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m81091e(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        str.getClass();
        autoCloseable.getClass();
        if (this.f84133d) {
            m81093g(autoCloseable);
            return;
        }
        synchronized (this.f84130a) {
            autoCloseable2 = (AutoCloseable) this.f84131b.put(str, autoCloseable);
        }
        m81093g(autoCloseable2);
    }

    /* JADX INFO: renamed from: f */
    public final void m81092f() {
        if (this.f84133d) {
            return;
        }
        this.f84133d = true;
        synchronized (this.f84130a) {
            try {
                Iterator it = this.f84131b.values().iterator();
                while (it.hasNext()) {
                    m81093g((AutoCloseable) it.next());
                }
                Iterator it2 = this.f84132c.iterator();
                while (it2.hasNext()) {
                    m81093g((AutoCloseable) it2.next());
                }
                this.f84132c.clear();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m81093g(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                C12946b.m69853a(autoCloseable);
            } catch (Exception e10) {
                C3573d.m15456a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final <T extends AutoCloseable> T m81094h(String str) {
        T t10;
        str.getClass();
        synchronized (this.f84130a) {
            t10 = (T) this.f84131b.get(str);
        }
        return t10;
    }

    public C15856f(InterfaceC20877n0 interfaceC20877n0) {
        interfaceC20877n0.getClass();
        this.f84130a = new C15855e();
        this.f84131b = new LinkedHashMap();
        this.f84132c = new LinkedHashSet();
        m81091e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", C15852b.m81084a(interfaceC20877n0));
    }

    public C15856f(AutoCloseable... autoCloseableArr) {
        autoCloseableArr.getClass();
        this.f84130a = new C15855e();
        this.f84131b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f84132c = linkedHashSet;
        C20808w.m97741B(linkedHashSet, autoCloseableArr);
    }

    public C15856f() {
        this.f84130a = new C15855e();
        this.f84131b = new LinkedHashMap();
        this.f84132c = new LinkedHashSet();
    }
}
