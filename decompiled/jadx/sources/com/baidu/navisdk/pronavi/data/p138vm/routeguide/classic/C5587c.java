package com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.classic.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5587c extends C5586b {

    /* JADX INFO: renamed from: t */
    private int f27156t;

    /* JADX INFO: renamed from: u */
    private float f27157u;

    /* JADX INFO: renamed from: v */
    private boolean f27158v;

    /* JADX INFO: renamed from: a */
    public final void m27252a(float f10) {
        this.f27157u = f10;
    }

    /* JADX INFO: renamed from: d */
    public final void m27253d(int i10) {
        this.f27156t = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m27254e(boolean z10) {
        this.f27158v = z10;
    }

    @Override // com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b
    /* JADX INFO: renamed from: s */
    public void mo27247s() {
        super.mo27247s();
        this.f27158v = false;
    }

    /* JADX INFO: renamed from: t */
    public final float m27255t() {
        return this.f27157u;
    }

    @Override // com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b
    public String toString() {
        return "RGMultiGuidePanelShowModel(panelShowType=" + this.f27156t + ", exitProgress=" + this.f27157u + ") " + super.toString();
    }

    /* JADX INFO: renamed from: u */
    public final int m27256u() {
        return this.f27156t;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m27257v() {
        return this.f27158v;
    }
}
