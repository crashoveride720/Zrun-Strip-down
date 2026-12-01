package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.p057b.C3582i;
import com.umeng.analytics.pro.C11759a0;
import p490n6.C16412h0;
import p614rp.C18246q0;
import p614rp.C18248r0;
import se.C18486y;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C8690k {
    /* JADX INFO: renamed from: a */
    public static void m45789a(boolean z10) {
        if (z10) {
            return;
        }
        C18246q0.m88765a();
    }

    /* JADX INFO: renamed from: b */
    public static void m45790b(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m45791c(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m45792d(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name2).length() + 35 + String.valueOf(name).length() + 1);
            sb2.append("Must be called on ");
            sb2.append(name2);
            sb2.append(" thread, but got ");
            sb2.append(name);
            sb2.append(".");
            throw new IllegalStateException(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m45793e(String str) {
        if (C18486y.m89672a()) {
            return;
        }
        C18248r0.m88772a(str);
    }

    /* JADX INFO: renamed from: f */
    public static String m45794f(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        C16412h0.m82600a("Given String is empty or null");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static String m45795g(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return str;
    }

    /* JADX INFO: renamed from: h */
    public static void m45796h(String str) {
        if (C18486y.m89672a()) {
            C18248r0.m88772a(str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static <T> T m45797i(T t10) {
        if (t10 != null) {
            return t10;
        }
        C3582i.m15514a("null reference");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static <T> T m45798j(T t10, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* JADX INFO: renamed from: k */
    public static void m45799k(boolean z10) {
        if (z10) {
            return;
        }
        C11759a0.m64510a();
    }

    /* JADX INFO: renamed from: l */
    public static void m45800l(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m45801m(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }
}
