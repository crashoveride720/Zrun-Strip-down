package p720x4;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p631t2.C18598a;
import p631t2.C18640v;
import p631t2.InterfaceC18634s;

/* JADX INFO: renamed from: x4.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20029u1 {

    /* JADX INFO: renamed from: a */
    public final C19991l f99398a;

    /* JADX INFO: renamed from: b */
    public final C18640v<C20030u2.e> f99399b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18634s f99400c;

    /* JADX INFO: renamed from: d */
    public final C20010p2 f99401d;

    /* JADX INFO: renamed from: e */
    public final AtomicInteger f99402e = new AtomicInteger();

    /* JADX INFO: renamed from: f */
    public C20010p2 f99403f;

    public C20029u1(C19991l c19991l, C18640v<C20030u2.e> c18640v, InterfaceC18634s interfaceC18634s, C20010p2 c20010p2) {
        this.f99398a = c19991l;
        this.f99399b = c18640v;
        this.f99400c = interfaceC18634s;
        this.f99401d = c20010p2;
        this.f99403f = c20010p2;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m95042c(C20010p2 c20010p2) {
        try {
            C18598a.m90018g(this.f99402e.getAndDecrement() > 0);
            C20010p2.b bVarM94979a = this.f99403f.m94979a();
            if (!Objects.equals(c20010p2.f99311b, this.f99401d.f99311b)) {
                bVarM94979a.m94981b(c20010p2.f99311b);
            }
            if (!Objects.equals(c20010p2.f99312c, this.f99401d.f99312c)) {
                bVarM94979a.m94984e(c20010p2.f99312c);
            }
            int i10 = c20010p2.f99310a;
            if (i10 != this.f99401d.f99310a) {
                bVarM94979a.m94983d(i10);
            }
            int i11 = c20010p2.f99313d;
            if (i11 != this.f99401d.f99313d) {
                bVarM94979a.m94982c(i11);
            }
            final C20010p2 c20010p2M94980a = bVarM94979a.m94980a();
            this.f99403f = c20010p2M94980a;
            if (this.f99402e.get() == 0 && !this.f99401d.equals(this.f99403f)) {
                this.f99400c.mo90197g(new Runnable() { // from class: x4.s1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20029u1 c20029u1 = this.f99388a;
                        c20029u1.f99399b.m90330j(-1, new C18640v.a() { // from class: x4.t1
                            @Override // p631t2.C18640v.a
                            public final void invoke(Object obj) {
                                C20029u1 c20029u2 = c20029u1;
                                ((C20030u2.e) obj).onFallbackApplied(c20029u2.f99398a, c20029u2.f99401d, c20010p2);
                            }
                        });
                    }
                });
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m95043d(int i10) {
        this.f99402e.set(i10);
    }
}
