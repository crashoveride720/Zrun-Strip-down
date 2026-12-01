package com.google.android.gms.internal.consent_sdk;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.bouncycastle.i18n.LocalizedMessage;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.eg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9833eg {

    /* JADX INFO: renamed from: a */
    public static final Charset f61743a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b */
    public static final byte[] f61744b;

    static {
        Charset.forName(LocalizedMessage.DEFAULT_ENCODING);
        byte[] bArr = new byte[0];
        f61744b = bArr;
        ByteBuffer.wrap(bArr);
        int i10 = C10252ze.f62202a;
        new C10212xe(bArr, 0, 0, false, null).m59454a(0);
    }

    /* JADX INFO: renamed from: a */
    public static int m58987a(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: b */
    public static int m58988b(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
