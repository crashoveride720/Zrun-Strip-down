package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4023d;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3961f1 extends AbstractC3996r {

    /* JADX INFO: renamed from: a */
    public final byte[] f19984a;

    public C3961f1(byte[] bArr) {
        this.f19984a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (abstractC3996r instanceof C3961f1) {
            return C4020a.m17367a(this.f19984a, ((C3961f1) abstractC3996r).f19984a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        return C4007u1.m17356a(this.f19984a.length) + 1 + this.f19984a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        return C4020a.m17369b(this.f19984a);
    }

    public final String toString() {
        char c10;
        byte[] bArr = this.f19984a;
        int i10 = C4023d.f20066a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < bArr.length) {
            int i14 = i13 + 1;
            byte b10 = bArr[i12];
            if ((b10 & 240) == 240) {
                i13 += 2;
                i12 += 4;
            } else {
                if ((b10 & CommandCode.COMMAND_RET_CHATAI) == 224) {
                    i12 += 3;
                } else {
                    i12 = (b10 & CommandCode.COMMAND_REQ_UPDATE) == 192 ? i12 + 2 : i12 + 1;
                }
                i13 = i14;
            }
        }
        char[] cArr = new char[i13];
        int i15 = 0;
        while (i11 < bArr.length) {
            byte b11 = bArr[i11];
            if ((b11 & 240) == 240) {
                int i16 = (((((b11 & 3) << 18) | ((bArr[i11 + 1] & 63) << 12)) | ((bArr[i11 + 2] & 63) << 6)) | (bArr[i11 + 3] & 63)) - 65536;
                char c11 = (char) ((i16 >> 10) | 55296);
                c10 = (char) ((i16 & 1023) | 56320);
                cArr[i15] = c11;
                i11 += 4;
                i15++;
            } else if ((b11 & CommandCode.COMMAND_RET_CHATAI) == 224) {
                c10 = (char) (((b11 & 15) << 12) | ((bArr[i11 + 1] & 63) << 6) | (bArr[i11 + 2] & 63));
                i11 += 3;
            } else if ((b11 & 208) == 208 || (b11 & CommandCode.COMMAND_REQ_UPDATE) == 192) {
                int i17 = (b11 & BTConstants.NOTIFY_TYPE_OTHER) << 6;
                byte b12 = bArr[i11 + 1];
                c10 = (char) (i17 | (b12 & 63));
                i11 += 2;
            } else {
                c10 = (char) (b11 & 255);
                i11++;
            }
            cArr[i15] = c10;
            i15++;
        }
        return new String(cArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.m17345a(this.f19984a, 12);
    }
}
