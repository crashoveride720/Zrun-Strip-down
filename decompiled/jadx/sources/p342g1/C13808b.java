package p342g1;

import p039c1.C2094k;
import p039c1.C2097n;
import p039c1.InterfaceC2096m;
import p357h1.AbstractInterpolatorC14101o;

/* JADX INFO: renamed from: g1.b */
/* JADX INFO: loaded from: classes.dex */
public class C13808b extends AbstractInterpolatorC14101o {

    /* JADX INFO: renamed from: a */
    public C2097n f76760a;

    /* JADX INFO: renamed from: b */
    public C2094k f76761b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2096m f76762c;

    public C13808b() {
        C2097n c2097n = new C2097n();
        this.f76760a = c2097n;
        this.f76762c = c2097n;
    }

    @Override // p357h1.AbstractInterpolatorC14101o
    /* JADX INFO: renamed from: a */
    public float mo3331a() {
        return this.f76762c.mo9014a();
    }

    /* JADX INFO: renamed from: b */
    public void m73273b(float f10, float f11, float f12, float f13, float f14, float f15) {
        C2097n c2097n = this.f76760a;
        this.f76762c = c2097n;
        c2097n.m9020d(f10, f11, f12, f13, f14, f15);
    }

    /* JADX INFO: renamed from: c */
    public boolean m73274c() {
        return this.f76762c.mo9015b();
    }

    /* JADX INFO: renamed from: d */
    public void m73275d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        if (this.f76761b == null) {
            this.f76761b = new C2094k();
        }
        C2094k c2094k = this.f76761b;
        this.f76762c = c2094k;
        c2094k.m9017d(f10, f11, f12, f13, f14, f15, f16, i10);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return this.f76762c.getInterpolation(f10);
    }
}
