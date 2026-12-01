package p692w2;

import com.baidu.p055ar.C3007c0;
import java.util.ArrayDeque;
import p631t2.C18598a;
import p692w2.AbstractC19653g;
import p692w2.C19651e;
import p692w2.C19652f;

/* JADX INFO: renamed from: w2.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19654h<I extends C19652f, O extends AbstractC19653g, E extends C19651e> implements InterfaceC19650d<I, O, E> {

    /* JADX INFO: renamed from: a */
    public final Thread f98256a;

    /* JADX INFO: renamed from: e */
    public final I[] f98260e;

    /* JADX INFO: renamed from: f */
    public final O[] f98261f;

    /* JADX INFO: renamed from: g */
    public int f98262g;

    /* JADX INFO: renamed from: h */
    public int f98263h;

    /* JADX INFO: renamed from: i */
    public I f98264i;

    /* JADX INFO: renamed from: j */
    public E f98265j;

    /* JADX INFO: renamed from: k */
    public boolean f98266k;

    /* JADX INFO: renamed from: l */
    public boolean f98267l;

    /* JADX INFO: renamed from: m */
    public int f98268m;

    /* JADX INFO: renamed from: b */
    public final Object f98257b = new Object();

    /* JADX INFO: renamed from: n */
    public long f98269n = -9223372036854775807L;

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<I> f98258c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final ArrayDeque<O> f98259d = new ArrayDeque<>();

    /* JADX INFO: renamed from: w2.h$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC19654h.this.m94073v();
        }
    }

    public AbstractC19654h(I[] iArr, O[] oArr) {
        this.f98260e = iArr;
        this.f98262g = iArr.length;
        for (int i10 = 0; i10 < this.f98262g; i10++) {
            ((I[]) this.f98260e)[i10] = mo9034i();
        }
        this.f98261f = oArr;
        this.f98263h = oArr.length;
        for (int i11 = 0; i11 < this.f98263h; i11++) {
            ((O[]) this.f98261f)[i11] = mo9035j();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f98256a = aVar;
        aVar.start();
    }

    @Override // p692w2.InterfaceC19650d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void mo78862c(I i10) throws C19651e {
        synchronized (this.f98257b) {
            m94069r();
            C18598a.m90012a(i10 == this.f98264i);
            this.f98258c.addLast(i10);
            m94068q();
            this.f98264i = null;
        }
    }

    @Override // p692w2.InterfaceC19650d
    /* JADX INFO: renamed from: f */
    public final void mo78864f(long j10) {
        synchronized (this.f98257b) {
            try {
                C18598a.m90018g(this.f98262g == this.f98260e.length || this.f98266k);
                this.f98269n = j10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p692w2.InterfaceC19650d
    public final void flush() {
        synchronized (this.f98257b) {
            try {
                this.f98266k = true;
                this.f98268m = 0;
                I i10 = this.f98264i;
                if (i10 != null) {
                    m94070s(i10);
                    this.f98264i = null;
                }
                while (!this.f98258c.isEmpty()) {
                    m94070s(this.f98258c.removeFirst());
                }
                while (!this.f98259d.isEmpty()) {
                    this.f98259d.removeFirst().mo9040s();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m94063h() {
        return !this.f98258c.isEmpty() && this.f98263h > 0;
    }

    /* JADX INFO: renamed from: i */
    public abstract I mo9034i();

    /* JADX INFO: renamed from: j */
    public abstract O mo9035j();

    /* JADX INFO: renamed from: k */
    public abstract E mo9036k(Throwable th2);

    /* JADX INFO: renamed from: l */
    public abstract E mo9037l(I i10, O o10, boolean z10);

    /* JADX INFO: renamed from: m */
    public final boolean m94064m() throws InterruptedException {
        E e10;
        synchronized (this.f98257b) {
            while (!this.f98267l && !m94063h()) {
                try {
                    this.f98257b.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f98267l) {
                return false;
            }
            I iRemoveFirst = this.f98258c.removeFirst();
            O[] oArr = this.f98261f;
            int i10 = this.f98263h - 1;
            this.f98263h = i10;
            O o10 = oArr[i10];
            boolean z10 = this.f98266k;
            this.f98266k = false;
            if (iRemoveFirst.m94044l()) {
                o10.m94041e(4);
            } else {
                o10.f98253b = iRemoveFirst.f98247f;
                if (iRemoveFirst.m94045m()) {
                    o10.m94041e(134217728);
                }
                if (!m94067p(iRemoveFirst.f98247f)) {
                    o10.f98255d = true;
                }
                try {
                    e10 = (E) mo9037l(iRemoveFirst, o10, z10);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) mo9036k(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) mo9036k(e12);
                }
                if (e10 != null) {
                    synchronized (this.f98257b) {
                        this.f98265j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f98257b) {
                try {
                    if (this.f98266k) {
                        o10.mo9040s();
                    } else {
                        boolean z11 = o10.f98255d;
                        int i11 = this.f98268m;
                        if (z11) {
                            this.f98268m = i11 + 1;
                            o10.mo9040s();
                        } else {
                            o10.f98254c = i11;
                            this.f98268m = 0;
                            this.f98259d.addLast(o10);
                        }
                    }
                    m94070s(iRemoveFirst);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return true;
        }
    }

    @Override // p692w2.InterfaceC19650d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final I mo78863d() throws C19651e {
        I i10;
        synchronized (this.f98257b) {
            m94069r();
            C18598a.m90018g(this.f98264i == null);
            int i11 = this.f98262g;
            if (i11 == 0) {
                i10 = null;
            } else {
                I[] iArr = this.f98260e;
                int i12 = i11 - 1;
                this.f98262g = i12;
                i10 = iArr[i12];
            }
            this.f98264i = i10;
        }
        return i10;
    }

    @Override // p692w2.InterfaceC19650d, p041c3.InterfaceC2102b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final O mo9033a() throws C19651e {
        synchronized (this.f98257b) {
            try {
                m94069r();
                if (this.f98259d.isEmpty()) {
                    return null;
                }
                return this.f98259d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m94067p(long j10) {
        boolean z10;
        synchronized (this.f98257b) {
            long j11 = this.f98269n;
            z10 = j11 == -9223372036854775807L || j10 >= j11;
        }
        return z10;
    }

    /* JADX INFO: renamed from: q */
    public final void m94068q() {
        if (m94063h()) {
            this.f98257b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends w2.e */
    /* JADX INFO: renamed from: r */
    public final void m94069r() throws C19651e, E {
        E e10 = this.f98265j;
        if (e10 != null) {
            throw e10;
        }
    }

    @Override // p692w2.InterfaceC19650d
    public void release() {
        synchronized (this.f98257b) {
            this.f98267l = true;
            this.f98257b.notify();
        }
        try {
            this.f98256a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m94070s(I i10) {
        i10.mo9047f();
        I[] iArr = this.f98260e;
        int i11 = this.f98262g;
        this.f98262g = i11 + 1;
        iArr[i11] = i10;
    }

    /* JADX INFO: renamed from: t */
    public void m94071t(O o10) {
        synchronized (this.f98257b) {
            m94072u(o10);
            m94068q();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m94072u(O o10) {
        o10.mo9047f();
        O[] oArr = this.f98261f;
        int i10 = this.f98263h;
        this.f98263h = i10 + 1;
        oArr[i10] = o10;
    }

    /* JADX INFO: renamed from: v */
    public final void m94073v() {
        do {
            try {
            } catch (InterruptedException e10) {
                C3007c0.m13286a(e10);
                return;
            }
        } while (m94064m());
    }

    /* JADX INFO: renamed from: w */
    public final void m94074w(int i10) {
        C18598a.m90018g(this.f98262g == this.f98260e.length);
        for (I i11 : this.f98260e) {
            i11.m94057t(i10);
        }
    }
}
