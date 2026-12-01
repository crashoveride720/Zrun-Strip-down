package p754yb;

import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import p456ld.C15681b0;
import p514oc.C16743b;

/* JADX INFO: renamed from: yb.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C20601t {

    /* JADX INFO: renamed from: a */
    public final C15681b0 f101364a = new C15681b0(10);

    /* JADX INFO: renamed from: a */
    public Metadata m97149a(InterfaceC20590i interfaceC20590i, C16743b.a aVar) throws Throwable {
        Metadata metadataM83852e = null;
        int i10 = 0;
        while (true) {
            try {
                interfaceC20590i.mo97096k(this.f101364a.m80439d(), 0, 10);
                this.f101364a.m80434P(0);
                if (this.f101364a.m80425G() != 4801587) {
                    break;
                }
                this.f101364a.m80435Q(3);
                int iM80421C = this.f101364a.m80421C();
                int i11 = iM80421C + 10;
                if (metadataM83852e == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f101364a.m80439d(), 0, bArr, 0, 10);
                    interfaceC20590i.mo97096k(bArr, 10, iM80421C);
                    metadataM83852e = new C16743b(aVar).m83852e(bArr, i11);
                } else {
                    interfaceC20590i.mo97092g(iM80421C);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97092g(i10);
        return metadataM83852e;
    }
}
