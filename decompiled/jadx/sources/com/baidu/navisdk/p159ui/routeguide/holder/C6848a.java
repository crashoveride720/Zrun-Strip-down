package com.baidu.navisdk.p159ui.routeguide.holder;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.message.model.C5242a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6939j;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.holder.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6848a {

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.holder.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6848a f32534a = new C6848a();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX INFO: renamed from: a */
    public static Bundle m35098a(int i10, int i11) {
        String strM24880j;
        String strM24870f;
        int addDist = BNRouteGuider.getInstance().getAddDist();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideModelHolde", "getCurrentManeuverPointExit: " + i10 + ",currentCarAdd: " + addDist + ",gpLength:" + i11);
        }
        if (addDist > i10) {
            return null;
        }
        if (C6784b.m34169g0().m34235l().m37233a() != null) {
            C5249e c5249eM26486f = C6784b.m34169g0().m34235l().m37233a().m26486f();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideModelHolde", "updateRasterMapInfo directionData=" + c5249eM26486f);
            }
            if (c5249eM26486f == null || !m35099b(c5249eM26486f.m24847a(), i10)) {
                strM24880j = null;
                strM24870f = null;
            } else {
                strM24870f = c5249eM26486f.m24870f();
                strM24880j = c5249eM26486f.m24880j();
            }
        } else {
            strM24880j = null;
            strM24870f = null;
        }
        if (TextUtils.isEmpty(strM24870f) || TextUtils.isEmpty(strM24880j)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideModelHolde", "getCurrentManeuverPointExit: 获取快速数据");
            }
            if (m35099b(C6939j.m36577e().m36580b(), i10)) {
                String strM36578a = C6939j.m36577e().m36578a();
                String strM36581c = C6939j.m36577e().m36581c();
                if (TextUtils.isEmpty(strM36581c) || TextUtils.isEmpty(strM36578a)) {
                    if (TextUtils.isEmpty(strM24870f)) {
                        strM24870f = strM36578a;
                    }
                    if (TextUtils.isEmpty(strM24880j)) {
                    }
                } else {
                    strM24870f = strM36578a;
                }
                strM24880j = strM36581c;
            }
        }
        if (TextUtils.isEmpty(strM24870f) || TextUtils.isEmpty(strM24880j)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideModelHolde", "getCurrentManeuverPointExit: 获取高速数据");
            }
            if (m35099b(C6942m.m36610w().m36628g() - i11, i10)) {
                String strM36626e = C6942m.m36610w().m36626e();
                String strM36613a = C6942m.m36610w().m36613a();
                if (TextUtils.isEmpty(strM36626e) || TextUtils.isEmpty(strM36613a)) {
                    if (TextUtils.isEmpty(strM24870f)) {
                        strM24870f = strM36626e;
                    }
                    if (TextUtils.isEmpty(strM24880j)) {
                    }
                } else {
                    strM24870f = strM36626e;
                }
                strM24880j = strM36613a;
            }
        }
        if (TextUtils.isEmpty(strM24870f) || TextUtils.isEmpty(strM24880j)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideModelHolde", "getCurrentManeuverPointExit: 高速最近的出口");
            }
            C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
            C5249e c5249eM26493m = c5466iM37233a != null ? c5466iM37233a.m26493m() : null;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideModelHolde", "updateRasterMapInfo,nextExit=" + c5249eM26493m);
            }
            if (c5249eM26493m != null && m35099b(c5249eM26493m.m24847a(), i10)) {
                String strM24870f2 = c5249eM26493m.m24870f();
                String strM24880j2 = c5249eM26493m.m24880j();
                if (TextUtils.isEmpty(strM24870f2) || TextUtils.isEmpty(strM24880j2)) {
                    if (TextUtils.isEmpty(strM24870f)) {
                        strM24870f = strM24870f2;
                    }
                    if (TextUtils.isEmpty(strM24880j)) {
                    }
                } else {
                    strM24870f = strM24870f2;
                }
                strM24880j = strM24880j2;
            }
        }
        if (TextUtils.isEmpty(strM24870f) && TextUtils.isEmpty(strM24880j)) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", strM24870f);
        bundle.putString("name", strM24880j);
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static C6848a m35100d() {
        return b.f32534a;
    }

    /* JADX INFO: renamed from: b */
    public void m35104b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideModelHolde", "setIsShowExitMainRoadGuide: " + z10 + ", cloud:" + C5044f.m23195c().f24119c.f24302l0);
        }
        if (C5044f.m23195c().f24119c.f24302l0) {
            C6929b0.m36405D().m36431e(z10);
        } else {
            C6929b0.m36405D().m36431e(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m35105c() {
        C6929b0 c6929b0M36405D = C6929b0.m36405D();
        if (C6851a.m35113X1().m35366y0() || C6851a.m35113X1().m35184N0()) {
            boolean zM35184N0 = C6851a.m35113X1().m35184N0();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleGuideModelHolde", "naviListenerCallback isVdrFuzzyMode = " + zM35184N0);
            }
            BNRouteGuider.getInstance().messageCallback(1, 0, 0, new C5242a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, zM35184N0 ? m35100d().m35103b() : c6929b0M36405D.m36432f())));
            return;
        }
        Bundle bundle = C6929b0.f33539z;
        int i10 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
        String string = bundle.getString("road_name");
        String string2 = bundle.getString("icon_name");
        if (C6929b0.m36405D().m36455x()) {
            string2 = "turn_front.png";
        }
        C5242a c5242a = new C5242a(i10, string, c6929b0M36405D.m36426d(string2), c6929b0M36405D.m36428d().m36591d());
        c5242a.m24817a(string2);
        BNRouteGuider.getInstance().messageCallback(1, 0, 0, c5242a);
    }

    private C6848a() {
    }

    /* JADX INFO: renamed from: b */
    private static boolean m35099b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideModelHolde", "isSamePosition addDist1: " + i10 + ",addDist2: " + i11);
        }
        return Math.abs(i10 - i11) <= 2;
    }

    /* JADX INFO: renamed from: b */
    public String m35103b() {
        return C6828x.m34987a().m35153D();
    }

    /* JADX INFO: renamed from: a */
    public void m35102a(boolean z10) {
        if (C6929b0.m36405D().m36422b(z10)) {
            C6741d.m33915k().m33924b(!z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public Drawable m35101a() {
        return C6828x.m34987a().m35156E();
    }
}
