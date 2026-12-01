package p631t2;

import android.os.Looper;
import p416jg.InterfaceC14884g;

/* JADX INFO: renamed from: t2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C18608f<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18634s f94438a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18634s f94439b;

    /* JADX INFO: renamed from: c */
    public final a<T> f94440c;

    /* JADX INFO: renamed from: d */
    public T f94441d;

    /* JADX INFO: renamed from: e */
    public T f94442e;

    /* JADX INFO: renamed from: f */
    public int f94443f;

    /* JADX INFO: renamed from: t2.f$a */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo90053a(T t10, T t11);
    }

    public C18608f(T t10, Looper looper, Looper looper2, InterfaceC18614i interfaceC18614i, a<T> aVar) {
        this.f94438a = interfaceC18614i.mo90080d(looper, null);
        this.f94439b = interfaceC18614i.mo90080d(looper2, null);
        this.f94441d = t10;
        this.f94442e = t10;
        this.f94440c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m90044a(final C18608f c18608f, InterfaceC14884g interfaceC14884g) {
        final T t10 = (T) interfaceC14884g.apply(c18608f.f94442e);
        c18608f.f94442e = t10;
        c18608f.m90049f(new Runnable() { // from class: t2.e
            @Override // java.lang.Runnable
            public final void run() {
                C18608f.m90046c(this.f94436a, t10);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m90045b(C18608f c18608f, Object obj) {
        if (c18608f.f94443f == 0) {
            c18608f.m90052i(obj);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m90046c(C18608f c18608f, Object obj) {
        int i10 = c18608f.f94443f - 1;
        c18608f.f94443f = i10;
        if (i10 == 0) {
            c18608f.m90052i(obj);
        }
    }

    /* JADX INFO: renamed from: d */
    public T m90047d() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.f94439b.mo90203m()) {
            return this.f94441d;
        }
        C18598a.m90018g(looperMyLooper == this.f94438a.mo90203m());
        return this.f94442e;
    }

    /* JADX INFO: renamed from: e */
    public void m90048e(Runnable runnable) {
        if (this.f94438a.mo90203m().getThread().isAlive()) {
            this.f94438a.mo90197g(runnable);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m90049f(Runnable runnable) {
        if (this.f94439b.mo90203m().getThread().isAlive()) {
            this.f94439b.mo90197g(runnable);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m90050g(final T t10) {
        this.f94442e = t10;
        m90049f(new Runnable() { // from class: t2.c
            @Override // java.lang.Runnable
            public final void run() {
                C18608f.m90045b(this.f94432a, t10);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public void m90051h(InterfaceC14884g<T, T> interfaceC14884g, final InterfaceC14884g<T, T> interfaceC14884g2) {
        C18598a.m90018g(Looper.myLooper() == this.f94439b.mo90203m());
        this.f94443f++;
        m90048e(new Runnable() { // from class: t2.d
            @Override // java.lang.Runnable
            public final void run() {
                C18608f.m90044a(this.f94434a, interfaceC14884g2);
            }
        });
        m90052i(interfaceC14884g.apply(this.f94441d));
    }

    /* JADX INFO: renamed from: i */
    public final void m90052i(T t10) {
        T t11 = this.f94441d;
        this.f94441d = t10;
        if (t11.equals(t10)) {
            return;
        }
        this.f94440c.mo90053a(t11, t10);
    }
}
