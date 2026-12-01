package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ei4 {

    /* JADX INFO: renamed from: a */
    public final c85 f46964a;

    /* JADX INFO: renamed from: b */
    public final String f46965b;

    /* JADX INFO: renamed from: c */
    public final bi4 f46966c;

    public ei4(c85 c85Var, String str, bi4 bi4Var) {
        this.f46964a = c85Var;
        this.f46965b = str;
        this.f46966c = bi4Var;
    }

    /* JADX INFO: renamed from: a */
    public static ei4 m48738a(String str, bi4 bi4Var, c85 c85Var) throws GeneralSecurityException {
        int i10 = fs4.f47730a;
        byte[] bArr = new byte[str.length()];
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < '!' || cCharAt > '~') {
                StringBuilder sb2 = new StringBuilder(String.valueOf(cCharAt).length() + 33);
                sb2.append("Not a printable ASCII character: ");
                sb2.append(cCharAt);
                throw new GeneralSecurityException(sb2.toString());
            }
            bArr[i11] = (byte) cCharAt;
        }
        a65.m46047a(bArr);
        return new ei4(c85Var, str, bi4Var);
    }

    /* JADX INFO: renamed from: b */
    public final bi4 m48739b() {
        return this.f46966c;
    }

    /* JADX INFO: renamed from: c */
    public final String m48740c() {
        return this.f46965b;
    }

    /* JADX INFO: renamed from: d */
    public final c85 m48741d() {
        return this.f46964a;
    }
}
