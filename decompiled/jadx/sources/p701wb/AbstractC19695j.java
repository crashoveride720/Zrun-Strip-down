package p701wb;

import com.baidu.p055ar.C3007c0;
import java.util.ArrayDeque;
import p456ld.C15678a;
import p701wb.AbstractC19693h;
import p701wb.C19691f;
import p701wb.C19692g;

/* JADX INFO: renamed from: wb.j */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19695j<I extends C19692g, O extends AbstractC19693h, E extends C19691f> implements InterfaceC19689d<I, O, E> {

    /* JADX INFO: renamed from: a */
    public final Thread f98386a;

    /* JADX INFO: renamed from: b */
    public final Object f98387b = new Object();

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<I> f98388c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final ArrayDeque<O> f98389d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e */
    public final I[] f98390e;

    /* JADX INFO: renamed from: f */
    public final O[] f98391f;

    /* JADX INFO: renamed from: g */
    public int f98392g;

    /* JADX INFO: renamed from: h */
    public int f98393h;

    /* JADX INFO: renamed from: i */
    public I f98394i;

    /* JADX INFO: renamed from: j */
    public E f98395j;

    /* JADX INFO: renamed from: k */
    public boolean f98396k;

    /* JADX INFO: renamed from: l */
    public boolean f98397l;

    /* JADX INFO: renamed from: m */
    public int f98398m;

    /* JADX INFO: renamed from: wb.j$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC19695j.this.m94211t();
        }
    }

    public AbstractC19695j(I[] iArr, O[] oArr) {
        this.f98390e = iArr;
        this.f98392g = iArr.length;
        for (int i10 = 0; i10 < this.f98392g; i10++) {
            ((I[]) this.f98390e)[i10] = mo94198g();
        }
        this.f98391f = oArr;
        this.f98393h = oArr.length;
        for (int i11 = 0; i11 < this.f98393h; i11++) {
            ((O[]) this.f98391f)[i11] = mo94199h();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f98386a = aVar;
        aVar.start();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m94197f() {
        return !this.f98388c.isEmpty() && this.f98393h > 0;
    }

    @Override // p701wb.InterfaceC19689d
    public final void flush() {
        synchronized (this.f98387b) {
            try {
                this.f98396k = true;
                this.f98398m = 0;
                I i10 = this.f98394i;
                if (i10 != null) {
                    m94208q(i10);
                    this.f98394i = null;
                }
                while (!this.f98388c.isEmpty()) {
                    m94208q(this.f98388c.removeFirst());
                }
                while (!this.f98389d.isEmpty()) {
                    this.f98389d.removeFirst().mo94194r();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract I mo94198g();

    /* JADX INFO: renamed from: h */
    public abstract O mo94199h();

    /* JADX INFO: renamed from: i */
    public abstract E mo94200i(Throwable th2);

    /* JADX INFO: renamed from: j */
    public abstract E mo94201j(I i10, O o10, boolean z10);

    /* JADX INFO: renamed from: k */
    public final boolean m94202k() throws InterruptedException {
        E e10;
        synchronized (this.f98387b) {
            while (!this.f98397l && !m94197f()) {
                try {
                    this.f98387b.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f98397l) {
                return false;
            }
            I iRemoveFirst = this.f98388c.removeFirst();
            O[] oArr = this.f98391f;
            int i10 = this.f98393h - 1;
            this.f98393h = i10;
            O o10 = oArr[i10];
            boolean z10 = this.f98396k;
            this.f98396k = false;
            if (iRemoveFirst.m94174n()) {
                o10.m94169e(4);
            } else {
                if (iRemoveFirst.m94173m()) {
                    o10.m94169e(Integer.MIN_VALUE);
                }
                try {
                    e10 = (E) mo94201j(iRemoveFirst, o10, z10);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) mo94200i(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) mo94200i(e12);
                }
                if (e10 != null) {
                    synchronized (this.f98387b) {
                        this.f98395j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f98387b) {
                try {
                    if (this.f98396k) {
                        o10.mo94194r();
                    } else {
                        boolean zM94173m = o10.m94173m();
                        int i11 = this.f98398m;
                        if (zM94173m) {
                            this.f98398m = i11 + 1;
                            o10.mo94194r();
                        } else {
                            o10.f98380c = i11;
                            this.f98398m = 0;
                            this.f98389d.addLast(o10);
                        }
                    }
                    m94208q(iRemoveFirst);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return true;
        }
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final I mo94184d() throws C19691f {
        I i10;
        synchronized (this.f98387b) {
            m94206o();
            C15678a.m80394f(this.f98394i == null);
            int i11 = this.f98392g;
            if (i11 == 0) {
                i10 = null;
            } else {
                I[] iArr = this.f98390e;
                int i12 = i11 - 1;
                this.f98392g = i12;
                i10 = iArr[i12];
            }
            this.f98394i = i10;
        }
        return i10;
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final O mo94182a() throws C19691f {
        synchronized (this.f98387b) {
            try {
                m94206o();
                if (this.f98389d.isEmpty()) {
                    return null;
                }
                return this.f98389d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m94205n() {
        if (m94197f()) {
            this.f98387b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends wb.f */
    /* JADX INFO: renamed from: o */
    public final void m94206o() throws C19691f, E {
        E e10 = this.f98395j;
        if (e10 != null) {
            throw e10;
        }
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void mo94183c(I i10) throws C19691f {
        synchronized (this.f98387b) {
            m94206o();
            C15678a.m80389a(i10 == this.f98394i);
            this.f98388c.addLast(i10);
            m94205n();
            this.f98394i = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m94208q(I i10) {
        i10.mo76911f();
        I[] iArr = this.f98390e;
        int i11 = this.f98392g;
        this.f98392g = i11 + 1;
        iArr[i11] = i10;
    }

    /* JADX INFO: renamed from: r */
    public void m94209r(O o10) {
        synchronized (this.f98387b) {
            m94210s(o10);
            m94205n();
        }
    }

    @Override // p701wb.InterfaceC19689d
    public void release() {
        synchronized (this.f98387b) {
            this.f98397l = true;
            this.f98387b.notify();
        }
        try {
            this.f98386a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m94210s(O o10) {
        o10.mo76911f();
        O[] oArr = this.f98391f;
        int i10 = this.f98393h;
        this.f98393h = i10 + 1;
        oArr[i10] = o10;
    }

    /* JADX INFO: renamed from: t */
    public final void m94211t() {
        do {
            try {
            } catch (InterruptedException e10) {
                C3007c0.m13286a(e10);
                return;
            }
        } while (m94202k());
    }

    /* JADX INFO: renamed from: u */
    public final void m94212u(int i10) {
        C15678a.m80394f(this.f98392g == this.f98390e.length);
        for (I i11 : this.f98390e) {
            i11.m94190s(i10);
        }
    }
}
