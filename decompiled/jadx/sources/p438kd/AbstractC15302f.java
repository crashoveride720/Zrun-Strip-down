package p438kd;

import java.util.ArrayList;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: kd.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15302f implements InterfaceC15317n {

    /* JADX INFO: renamed from: a */
    public final boolean f82742a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<InterfaceC15313k0> f82743b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c */
    public int f82744c;

    /* JADX INFO: renamed from: d */
    public C15321r f82745d;

    public AbstractC15302f(boolean z10) {
        this.f82742a = z10;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: m */
    public final void mo79196m(InterfaceC15313k0 interfaceC15313k0) {
        C15678a.m80393e(interfaceC15313k0);
        if (this.f82743b.contains(interfaceC15313k0)) {
            return;
        }
        this.f82743b.add(interfaceC15313k0);
        this.f82744c++;
    }

    /* JADX INFO: renamed from: n */
    public final void m79197n(int i10) {
        C15321r c15321r = (C15321r) C15703m0.m80634j(this.f82745d);
        for (int i11 = 0; i11 < this.f82744c; i11++) {
            this.f82743b.get(i11).mo79218d(this, c15321r, this.f82742a, i10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m79198o() {
        C15321r c15321r = (C15321r) C15703m0.m80634j(this.f82745d);
        for (int i10 = 0; i10 < this.f82744c; i10++) {
            this.f82743b.get(i10).mo79219f(this, c15321r, this.f82742a);
        }
        this.f82745d = null;
    }

    /* JADX INFO: renamed from: p */
    public final void m79199p(C15321r c15321r) {
        for (int i10 = 0; i10 < this.f82744c; i10++) {
            this.f82743b.get(i10).mo79217c(this, c15321r, this.f82742a);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m79200q(C15321r c15321r) {
        this.f82745d = c15321r;
        for (int i10 = 0; i10 < this.f82744c; i10++) {
            this.f82743b.get(i10).mo79220g(this, c15321r, this.f82742a);
        }
    }
}
