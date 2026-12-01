package p413jc;

import java.io.IOException;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;

/* JADX INFO: renamed from: jc.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C14824j implements InterfaceC14826l.b {

    /* JADX INFO: renamed from: b */
    public boolean f80773b;

    /* JADX INFO: renamed from: a */
    public int f80772a = 0;

    /* JADX INFO: renamed from: c */
    public boolean f80774c = true;

    @Override // p413jc.InterfaceC14826l.b
    /* JADX INFO: renamed from: a */
    public InterfaceC14826l mo76871a(InterfaceC14826l.a aVar) throws IOException {
        int i10 = this.f80772a;
        if ((i10 != 1 || C15703m0.f83822a < 23) && (i10 != 0 || C15703m0.f83822a < 31)) {
            return new C14838x.b().mo76871a(aVar);
        }
        int iM80736i = C15714w.m80736i(aVar.f80782c.f95614l);
        String strValueOf = String.valueOf(C15703m0.m80629g0(iM80736i));
        C15710s.m80714f("DMCodecAdapterFactory", strValueOf.length() != 0 ? "Creating an asynchronous MediaCodec adapter for track type ".concat(strValueOf) : new String("Creating an asynchronous MediaCodec adapter for track type "));
        return new C14816b.b(iM80736i, this.f80773b, this.f80774c).mo76871a(aVar);
    }
}
