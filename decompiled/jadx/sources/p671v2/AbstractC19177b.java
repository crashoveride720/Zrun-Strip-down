package p671v2;

import java.util.ArrayList;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: v2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19177b implements InterfaceC19182f {

    /* JADX INFO: renamed from: a */
    public final boolean f96985a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<InterfaceC19176a0> f96986b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c */
    public int f96987c;

    /* JADX INFO: renamed from: d */
    public C19189m f96988d;

    public AbstractC19177b(boolean z10) {
        this.f96985a = z10;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: n */
    public final void mo72532n(InterfaceC19176a0 interfaceC19176a0) {
        C18598a.m90016e(interfaceC19176a0);
        if (this.f96986b.contains(interfaceC19176a0)) {
            return;
        }
        this.f96986b.add(interfaceC19176a0);
        this.f96987c++;
    }

    /* JADX INFO: renamed from: o */
    public final void m92674o(int i10) {
        C19189m c19189m = (C19189m) C18643w0.m90423h(this.f96988d);
        for (int i11 = 0; i11 < this.f96987c; i11++) {
            this.f96986b.get(i11).mo75728f(this, c19189m, this.f96985a, i10);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m92675p() {
        C19189m c19189m = (C19189m) C18643w0.m90423h(this.f96988d);
        for (int i10 = 0; i10 < this.f96987c; i10++) {
            this.f96986b.get(i10).mo75726c(this, c19189m, this.f96985a);
        }
        this.f96988d = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m92676q(C19189m c19189m) {
        for (int i10 = 0; i10 < this.f96987c; i10++) {
            this.f96986b.get(i10).mo75725b(this, c19189m, this.f96985a);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m92677r(C19189m c19189m) {
        this.f96988d = c19189m;
        for (int i10 = 0; i10 < this.f96987c; i10++) {
            this.f96986b.get(i10).mo75727d(this, c19189m, this.f96985a);
        }
    }
}
