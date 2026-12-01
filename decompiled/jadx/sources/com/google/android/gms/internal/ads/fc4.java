package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.util.CHexConver;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class fc4 extends ic4 {

    /* JADX INFO: renamed from: g */
    public final char[] f47460g;

    public fc4(ec4 ec4Var) {
        super(ec4Var, null);
        this.f47460g = new char[512];
        g64.m49630a(ec4Var.m48656f().length == 16);
        for (int i10 = 0; i10 < 256; i10++) {
            this.f47460g[i10] = ec4Var.m48651a(i10 >>> 4);
            this.f47460g[i10 | 256] = ec4Var.m48651a(i10 & 15);
        }
    }

    @Override // com.google.android.gms.internal.ads.ic4, com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: a */
    public final void mo49181a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        g64.m49643n(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & 255;
            char[] cArr = this.f47460g;
            appendable.append(cArr[i13]);
            appendable.append(cArr[i13 | 256]);
        }
    }

    @Override // com.google.android.gms.internal.ads.ic4, com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: b */
    public final int mo49182b(byte[] bArr, CharSequence charSequence) throws hc4 {
        if (charSequence.length() % 2 == 1) {
            int length = charSequence.length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 21);
            sb2.append("Invalid input length ");
            sb2.append(length);
            throw new hc4(sb2.toString());
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < charSequence.length()) {
            ec4 ec4Var = this.f49836d;
            bArr[i11] = (byte) (ec4Var.m48653c(charSequence.charAt(i10 + 1)) | (ec4Var.m48653c(charSequence.charAt(i10)) << 4));
            i10 += 2;
            i11++;
        }
        return i11;
    }

    @Override // com.google.android.gms.internal.ads.ic4
    /* JADX INFO: renamed from: m */
    public final jc4 mo49183m(ec4 ec4Var, Character ch2) {
        return new fc4(ec4Var);
    }

    public fc4(String str, String str2) {
        this(new ec4("base16()", CHexConver.f65630a.toCharArray()));
    }
}
