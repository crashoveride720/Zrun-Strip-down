package com.baidu.mapauto.auth.org.spongycastle.asn1;

import androidx.recyclerview.widget.C1178w;
import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4022c;
import java.io.IOException;
import java.math.BigInteger;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C3971j extends AbstractC3996r {

    /* JADX INFO: renamed from: a */
    public final byte[] f19998a;

    public C3971j(byte[] bArr) {
        if (C4022c.m17370a() || !m17328b(bArr)) {
            this.f19998a = bArr;
        } else {
            C16412h0.m82600a("malformed integer");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3971j m17327a(Object obj) {
        if (obj == null || (obj instanceof C3971j)) {
            return (C3971j) obj;
        }
        if (!(obj instanceof byte[])) {
            C1178w.m6392a(C3930a.m17285a("illegal object in getInstance: "), obj.getClass().getName());
            return null;
        }
        try {
            return (C3971j) AbstractC3996r.m17349a((byte[]) obj);
        } catch (Exception e10) {
            StringBuilder sbM17285a = C3930a.m17285a("encoding error in getInstance: ");
            sbM17285a.append(e10.toString());
            throw new IllegalArgumentException(sbM17285a.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m17328b(byte[] bArr) {
        if (bArr.length > 1) {
            byte b10 = bArr[0];
            if (b10 == 0 && (bArr[1] & 128) == 0) {
                return true;
            }
            if (b10 == -1 && (bArr[1] & 128) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        return C4007u1.m17356a(this.f19998a.length) + 1 + this.f19998a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f19998a;
            if (i10 == bArr.length) {
                return i11;
            }
            i11 ^= (bArr[i10] & 255) << (i10 % 4);
            i10++;
        }
    }

    /* JADX INFO: renamed from: i */
    public final BigInteger m17329i() {
        return new BigInteger(1, this.f19998a);
    }

    public final String toString() {
        return new BigInteger(this.f19998a).toString();
    }

    public C3971j(BigInteger bigInteger) {
        this.f19998a = bigInteger.toByteArray();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (abstractC3996r instanceof C3971j) {
            return C4020a.m17367a(this.f19998a, ((C3971j) abstractC3996r).f19998a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.m17345a(this.f19998a, 2);
    }
}
