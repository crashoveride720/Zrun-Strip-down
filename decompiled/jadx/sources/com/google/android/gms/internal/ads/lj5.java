package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class lj5 extends C8933ek {

    /* JADX INFO: renamed from: c */
    public final int f52039c;

    /* JADX INFO: renamed from: d */
    public final String f52040d;

    /* JADX INFO: renamed from: e */
    public final int f52041e;

    /* JADX INFO: renamed from: f */
    public final lv5 f52042f;

    /* JADX INFO: renamed from: g */
    public final int f52043g;

    /* JADX INFO: renamed from: h */
    public final iy5 f52044h;

    /* JADX INFO: renamed from: i */
    public final boolean f52045i;

    /* JADX WARN: Illegal instructions before constructor call */
    public lj5(int i10, Throwable th2, String str, int i11, String str2, int i12, lv5 lv5Var, int i13, iy5 iy5Var, boolean z10) {
        String str3;
        int i14;
        String string;
        String str4;
        if (i10 == 0) {
            str3 = str2;
            i14 = i12;
            string = "Source error";
        } else if (i10 != 1) {
            string = "Unexpected runtime error";
            str3 = str2;
            i14 = i12;
        } else {
            String strValueOf = String.valueOf(lv5Var);
            String str5 = m93.f52494a;
            if (i13 == 0) {
                str4 = "NO";
            } else if (i13 == 1) {
                str4 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i13 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i13 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i13 != 4) {
                    C11759a0.m64510a();
                    throw null;
                }
                str4 = "YES";
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 14 + String.valueOf(i12).length() + 9 + strValueOf.length() + 19 + str4.length());
            str3 = str2;
            sb2.append(str3);
            sb2.append(" error, index=");
            i14 = i12;
            sb2.append(i14);
            sb2.append(", format=");
            sb2.append(strValueOf);
            sb2.append(", format_supported=");
            sb2.append(str4);
            string = sb2.toString();
        }
        this(TextUtils.isEmpty(null) ? string : string.concat(": null"), th2, i11, i10, str3, i14, lv5Var, i13, iy5Var, SystemClock.elapsedRealtime(), z10);
    }

    /* JADX INFO: renamed from: a */
    public static lj5 m52321a(IOException iOException, int i10) {
        return new lj5(0, iOException, null, i10, null, -1, null, 4, null, false);
    }

    /* JADX INFO: renamed from: b */
    public static lj5 m52322b(Throwable th2, String str, int i10, lv5 lv5Var, int i11, iy5 iy5Var, boolean z10, int i12) {
        if (lv5Var == null) {
            i11 = 4;
        }
        return new lj5(1, th2, null, i12, str, i10, lv5Var, i11, iy5Var, z10);
    }

    /* JADX INFO: renamed from: c */
    public static lj5 m52323c(RuntimeException runtimeException, int i10) {
        return new lj5(2, runtimeException, null, i10, null, -1, null, 4, null, false);
    }

    /* JADX INFO: renamed from: d */
    public final lj5 m52324d(iy5 iy5Var) {
        String message = getMessage();
        String str = m93.f52494a;
        return new lj5(message, getCause(), this.f46994a, this.f52039c, this.f52040d, this.f52041e, this.f52042f, this.f52043g, iy5Var, this.f46995b, this.f52045i);
    }

    public lj5(String str, Throwable th2, int i10, int i11, String str2, int i12, lv5 lv5Var, int i13, iy5 iy5Var, long j10, boolean z10) {
        boolean z11;
        super(str, th2, i10, Bundle.EMPTY, j10);
        if (!z10) {
            z11 = true;
        } else if (i11 == 1) {
            i11 = 1;
            z11 = true;
        } else {
            z11 = false;
        }
        g64.m49630a(z11);
        g64.m49630a(th2 != null);
        this.f52039c = i11;
        this.f52040d = str2;
        this.f52041e = i12;
        this.f52042f = lv5Var;
        this.f52043g = i13;
        this.f52044h = iy5Var;
        this.f52045i = z10;
    }
}
