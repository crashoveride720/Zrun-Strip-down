package p032bc;

import java.util.Collections;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19284a;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: bc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C1578a extends AbstractC1582e {

    /* JADX INFO: renamed from: e */
    public static final int[] f7212e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    public boolean f7213b;

    /* JADX INFO: renamed from: c */
    public boolean f7214c;

    /* JADX INFO: renamed from: d */
    public int f7215d;

    public C1578a(InterfaceC20606y interfaceC20606y) {
        super(interfaceC20606y);
    }

    @Override // p032bc.AbstractC1582e
    /* JADX INFO: renamed from: b */
    public boolean mo8240b(C15681b0 c15681b0) throws AbstractC1582e.a {
        if (this.f7213b) {
            c15681b0.m80435Q(1);
        } else {
            int iM80422D = c15681b0.m80422D();
            int i10 = (iM80422D >> 4) & 15;
            this.f7215d = i10;
            if (i10 == 2) {
                this.f7236a.mo88149e(new C18822o1.b().m91474e0("audio/mpeg").m91451H(1).m91475f0(f7212e[(iM80422D >> 2) & 3]).m91448E());
                this.f7214c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f7236a.mo88149e(new C18822o1.b().m91474e0(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m91451H(1).m91475f0(8000).m91448E());
                this.f7214c = true;
            } else if (i10 != 10) {
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Audio format not supported: ");
                sb2.append(i10);
                throw new AbstractC1582e.a(sb2.toString());
            }
            this.f7213b = true;
        }
        return true;
    }

    @Override // p032bc.AbstractC1582e
    /* JADX INFO: renamed from: c */
    public boolean mo8241c(C15681b0 c15681b0, long j10) throws C18798j2 {
        if (this.f7215d == 2) {
            int iM80436a = c15681b0.m80436a();
            this.f7236a.m97150a(c15681b0, iM80436a);
            this.f7236a.mo88146b(j10, 1, iM80436a, 0, null);
            return true;
        }
        int iM80422D = c15681b0.m80422D();
        if (iM80422D != 0 || this.f7214c) {
            if (this.f7215d == 10 && iM80422D != 1) {
                return false;
            }
            int iM80436a2 = c15681b0.m80436a();
            this.f7236a.m97150a(c15681b0, iM80436a2);
            this.f7236a.mo88146b(j10, 1, iM80436a2, 0, null);
            return true;
        }
        int iM80436a3 = c15681b0.m80436a();
        byte[] bArr = new byte[iM80436a3];
        c15681b0.m80445j(bArr, 0, iM80436a3);
        C19284a.b bVarM93142e = C19284a.m93142e(bArr);
        this.f7236a.mo88149e(new C18822o1.b().m91474e0("audio/mp4a-latm").m91452I(bVarM93142e.f97416c).m91451H(bVarM93142e.f97415b).m91475f0(bVarM93142e.f97414a).m91463T(Collections.singletonList(bArr)).m91448E());
        this.f7214c = true;
        return false;
    }
}
