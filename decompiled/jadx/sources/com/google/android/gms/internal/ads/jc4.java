package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.util.CHexConver;
import java.io.IOException;
import p614rp.C18227h;

/* JADX INFO: loaded from: classes4.dex */
public abstract class jc4 {

    /* JADX INFO: renamed from: a */
    public static final jc4 f50714a = new gc4("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b */
    public static final jc4 f50715b = new gc4("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c */
    public static final jc4 f50716c;

    static {
        new ic4("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new ic4("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        f50716c = new fc4("base16()", CHexConver.f65630a);
    }

    /* JADX INFO: renamed from: j */
    public static jc4 m51255j() {
        return f50714a;
    }

    /* JADX INFO: renamed from: k */
    public static jc4 m51256k() {
        return f50715b;
    }

    /* JADX INFO: renamed from: l */
    public static jc4 m51257l() {
        return f50716c;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo49181a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: b */
    public abstract int mo49182b(byte[] bArr, CharSequence charSequence) throws hc4;

    /* JADX INFO: renamed from: c */
    public abstract int mo50669c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract int mo50670d(int i10);

    /* JADX INFO: renamed from: e */
    public abstract CharSequence mo50671e(CharSequence charSequence);

    /* JADX INFO: renamed from: f */
    public abstract jc4 mo50672f();

    /* JADX INFO: renamed from: g */
    public abstract jc4 mo50673g();

    /* JADX INFO: renamed from: h */
    public final String m51258h(byte[] bArr, int i10, int i11) {
        g64.m49643n(0, i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(mo50669c(i11));
        try {
            mo49181a(sb2, bArr, 0, i11);
            return sb2.toString();
        } catch (IOException e10) {
            C18227h.m88594a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final byte[] m51259i(CharSequence charSequence) {
        try {
            CharSequence charSequenceMo50671e = mo50671e(charSequence);
            int iMo50670d = mo50670d(charSequenceMo50671e.length());
            byte[] bArr = new byte[iMo50670d];
            int iMo49182b = mo49182b(bArr, charSequenceMo50671e);
            if (iMo49182b == iMo50670d) {
                return bArr;
            }
            byte[] bArr2 = new byte[iMo49182b];
            System.arraycopy(bArr, 0, bArr2, 0, iMo49182b);
            return bArr2;
        } catch (hc4 e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
