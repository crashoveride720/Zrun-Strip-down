package com.baidu.navisdk.module.newguide.controllers;

import android.app.Activity;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.controllers.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5129c {
    /* JADX INFO: renamed from: a */
    public static void m23767a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenOrientationCont", "changeScreenOrientation: " + i10);
        }
        Activity activityM34220c = C6784b.m34169g0().m34220c();
        if (activityM34220c != null && !activityM34220c.isFinishing()) {
            activityM34220c.setRequestedOrientation(m23768b(i10));
        }
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        if (c5758aM34233j != null) {
            c5758aM34233j.m28074a("RGSettingsService", 528385, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m23769b() {
        int iM37678a = C7054f.f34366a.m37678a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenOrientationCont", "onPageToTop: " + iM37678a);
        }
        m23767a(iM37678a);
    }

    /* JADX INFO: renamed from: c */
    public static void m23770c() {
        int iM37683b = C7054f.f34366a.m37683b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenOrientationCont", "quiteIndoorPark: " + iM37683b);
        }
        m23767a(iM37683b);
    }

    /* JADX INFO: renamed from: b */
    private static int m23768b(int i10) {
        if (i10 == 0) {
            return 2;
        }
        return i10 == 2 ? 6 : 1;
    }

    /* JADX INFO: renamed from: a */
    public static void m23766a() {
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenOrientationCont", "changeScreenOrientationByVoice: " + zM35163G0);
        }
        m23767a(zM35163G0 ? 2 : 1);
    }
}
