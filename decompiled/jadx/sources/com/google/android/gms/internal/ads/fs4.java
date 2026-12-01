package com.google.android.gms.internal.ads;

import android.os.Build;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fs4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f47730a = 0;

    static {
        Charset.forName("UTF-8");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49439a() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    /* JADX INFO: renamed from: b */
    public static Integer m49440b() {
        if (m49439a()) {
            return Integer.valueOf(Build.VERSION.SDK_INT);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m49441c(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr2[i10] != bArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m49442d(th4 th4Var) {
        for (int i10 = 0; i10 < th4Var.mo55694j(); i10++) {
            ph4 ph4VarM55691e = ((sh4) th4Var).m55691e(i10);
            if (ph4VarM55691e.m54274d() && ph4VarM55691e.m54272b().equals(ih4.f49918b)) {
                return true;
            }
        }
        return false;
    }
}
