package com.umeng.logsdk;

import android.util.Base64;
import com.efs.sdk.base.core.util.Log;

/* JADX INFO: renamed from: com.umeng.logsdk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12021c {
    /* JADX INFO: renamed from: a */
    public static String m66032a(byte[] bArr) {
        return new String(Base64.encode(bArr, 11));
    }

    /* JADX INFO: renamed from: b */
    public static String m66033b(byte[] bArr) {
        try {
            return new String(Base64.decode(bArr, 11));
        } catch (Throwable th2) {
            Log.m44026e("efs.base", "decode error", th2);
            return "";
        }
    }
}
