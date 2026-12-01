package p269d;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: d.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12931v {

    /* JADX INFO: renamed from: a */
    public boolean f73200a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<InterfaceC12912c> f73201b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    public InterfaceC16556a<C20221e0> f73202c;

    public AbstractC12931v(boolean z10) {
        this.f73200a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m69786a(InterfaceC12912c interfaceC12912c) {
        interfaceC12912c.getClass();
        this.f73201b.add(interfaceC12912c);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC16556a<C20221e0> m69787b() {
        return this.f73202c;
    }

    /* JADX INFO: renamed from: c */
    public void mo4910c() {
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo4911d();

    /* JADX INFO: renamed from: e */
    public void mo4912e(C12910b c12910b) {
        c12910b.getClass();
    }

    /* JADX INFO: renamed from: f */
    public void mo4913f(C12910b c12910b) {
        c12910b.getClass();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m69788g() {
        return this.f73200a;
    }

    /* JADX INFO: renamed from: h */
    public final void m69789h() {
        Iterator<T> it = this.f73201b.iterator();
        while (it.hasNext()) {
            ((InterfaceC12912c) it.next()).cancel();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m69790i(InterfaceC12912c interfaceC12912c) {
        interfaceC12912c.getClass();
        this.f73201b.remove(interfaceC12912c);
    }

    /* JADX INFO: renamed from: j */
    public final void m69791j(boolean z10) {
        this.f73200a = z10;
        InterfaceC16556a<C20221e0> interfaceC16556a = this.f73202c;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m69792k(InterfaceC16556a<C20221e0> interfaceC16556a) {
        this.f73202c = interfaceC16556a;
    }
}
