package com.google.android.material.internal;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.view.C0808n1;
import p447l1.C15608c;
import p517of.C16836a;

/* JADX INFO: renamed from: com.google.android.material.internal.d */
/* JADX INFO: loaded from: classes4.dex */
public class C10393d {
    /* JADX INFO: renamed from: a */
    public static void m60658a(Window window, boolean z10, Integer num, Integer num2) {
        boolean z11 = num == null || num.intValue() == 0;
        boolean z12 = num2 == null || num2.intValue() == 0;
        if (z11 || z12) {
            int iM84139b = C16836a.m84139b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z11) {
                num = Integer.valueOf(iM84139b);
            }
            if (z12) {
                num2 = Integer.valueOf(iM84139b);
            }
        }
        C0808n1.m4223b(window, !z10);
        int iM60660c = m60660c(window.getContext(), z10);
        int iM60659b = m60659b(window.getContext(), z10);
        window.setStatusBarColor(iM60660c);
        window.setNavigationBarColor(iM60659b);
        m60663f(window, m60661d(iM60660c, C16836a.m84145h(num.intValue())));
        m60662e(window, m60661d(iM60659b, C16836a.m84145h(num2.intValue())));
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b */
    public static int m60659b(Context context, boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return C15608c.m80130k(C16836a.m84139b(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z10) {
            return 0;
        }
        return C16836a.m84139b(context, R.attr.navigationBarColor, -16777216);
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: c */
    public static int m60660c(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return C16836a.m84139b(context, R.attr.statusBarColor, -16777216);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m60661d(int i10, boolean z10) {
        if (C16836a.m84145h(i10)) {
            return true;
        }
        return i10 == 0 && z10;
    }

    /* JADX INFO: renamed from: e */
    public static void m60662e(Window window, boolean z10) {
        C0808n1.m4222a(window, window.getDecorView()).m3932b(z10);
    }

    /* JADX INFO: renamed from: f */
    public static void m60663f(Window window, boolean z10) {
        C0808n1.m4222a(window, window.getDecorView()).m3933c(z10);
    }
}
