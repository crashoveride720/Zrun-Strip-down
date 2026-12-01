package p344g3;

import p405j4.AbstractC14744j;
import p405j4.InterfaceC14745k;
import p405j4.InterfaceC14753s;

/* JADX INFO: renamed from: g3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13819b extends AbstractC14744j {

    /* JADX INFO: renamed from: p */
    public final InterfaceC14753s f76786p;

    public C13819b(String str, InterfaceC14753s interfaceC14753s) {
        super(str);
        this.f76786p = interfaceC14753s;
    }

    @Override // p405j4.AbstractC14744j
    /* JADX INFO: renamed from: B */
    public InterfaceC14745k mo73319B(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f76786p.reset();
        }
        return this.f76786p.mo76492b(bArr, 0, i10);
    }
}
