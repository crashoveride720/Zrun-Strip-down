package p400j;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.C0792j1;
import androidx.core.view.C0800l1;
import androidx.core.view.InterfaceC0796k1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: j.h */
/* JADX INFO: loaded from: classes.dex */
public class C14708h {

    /* JADX INFO: renamed from: c */
    public Interpolator f80299c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0796k1 f80300d;

    /* JADX INFO: renamed from: e */
    public boolean f80301e;

    /* JADX INFO: renamed from: b */
    public long f80298b = -1;

    /* JADX INFO: renamed from: f */
    public final C0800l1 f80302f = new a();

    /* JADX INFO: renamed from: a */
    public final ArrayList<C0792j1> f80297a = new ArrayList<>();

    /* JADX INFO: renamed from: j.h$a */
    public class a extends C0800l1 {

        /* JADX INFO: renamed from: a */
        public boolean f80303a = false;

        /* JADX INFO: renamed from: b */
        public int f80304b = 0;

        public a() {
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: b */
        public void mo1893b(View view) {
            int i10 = this.f80304b + 1;
            this.f80304b = i10;
            if (i10 == C14708h.this.f80297a.size()) {
                InterfaceC0796k1 interfaceC0796k1 = C14708h.this.f80300d;
                if (interfaceC0796k1 != null) {
                    interfaceC0796k1.mo1893b(null);
                }
                m76390d();
            }
        }

        @Override // androidx.core.view.C0800l1, androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: c */
        public void mo1894c(View view) {
            if (this.f80303a) {
                return;
            }
            this.f80303a = true;
            InterfaceC0796k1 interfaceC0796k1 = C14708h.this.f80300d;
            if (interfaceC0796k1 != null) {
                interfaceC0796k1.mo1894c(null);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m76390d() {
            this.f80304b = 0;
            this.f80303a = false;
            C14708h.this.m76383b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m76382a() {
        if (this.f80301e) {
            Iterator<C0792j1> it = this.f80297a.iterator();
            while (it.hasNext()) {
                it.next().m4201c();
            }
            this.f80301e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m76383b() {
        this.f80301e = false;
    }

    /* JADX INFO: renamed from: c */
    public C14708h m76384c(C0792j1 c0792j1) {
        if (!this.f80301e) {
            this.f80297a.add(c0792j1);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C14708h m76385d(C0792j1 c0792j1, C0792j1 c0792j2) {
        this.f80297a.add(c0792j1);
        c0792j2.m4207i(c0792j1.m4202d());
        this.f80297a.add(c0792j2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C14708h m76386e(long j10) {
        if (!this.f80301e) {
            this.f80298b = j10;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C14708h m76387f(Interpolator interpolator) {
        if (!this.f80301e) {
            this.f80299c = interpolator;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C14708h m76388g(InterfaceC0796k1 interfaceC0796k1) {
        if (!this.f80301e) {
            this.f80300d = interfaceC0796k1;
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m76389h() {
        if (this.f80301e) {
            return;
        }
        for (C0792j1 c0792j1 : this.f80297a) {
            long j10 = this.f80298b;
            if (j10 >= 0) {
                c0792j1.m4203e(j10);
            }
            Interpolator interpolator = this.f80299c;
            if (interpolator != null) {
                c0792j1.m4204f(interpolator);
            }
            if (this.f80300d != null) {
                c0792j1.m4205g(this.f80302f);
            }
            c0792j1.m4209k();
        }
        this.f80301e = true;
    }
}
