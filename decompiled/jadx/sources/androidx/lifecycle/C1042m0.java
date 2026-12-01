package androidx.lifecycle;

import java.io.Closeable;
import p430k5.C15239d;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.lifecycle.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1042m0 implements InterfaceC1043n, Closeable {

    /* JADX INFO: renamed from: a */
    public final String f4553a;

    /* JADX INFO: renamed from: b */
    public final C1038k0 f4554b;

    /* JADX INFO: renamed from: c */
    public boolean f4555c;

    public C1042m0(String str, C1038k0 c1038k0) {
        str.getClass();
        c1038k0.getClass();
        this.f4553a = str;
        this.f4554b = c1038k0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: d */
    public final void m5316d(C15239d c15239d, AbstractC1035j abstractC1035j) {
        c15239d.getClass();
        abstractC1035j.getClass();
        if (this.f4555c) {
            C18248r0.m88772a("Already attached to lifecycleOwner");
            return;
        }
        this.f4555c = true;
        abstractC1035j.mo5293a(this);
        c15239d.m78880g(this.f4553a, this.f4554b.m5308c());
    }

    /* JADX INFO: renamed from: g */
    public final C1038k0 m5317g() {
        return this.f4554b;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5318j() {
        return this.f4555c;
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        if (aVar == AbstractC1035j.a.ON_DESTROY) {
            this.f4555c = false;
            lifecycleOwner.getLifecycle().mo5296d(this);
        }
    }
}
