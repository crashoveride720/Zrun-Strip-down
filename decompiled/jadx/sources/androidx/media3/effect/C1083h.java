package androidx.media3.effect;

import androidx.media3.effect.C1083h;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p718x2.C19876l1;
import p718x2.C19933z2;

/* JADX INFO: renamed from: androidx.media3.effect.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1083h implements InterfaceC1084i.b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17584s f4944a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1084i f4945b;

    /* JADX INFO: renamed from: c */
    public final C1093r f4946c;

    /* JADX INFO: renamed from: d */
    public final Queue<C19933z2> f4947d = new ArrayDeque();

    /* JADX INFO: renamed from: e */
    public int f4948e;

    public C1083h(InterfaceC17584s interfaceC17584s, InterfaceC1084i interfaceC1084i, C1093r c1093r) {
        this.f4944a = interfaceC17584s;
        this.f4945b = interfaceC1084i;
        this.f4946c = c1093r;
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: b */
    public synchronized void mo5605b() {
        this.f4948e = 0;
        this.f4947d.clear();
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: e */
    public synchronized void mo5592e() {
        final C19933z2 c19933z2Poll = this.f4947d.poll();
        if (c19933z2Poll == null) {
            this.f4948e++;
            return;
        }
        this.f4946c.m5764j(new C1093r.b() { // from class: x2.m1
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1083h c1083h = this.f98748a;
                C19933z2 c19933z2 = c19933z2Poll;
                c1083h.f4945b.mo5581j(c1083h.f4944a, c19933z2.f98832a, c19933z2.f98833b);
            }
        });
        C19933z2 c19933z2Peek = this.f4947d.peek();
        if (c19933z2Peek != null && c19933z2Peek.f98833b == Long.MIN_VALUE) {
            C1093r c1093r = this.f4946c;
            InterfaceC1084i interfaceC1084i = this.f4945b;
            Objects.requireNonNull(interfaceC1084i);
            c1093r.m5764j(new C19876l1(interfaceC1084i));
            this.f4947d.remove();
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized int m5683f() {
        return this.f4947d.size();
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m5684g(final C17586t c17586t, final long j10) {
        try {
            if (this.f4948e > 0) {
                this.f4946c.m5764j(new C1093r.b() { // from class: x2.k1
                    @Override // androidx.media3.effect.C1093r.b
                    public final void run() {
                        C1083h c1083h = this.f98721a;
                        c1083h.f4945b.mo5581j(c1083h.f4944a, c17586t, j10);
                    }
                });
                this.f4948e--;
            } else {
                this.f4947d.add(new C19933z2(c17586t, j10));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m5685h() {
        try {
            if (this.f4947d.isEmpty()) {
                C1093r c1093r = this.f4946c;
                InterfaceC1084i interfaceC1084i = this.f4945b;
                Objects.requireNonNull(interfaceC1084i);
                c1093r.m5764j(new C19876l1(interfaceC1084i));
            } else {
                this.f4947d.add(new C19933z2(C17586t.f89707f, Long.MIN_VALUE));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
