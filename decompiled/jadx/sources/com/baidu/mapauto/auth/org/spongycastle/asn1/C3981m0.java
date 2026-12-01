package com.baidu.mapauto.auth.org.spongycastle.asn1;

import androidx.recyclerview.widget.C1178w;
import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3981m0 extends AbstractC3947b {
    public C3981m0(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    /* JADX INFO: renamed from: a */
    public static C3981m0 m17336a(Object obj) {
        if (obj == null || (obj instanceof C3981m0)) {
            return (C3981m0) obj;
        }
        if (obj instanceof C3973j1) {
            C3973j1 c3973j1 = (C3973j1) obj;
            return new C3981m0(c3973j1.f19966a, c3973j1.f19967b);
        }
        if (!(obj instanceof byte[])) {
            C1178w.m6392a(C3930a.m17285a("illegal object in getInstance: "), obj.getClass().getName());
            return null;
        }
        try {
            return (C3981m0) AbstractC3996r.m17349a((byte[]) obj);
        } catch (Exception e10) {
            StringBuilder sbM17285a = C3930a.m17285a("encoding error in getInstance: ");
            sbM17285a.append(e10.toString());
            throw new IllegalArgumentException(sbM17285a.toString());
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        return C4007u1.m17356a(this.f19966a.length + 1) + 1 + this.f19966a.length + 1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        byte[] bArr = this.f19966a;
        int i10 = this.f19967b;
        byte[] bArrM17368a = C4020a.m17368a(bArr);
        if (i10 > 0) {
            int length = bArr.length - 1;
            bArrM17368a[length] = (byte) ((255 << i10) & bArrM17368a[length]);
        }
        int length2 = bArrM17368a.length;
        byte[] bArr2 = new byte[length2 + 1];
        bArr2[0] = (byte) this.f19967b;
        System.arraycopy(bArrM17368a, 0, bArr2, 1, length2);
        c3989p.m17345a(bArr2, 3);
    }
}
