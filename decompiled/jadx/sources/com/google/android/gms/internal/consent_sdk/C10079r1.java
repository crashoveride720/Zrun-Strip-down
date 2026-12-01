package com.google.android.gms.internal.consent_sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.r1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10079r1 {

    /* JADX INFO: renamed from: a */
    public static String f62039a;

    /* JADX INFO: renamed from: a */
    public static synchronized String m59309a(Context context) {
        try {
            if (f62039a == null) {
                ContentResolver contentResolver = context.getContentResolver();
                String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
                if (string == null || C9735a2.m58860a(true)) {
                    string = "emulator";
                }
                f62039a = m59310b(string);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62039a;
    }

    /* JADX INFO: renamed from: b */
    public static String m59310b(String str) {
        for (int i10 = 0; i10 < 3; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes());
                return String.format("%032X", new BigInteger(1, messageDigest.digest()));
            } catch (ArithmeticException unused) {
                return "";
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        return "";
    }
}
