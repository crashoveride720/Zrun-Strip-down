package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: renamed from: androidx.lifecycle.t0 */
/* JADX INFO: loaded from: classes.dex */
public class C1056t0 {

    /* JADX INFO: renamed from: a */
    public final C1051r f4584a;

    /* JADX INFO: renamed from: b */
    public final Handler f4585b;

    /* JADX INFO: renamed from: c */
    public a f4586c;

    /* JADX INFO: renamed from: androidx.lifecycle.t0$a */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C1051r f4587a;

        /* JADX INFO: renamed from: b */
        public final AbstractC1035j.a f4588b;

        /* JADX INFO: renamed from: c */
        public boolean f4589c;

        public a(C1051r c1051r, AbstractC1035j.a aVar) {
            c1051r.getClass();
            aVar.getClass();
            this.f4587a = c1051r;
            this.f4588b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4589c) {
                return;
            }
            this.f4587a.m5337i(this.f4588b);
            this.f4589c = true;
        }
    }

    public C1056t0(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        this.f4584a = new C1051r(lifecycleOwner);
        this.f4585b = new Handler();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1035j m5354a() {
        return this.f4584a;
    }

    /* JADX INFO: renamed from: b */
    public void m5355b() {
        m5359f(AbstractC1035j.a.ON_START);
    }

    /* JADX INFO: renamed from: c */
    public void m5356c() {
        m5359f(AbstractC1035j.a.ON_CREATE);
    }

    /* JADX INFO: renamed from: d */
    public void m5357d() {
        m5359f(AbstractC1035j.a.ON_STOP);
        m5359f(AbstractC1035j.a.ON_DESTROY);
    }

    /* JADX INFO: renamed from: e */
    public void m5358e() {
        m5359f(AbstractC1035j.a.ON_START);
    }

    /* JADX INFO: renamed from: f */
    public final void m5359f(AbstractC1035j.a aVar) {
        a aVar2 = this.f4586c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f4584a, aVar);
        this.f4586c = aVar3;
        this.f4585b.postAtFrontOfQueue(aVar3);
    }
}
