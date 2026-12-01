package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class eo4 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final mr4 f47062a;

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f47062a.m53086a(bArr).iterator();
        while (it.hasNext()) {
            try {
                byte[] bArrMo47182a = ((do4) it.next()).f46092a.mo47182a(bArr, bArr2);
                int length = bArr.length;
                return bArrMo47182a;
            } catch (GeneralSecurityException unused) {
            }
        }
        C3558d.m15416a("decryption failed");
        return null;
    }
}
