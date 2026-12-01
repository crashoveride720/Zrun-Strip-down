package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.p057b.C3582i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3947b extends AbstractC3996r {

    /* JADX INFO: renamed from: c */
    public static final char[] f19965c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public final byte[] f19966a;

    /* JADX INFO: renamed from: b */
    public final int f19967b;

    public AbstractC3947b(byte[] bArr, int i10) {
        if (bArr == null) {
            C3582i.m15514a("data cannot be null");
            throw null;
        }
        if (bArr.length == 0 && i10 != 0) {
            C16412h0.m82600a("zero length data with non-zero pad bits");
            throw null;
        }
        if (i10 > 7 || i10 < 0) {
            C16412h0.m82600a("pad bits cannot be greater than 7 or less than 0");
            throw null;
        }
        this.f19966a = C4020a.m17368a(bArr);
        this.f19967b = i10;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (!(abstractC3996r instanceof AbstractC3947b)) {
            return false;
        }
        AbstractC3947b abstractC3947b = (AbstractC3947b) abstractC3996r;
        int i10 = this.f19967b;
        if (i10 == abstractC3947b.f19967b) {
            byte[] bArr = this.f19966a;
            byte[] bArrM17368a = C4020a.m17368a(bArr);
            if (i10 > 0) {
                int length = bArr.length - 1;
                bArrM17368a[length] = (byte) ((255 << i10) & bArrM17368a[length]);
            }
            byte[] bArr2 = abstractC3947b.f19966a;
            int i11 = abstractC3947b.f19967b;
            byte[] bArrM17368a2 = C4020a.m17368a(bArr2);
            if (i11 > 0) {
                int length2 = bArr2.length - 1;
                bArrM17368a2[length2] = (byte) ((255 << i11) & bArrM17368a2[length2]);
            }
            if (C4020a.m17367a(bArrM17368a, bArrM17368a2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: g */
    public final AbstractC3996r mo17313g() {
        return new C3981m0(this.f19966a, this.f19967b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: h */
    public final AbstractC3996r mo17314h() {
        return new C3973j1(this.f19966a, this.f19967b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        int i10 = this.f19967b;
        byte[] bArr = this.f19966a;
        byte[] bArrM17368a = C4020a.m17368a(bArr);
        if (i10 > 0) {
            int length = bArr.length - 1;
            bArrM17368a[length] = (byte) (bArrM17368a[length] & (255 << i10));
        }
        return i10 ^ C4020a.m17369b(bArrM17368a);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new C3989p(byteArrayOutputStream).mo17330a((InterfaceC3953d) this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i10 = 0; i10 != byteArray.length; i10++) {
                char[] cArr = f19965c;
                stringBuffer.append(cArr[(byteArray[i10] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i10] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            StringBuilder sbM17285a = C3930a.m17285a("Internal error encoding BitString: ");
            sbM17285a.append(e10.getMessage());
            throw new C3993q(sbM17285a.toString(), e10);
        }
    }
}
