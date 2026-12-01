package p628t;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: renamed from: t.k */
/* JADX INFO: loaded from: classes.dex */
public final class C18557k {

    /* JADX INFO: renamed from: a */
    public final a f94353a;

    /* JADX INFO: renamed from: t.k$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89954a(long j10);

        /* JADX INFO: renamed from: b */
        void mo89955b(Surface surface);

        /* JADX INFO: renamed from: c */
        void mo89956c(long j10);

        /* JADX INFO: renamed from: d */
        void mo89957d(String str);

        /* JADX INFO: renamed from: e */
        String mo89958e();

        /* JADX INFO: renamed from: f */
        void mo89959f();

        /* JADX INFO: renamed from: g */
        void mo89960g(int i10);

        Surface getSurface();

        /* JADX INFO: renamed from: h */
        Object mo89961h();
    }

    public C18557k(int i10, Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f94353a = new C18561o(i10, surface);
        } else if (i11 >= 28) {
            this.f94353a = new C18560n(i10, surface);
        } else {
            this.f94353a = new C18559m(i10, surface);
        }
    }

    /* JADX INFO: renamed from: j */
    public static C18557k m89944j(Object obj) {
        a aVarM89963j;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            aVarM89963j = C18561o.m89964k((OutputConfiguration) obj);
        } else {
            aVarM89963j = i10 >= 28 ? C18560n.m89963j((OutputConfiguration) obj) : C18559m.m89962i((OutputConfiguration) obj);
        }
        if (aVarM89963j == null) {
            return null;
        }
        return new C18557k(aVarM89963j);
    }

    /* JADX INFO: renamed from: a */
    public void m89945a(Surface surface) {
        this.f94353a.mo89955b(surface);
    }

    /* JADX INFO: renamed from: b */
    public void m89946b() {
        this.f94353a.mo89959f();
    }

    /* JADX INFO: renamed from: c */
    public String m89947c() {
        return this.f94353a.mo89958e();
    }

    /* JADX INFO: renamed from: d */
    public Surface m89948d() {
        return this.f94353a.getSurface();
    }

    /* JADX INFO: renamed from: e */
    public void m89949e(long j10) {
        this.f94353a.mo89956c(j10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C18557k) {
            return this.f94353a.equals(((C18557k) obj).f94353a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m89950f(int i10) {
        this.f94353a.mo89960g(i10);
    }

    /* JADX INFO: renamed from: g */
    public void m89951g(String str) {
        this.f94353a.mo89957d(str);
    }

    /* JADX INFO: renamed from: h */
    public void m89952h(long j10) {
        this.f94353a.mo89954a(j10);
    }

    public int hashCode() {
        return this.f94353a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Object m89953i() {
        return this.f94353a.mo89961h();
    }

    public C18557k(OutputConfiguration outputConfiguration) {
        this.f94353a = C18561o.m89964k(outputConfiguration);
    }

    public C18557k(a aVar) {
        this.f94353a = aVar;
    }
}
