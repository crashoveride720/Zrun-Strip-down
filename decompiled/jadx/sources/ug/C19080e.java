package ug;

import p732xg.C20164a;

/* JADX INFO: renamed from: ug.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C19080e extends AbstractC19082g {

    /* JADX INFO: renamed from: c */
    public final short f96747c;

    /* JADX INFO: renamed from: d */
    public final short f96748d;

    public C19080e(AbstractC19082g abstractC19082g, int i10, int i11) {
        super(abstractC19082g);
        this.f96747c = (short) i10;
        this.f96748d = (short) i11;
    }

    @Override // ug.AbstractC19082g
    /* JADX INFO: renamed from: c */
    public void mo92475c(C20164a c20164a, byte[] bArr) {
        c20164a.m95397c(this.f96747c, this.f96748d);
    }

    public String toString() {
        short s10 = this.f96747c;
        short s11 = this.f96748d;
        return "<" + Integer.toBinaryString((s10 & ((1 << s11) - 1)) | (1 << s11) | (1 << this.f96748d)).substring(1) + '>';
    }
}
