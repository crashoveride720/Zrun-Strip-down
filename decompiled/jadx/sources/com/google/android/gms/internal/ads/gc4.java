package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class gc4 extends ic4 {
    public gc4(ec4 ec4Var, Character ch2) {
        super(ec4Var, ch2);
        g64.m49630a(ec4Var.m48656f().length == 64);
    }

    @Override // com.google.android.gms.internal.ads.ic4, com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: a */
    public final void mo49181a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        g64.m49643n(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = bArr[i12] & 255;
            int i15 = bArr[i12 + 1] & 255;
            int i16 = bArr[i12 + 2] & 255;
            ec4 ec4Var = this.f49836d;
            int i17 = (i15 << 8) | (i14 << 16) | i16;
            appendable.append(ec4Var.m48651a(i17 >>> 18));
            appendable.append(ec4Var.m48651a((i17 >>> 12) & 63));
            appendable.append(ec4Var.m48651a((i17 >>> 6) & 63));
            appendable.append(ec4Var.m48651a(i17 & 63));
            i12 += 3;
        }
        if (i12 < i11) {
            m50674n(appendable, bArr, i12, i11 - i12);
        }
    }

    @Override // com.google.android.gms.internal.ads.ic4, com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: b */
    public final int mo49182b(byte[] bArr, CharSequence charSequence) throws hc4 {
        CharSequence charSequenceMo50671e = mo50671e(charSequence);
        int length = charSequenceMo50671e.length();
        ec4 ec4Var = this.f49836d;
        if (!ec4Var.m48652b(length)) {
            int length2 = charSequenceMo50671e.length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(length2).length() + 21);
            sb2.append("Invalid input length ");
            sb2.append(length2);
            throw new hc4(sb2.toString());
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < charSequenceMo50671e.length()) {
            int i12 = i11 + 1;
            int iM48653c = (ec4Var.m48653c(charSequenceMo50671e.charAt(i10 + 1)) << 12) | (ec4Var.m48653c(charSequenceMo50671e.charAt(i10)) << 18);
            bArr[i11] = (byte) (iM48653c >>> 16);
            int i13 = i10 + 2;
            if (i13 < charSequenceMo50671e.length()) {
                int i14 = i10 + 3;
                int iM48653c2 = iM48653c | (ec4Var.m48653c(charSequenceMo50671e.charAt(i13)) << 6);
                int i15 = i11 + 2;
                bArr[i12] = (byte) ((iM48653c2 >>> 8) & 255);
                if (i14 < charSequenceMo50671e.length()) {
                    i10 += 4;
                    i11 += 3;
                    bArr[i15] = (byte) ((iM48653c2 | ec4Var.m48653c(charSequenceMo50671e.charAt(i14))) & 255);
                } else {
                    i11 = i15;
                    i10 = i14;
                }
            } else {
                i10 = i13;
                i11 = i12;
            }
        }
        return i11;
    }

    @Override // com.google.android.gms.internal.ads.ic4
    /* JADX INFO: renamed from: m */
    public final jc4 mo49183m(ec4 ec4Var, Character ch2) {
        return new gc4(ec4Var, ch2);
    }

    public gc4(String str, String str2, Character ch2) {
        this(new ec4(str, str2.toCharArray()), ch2);
    }
}
