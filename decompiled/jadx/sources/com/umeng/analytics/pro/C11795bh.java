package com.umeng.analytics.pro;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bh */
/* JADX INFO: loaded from: classes3.dex */
public class C11795bh {
    @SuppressLint({"SuspiciousIndentation"})
    /* JADX INFO: renamed from: a */
    public static InterfaceC11792be m64686a() {
        String str = Build.BRAND;
        C11806bs.m64704a("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (C11805br.m64699d()) {
            return new C11796bi();
        }
        if (C11805br.m64700e()) {
            return new C11797bj();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase("blackshark")) {
            return new C11804bq();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new C11803bp();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new C11801bn();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new C11798bk();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new C11800bm();
        }
        if (str.equalsIgnoreCase("samsung")) {
            return new C11802bo();
        }
        if (str.equalsIgnoreCase("meizu") || str.equalsIgnoreCase("mblu") || C11805br.m64696a()) {
            return new C11799bl();
        }
        if (C11805br.m64701f()) {
            return new C11794bg();
        }
        return null;
    }
}
