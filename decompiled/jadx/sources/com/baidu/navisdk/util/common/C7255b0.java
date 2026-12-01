package com.baidu.navisdk.util.common;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4685a;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4686b;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.util.C7080b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.b0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7255b0 {
    /* JADX INFO: renamed from: a */
    public static void m37986a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUtils", "setXDWakeupEnable: " + z10);
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            interfaceC4724iMo21247B.mo21278a(i10, z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m37988b() {
        InterfaceC4724i interfaceC4724iM37995i = m37995i();
        String strMo21299i = interfaceC4724iM37995i != null ? interfaceC4724iM37995i.mo21299i() : null;
        return (strMo21299i == null || TextUtils.isEmpty(strMo21299i)) ? C7080b.m37807g(C4662R.string.nsdk_string_rg_sg_cur_road_word) : strMo21299i;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4686b m37989c() {
        InterfaceC4685a interfaceC4685aM21156f = C4678c.m21147p().m21156f();
        if (interfaceC4685aM21156f != null) {
            return interfaceC4685aM21156f.mo21172B();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static int m37990d() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21314x();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m37991e() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21311u();
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static ViewGroup m37992f() {
        InterfaceC4733n interfaceC4733nMo21250c0;
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g == null || (interfaceC4733nMo21250c0 = abstractC4714bM21157g.mo21250c0()) == null) {
            return null;
        }
        return interfaceC4733nMo21250c0.mo21355k();
    }

    /* JADX INFO: renamed from: g */
    public static int m37993g() {
        InterfaceC4686b interfaceC4686bM37989c = m37989c();
        if (interfaceC4686bM37989c != null) {
            return interfaceC4686bM37989c.mo21175b();
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m37994h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUtils", "getWakeUpEnable: ");
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21301k();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC4724i m37995i() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g != null) {
            return abstractC4714bM21157g.mo21247B();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static Activity m37996j() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21276a();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static Bundle m37997k() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21309s();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static int m37998l() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21295f();
        }
        return 1;
    }

    /* JADX INFO: renamed from: m */
    public static Bundle m37999m() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21310t();
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static InterfaceC4733n m38000n() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g != null) {
            return abstractC4714bM21157g.mo21250c0();
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static InterfaceC4726k m38001o() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21275A();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static InterfaceC4728m m38002p() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21316z();
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m38003q() {
        InterfaceC4724i interfaceC4724iM37995i = m37995i();
        return interfaceC4724iM37995i != null && interfaceC4724iM37995i.mo21304n();
    }

    /* JADX INFO: renamed from: r */
    public static boolean m38004r() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21307q();
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m38005s() {
        return 2 == C5232a.f25532j;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m38006t() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        return abstractC4714bM21157g != null && abstractC4714bM21157g.mo21251y0();
    }

    /* JADX INFO: renamed from: u */
    public static boolean m38007u() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        return abstractC4714bM21157g != null && abstractC4714bM21157g.mo21252z0();
    }

    /* JADX INFO: renamed from: v */
    public static boolean m38008v() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUtils", "isValid4CustomNavSetting: ");
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        return (abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null) != null;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m38009w() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUtils", "isWakeEnable: ");
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            return interfaceC4724iMo21247B.mo21287b();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static double m37984a(double d10) {
        return d10 * 3.6d;
    }

    /* JADX INFO: renamed from: a */
    public static void m37987a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUtils", "setXDControlEnableByPowerSave: " + z10);
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            interfaceC4724iMo21247B.mo21286b(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37985a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUtils", "closeWakeupTemporary: ");
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (interfaceC4724iMo21247B != null) {
            interfaceC4724iMo21247B.mo21312v();
        }
    }
}
