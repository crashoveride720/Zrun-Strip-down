package com.baidu.navisdk.module.trucknavi;

import android.os.Bundle;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5347c {
    /* JADX INFO: renamed from: a */
    public static String m25521a(float f10) {
        String str = new DecimalFormat("0.#").format(m25524b(f10));
        return str.indexOf(".") > 0 ? str.replaceAll("0+?$", "").replaceAll("[.]$", "") : str;
    }

    /* JADX INFO: renamed from: b */
    public static void m25525b(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("is_new_energy", String.valueOf(0));
        bundle.putString("source", str);
        C4814h.m21686a(3, false, bundle);
    }

    /* JADX INFO: renamed from: b */
    public static float m25524b(float f10) {
        return Math.round(f10 / 100.0f) / 10.0f;
    }

    /* JADX INFO: renamed from: a */
    public static void m25523a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("is_new_energy", String.valueOf(0));
        bundle.putString("source", str);
        C4814h.m21685a(3, bundle);
    }

    /* JADX INFO: renamed from: a */
    public static void m25522a(Bundle bundle) {
        C4814h.m21691b(3, bundle);
    }

    /* JADX INFO: renamed from: a */
    public static String m25520a() {
        return C5350b.m25536f().mo25529a();
    }
}
