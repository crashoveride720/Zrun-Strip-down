package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4023d;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4026c;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4027d;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4028e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3975k0 extends AbstractC3944a {
    public C3975k0(boolean z10, int i10, byte[] bArr) {
        super(z10, i10, bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3944a, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        int i10 = this.f19960a ? 96 : 64;
        int i11 = this.f19961b;
        byte[] bArr = this.f19962c;
        c3989p.m17343a(i10, i11);
        c3989p.m17347b(bArr.length);
        c3989p.f20020a.write(bArr);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[");
        if (this.f19960a) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(this.f19961b));
        stringBuffer.append("]");
        if (this.f19962c != null) {
            stringBuffer.append(" #");
            byte[] bArr = this.f19962c;
            C4028e c4028e = C4027d.f20071a;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                c4028e.getClass();
                for (byte b10 : bArr) {
                    byteArrayOutputStream.write(c4028e.f20072a[(b10 & 255) >>> 4]);
                    byteArrayOutputStream.write(c4028e.f20072a[b10 & 15]);
                }
                stringBuffer.append(C4023d.m17371a(byteArrayOutputStream.toByteArray()));
            } catch (Exception e10) {
                StringBuilder sbM17285a = C3930a.m17285a("exception encoding Hex string: ");
                sbM17285a.append(e10.getMessage());
                throw new C4026c(sbM17285a.toString(), e10);
            }
        } else {
            stringBuffer.append(" #null");
        }
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }
}
