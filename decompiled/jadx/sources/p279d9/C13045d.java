package p279d9;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p365h9.C14195j;
import p743y0.C20363a;

/* JADX INFO: renamed from: d9.d */
/* JADX INFO: loaded from: classes3.dex */
public class C13045d {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<C14195j> f73518a = new AtomicReference<>();

    /* JADX INFO: renamed from: b */
    public final C20363a<C14195j, List<Class<?>>> f73519b = new C20363a<>();

    /* JADX INFO: renamed from: a */
    public List<Class<?>> m70223a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        C14195j andSet = this.f73518a.getAndSet(null);
        if (andSet == null) {
            andSet = new C14195j(cls, cls2, cls3);
        } else {
            andSet.m74652a(cls, cls2, cls3);
        }
        synchronized (this.f73519b) {
            list = this.f73519b.get(andSet);
        }
        this.f73518a.set(andSet);
        return list;
    }

    /* JADX INFO: renamed from: b */
    public void m70224b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f73519b) {
            this.f73519b.put(new C14195j(cls, cls2, cls3), list);
        }
    }
}
