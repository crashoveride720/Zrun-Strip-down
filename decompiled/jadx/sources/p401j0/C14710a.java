package p401j0;

import java.util.ArrayDeque;

/* JADX INFO: renamed from: j0.a */
/* JADX INFO: loaded from: classes.dex */
public class C14710a<T> {

    /* JADX INFO: renamed from: a */
    public final int f80307a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<T> f80308b;

    /* JADX INFO: renamed from: c */
    public final Object f80309c = new Object();

    /* JADX INFO: renamed from: d */
    public final InterfaceC14712c<T> f80310d;

    public C14710a(int i10, InterfaceC14712c<T> interfaceC14712c) {
        this.f80307a = i10;
        this.f80308b = new ArrayDeque<>(i10);
        this.f80310d = interfaceC14712c;
    }

    /* JADX INFO: renamed from: a */
    public T m76396a() {
        T tRemoveLast;
        synchronized (this.f80309c) {
            tRemoveLast = this.f80308b.removeLast();
        }
        return tRemoveLast;
    }

    /* JADX INFO: renamed from: b */
    public void m76397b(T t10) {
        T tM76396a;
        synchronized (this.f80309c) {
            try {
                tM76396a = this.f80308b.size() >= this.f80307a ? m76396a() : null;
                this.f80308b.addFirst(t10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        InterfaceC14712c<T> interfaceC14712c = this.f80310d;
        if (interfaceC14712c == null || tM76396a == null) {
            return;
        }
        interfaceC14712c.mo76414a(tM76396a);
    }

    /* JADX INFO: renamed from: c */
    public boolean m76398c() {
        boolean zIsEmpty;
        synchronized (this.f80309c) {
            zIsEmpty = this.f80308b.isEmpty();
        }
        return zIsEmpty;
    }
}
