package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3554l;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes4.dex */
public final class p55 implements nu4 {

    /* JADX INFO: renamed from: a */
    public final ThreadLocal f54233a;

    /* JADX INFO: renamed from: b */
    public final String f54234b;

    /* JADX INFO: renamed from: c */
    public final Key f54235c;

    /* JADX INFO: renamed from: d */
    public final int f54236d;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public p55(String str, Key key) throws GeneralSecurityException {
        int i10;
        o55 o55Var = new o55(this);
        this.f54233a = o55Var;
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.f54234b = str;
        this.f54235c = key;
        if (key.getEncoded().length < 16) {
            C3554l.m15398a("key size too small, need at least 16 bytes");
            throw null;
        }
        switch (str.hashCode()) {
            case -1823053428:
                if (str.equals("HMACSHA1")) {
                    i10 = 20;
                    this.f54236d = i10;
                    o55Var.get();
                    return;
                }
                break;
            case 392315023:
                if (str.equals("HMACSHA224")) {
                    i10 = 28;
                    this.f54236d = i10;
                    o55Var.get();
                    return;
                }
                break;
            case 392315118:
                if (str.equals("HMACSHA256")) {
                    i10 = 32;
                    this.f54236d = i10;
                    o55Var.get();
                    return;
                }
                break;
            case 392316170:
                if (str.equals("HMACSHA384")) {
                    i10 = 48;
                    this.f54236d = i10;
                    o55Var.get();
                    return;
                }
                break;
            case 392317873:
                if (str.equals("HMACSHA512")) {
                    i10 = 64;
                    this.f54236d = i10;
                    o55Var.get();
                    return;
                }
                break;
        }
        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
    }

    @Override // com.google.android.gms.internal.ads.nu4
    /* JADX INFO: renamed from: a */
    public final byte[] mo52654a(byte[] bArr, int i10) throws GeneralSecurityException {
        if (i10 > this.f54236d) {
            C3554l.m15398a("tag size too big");
            return null;
        }
        ThreadLocal threadLocal = this.f54233a;
        ((Mac) threadLocal.get()).update(bArr);
        return Arrays.copyOf(((Mac) threadLocal.get()).doFinal(), i10);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String m54118b() {
        return this.f54234b;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Key m54119c() {
        return this.f54235c;
    }
}
