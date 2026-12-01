package p279d9;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p010a9.C0170g;
import p365h9.C14195j;
import p510o8.C16710i;
import p510o8.C16721t;
import p743y0.C20363a;

/* JADX INFO: renamed from: d9.c */
/* JADX INFO: loaded from: classes3.dex */
public class C13044c {

    /* JADX INFO: renamed from: c */
    public static final C16721t<?, ?, ?> f73515c = new C16721t<>(Object.class, Object.class, Object.class, Collections.singletonList(new C16710i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new C0170g(), null)), null);

    /* JADX INFO: renamed from: a */
    public final C20363a<C14195j, C16721t<?, ?, ?>> f73516a = new C20363a<>();

    /* JADX INFO: renamed from: b */
    public final AtomicReference<C14195j> f73517b = new AtomicReference<>();

    /* JADX INFO: renamed from: a */
    public <Data, TResource, Transcode> C16721t<Data, TResource, Transcode> m70219a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C16721t<Data, TResource, Transcode> c16721t;
        C14195j c14195jM70220b = m70220b(cls, cls2, cls3);
        synchronized (this.f73516a) {
            c16721t = (C16721t) this.f73516a.get(c14195jM70220b);
        }
        this.f73517b.set(c14195jM70220b);
        return c16721t;
    }

    /* JADX INFO: renamed from: b */
    public final C14195j m70220b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C14195j andSet = this.f73517b.getAndSet(null);
        if (andSet == null) {
            andSet = new C14195j();
        }
        andSet.m74652a(cls, cls2, cls3);
        return andSet;
    }

    /* JADX INFO: renamed from: c */
    public boolean m70221c(C16721t<?, ?, ?> c16721t) {
        return f73515c.equals(c16721t);
    }

    /* JADX INFO: renamed from: d */
    public void m70222d(Class<?> cls, Class<?> cls2, Class<?> cls3, C16721t<?, ?, ?> c16721t) {
        synchronized (this.f73516a) {
            C20363a<C14195j, C16721t<?, ?, ?>> c20363a = this.f73516a;
            C14195j c14195j = new C14195j(cls, cls2, cls3);
            if (c16721t == null) {
                c16721t = f73515c;
            }
            c20363a.put(c14195j, c16721t);
        }
    }
}
