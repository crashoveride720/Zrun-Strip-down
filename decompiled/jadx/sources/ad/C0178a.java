package ad;

import java.util.List;
import p456ld.C15681b0;
import p755yc.AbstractC20612e;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: ad.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C0178a extends AbstractC20612e {

    /* JADX INFO: renamed from: o */
    public final C0179b f697o;

    public C0178a(List<byte[]> list) {
        super("DvbDecoder");
        C15681b0 c15681b0 = new C15681b0(list.get(0));
        this.f697o = new C0179b(c15681b0.m80428J(), c15681b0.m80428J());
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f697o.m838r();
        }
        return new C0180c(this.f697o.m837b(bArr, i10));
    }
}
