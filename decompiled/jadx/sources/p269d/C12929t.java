package p269d;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: d.t */
/* JADX INFO: loaded from: classes.dex */
public final class C12929t {

    /* JADX INFO: renamed from: a */
    public final Executor f73192a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16556a<C20221e0> f73193b;

    /* JADX INFO: renamed from: c */
    public final Object f73194c;

    /* JADX INFO: renamed from: d */
    public int f73195d;

    /* JADX INFO: renamed from: e */
    public boolean f73196e;

    /* JADX INFO: renamed from: f */
    public boolean f73197f;

    /* JADX INFO: renamed from: g */
    public final List<InterfaceC16556a<C20221e0>> f73198g;

    /* JADX INFO: renamed from: h */
    public final Runnable f73199h;

    public C12929t(Executor executor, InterfaceC16556a<C20221e0> interfaceC16556a) {
        executor.getClass();
        interfaceC16556a.getClass();
        this.f73192a = executor;
        this.f73193b = interfaceC16556a;
        this.f73194c = new Object();
        this.f73198g = new ArrayList();
        this.f73199h = new Runnable() { // from class: d.s
            @Override // java.lang.Runnable
            public final void run() {
                C12929t.m69783a(this.f73191a);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m69783a(C12929t c12929t) {
        synchronized (c12929t.f73194c) {
            try {
                c12929t.f73196e = false;
                if (c12929t.f73195d == 0 && !c12929t.f73197f) {
                    c12929t.f73193b.invoke();
                    c12929t.m69784b();
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m69784b() {
        synchronized (this.f73194c) {
            try {
                this.f73197f = true;
                Iterator<T> it = this.f73198g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC16556a) it.next()).invoke();
                }
                this.f73198g.clear();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m69785c() {
        boolean z10;
        synchronized (this.f73194c) {
            z10 = this.f73197f;
        }
        return z10;
    }
}
