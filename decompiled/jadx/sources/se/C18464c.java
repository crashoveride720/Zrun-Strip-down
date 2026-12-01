package se;

import android.util.Base64;

/* JADX INFO: renamed from: se.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C18464c {
    /* JADX INFO: renamed from: a */
    public static String m89624a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 0);
    }

    /* JADX INFO: renamed from: b */
    public static String m89625b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 10);
    }
}
