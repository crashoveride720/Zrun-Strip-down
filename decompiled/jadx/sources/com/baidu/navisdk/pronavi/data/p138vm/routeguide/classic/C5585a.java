package com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.classic.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5585a extends C5586b {

    /* JADX INFO: renamed from: t */
    private int f27133t;

    /* JADX INFO: renamed from: u */
    private float f27134u;

    /* JADX INFO: renamed from: a */
    public final void m27206a(float f10) {
        this.f27134u = f10;
    }

    /* JADX INFO: renamed from: d */
    public final void m27207d(int i10) {
        this.f27133t = i10;
    }

    /* JADX INFO: renamed from: t */
    public final float m27208t() {
        return this.f27134u;
    }

    @Override // com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b
    public String toString() {
        return "RG3DGuidePanelShowModel(panelShowType=" + this.f27133t + ", exitProgress=" + this.f27134u + ") " + super.toString();
    }

    /* JADX INFO: renamed from: u */
    public final int m27209u() {
        return this.f27133t;
    }
}
