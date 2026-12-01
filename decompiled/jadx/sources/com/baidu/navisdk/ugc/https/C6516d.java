package com.baidu.navisdk.ugc.https;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.utils.C6618i;
import com.baidu.navisdk.ugc.utils.C6620k;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11869f;
import java.net.URLEncoder;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6516d {
    /* JADX INFO: renamed from: a */
    public static void m32358a(C6569a c6569a) {
        if (c6569a == null) {
            return;
        }
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        c6569a.f30957t = bundle.getString(C11869f.f67403aC);
        c6569a.f30958u = bundle.getString("mrsl");
        c6569a.f30944g = JNITrajectoryControl.sInstance.getCurrentUUID();
        c6569a.f30925Q = m32362e() + "";
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            if (c4927f.m22523o() != null) {
                GeoPoint geoPoint = c4927f.m22523o().getGeoPoint();
                if (geoPoint != null) {
                    Bundle bundleM38262c = C7286r.m38262c(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6());
                    c6569a.f30960w = bundleM38262c.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38262c.getInt("MCy");
                }
                c6569a.f30962y = c4927f.m22523o().getUID() + "";
                String description = c4927f.m22523o().getDescription();
                if (description == null || description.trim().equals("")) {
                    description = c4927f.m22523o().getName() + "";
                }
                c6569a.f30959v = description;
            }
            if (c4927f.m22508g() != null) {
                GeoPoint geoPoint2 = c4927f.m22508g().getGeoPoint();
                if (geoPoint2 != null) {
                    Bundle bundleM38262c2 = C7286r.m38262c(geoPoint2.getLongitudeE6(), geoPoint2.getLatitudeE6());
                    c6569a.f30961x = bundleM38262c2.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38262c2.getInt("MCy");
                }
                String uid = c4927f.m22508g().getUID();
                if (uid == null || uid.trim().equals("null")) {
                    uid = "";
                }
                c6569a.f30910B = uid;
                String description2 = c4927f.m22508g().getDescription();
                if (description2 == null || description2.trim().equals("")) {
                    description2 = c4927f.m22508g().getName() + "";
                }
                c6569a.f30911C = description2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m32359b() {
        String str;
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getVehicleInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("UgcModule_ReportHttp", "getCurrentLocationFromEngine: " + bundle);
        }
        try {
            Bundle bundleM38260b = C7286r.m38260b(bundle.getDouble("vehicle_stPosX"), bundle.getDouble("vehicle_stPosY"));
            if (bundleM38260b != null) {
                str = bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy");
            } else {
                str = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("UgcModule_ReportHttp", "getCurrentLocationFromEngine exception: " + e10);
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.UGC;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("UgcModule_ReportHttp", "getCurrentLocationFromEngine: " + str);
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    private static String m32360c() {
        Bundle bundleM38260b;
        C4906l c4906lM33275a = C6618i.f31303a.m33275a();
        if (c4906lM33275a == null || (bundleM38260b = C7286r.m38260b(c4906lM33275a.f23359b, c4906lM33275a.f23358a)) == null) {
            return "";
        }
        return bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy");
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m32361d() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getVehicleInfo(bundle);
        try {
            return C7286r.m38260b(bundle.getDouble("vehicle_stPosX"), bundle.getDouble("vehicle_stPosY"));
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_ReportHttp", "from engine get vehicle info exception: " + e10.toString());
            }
            return bundle;
        }
    }

    /* JADX INFO: renamed from: e */
    private static int m32362e() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(10, bundle);
        return bundle.getInt("linkidx", 0);
    }

    /* JADX INFO: renamed from: a */
    public static String m32357a(boolean z10) {
        String str;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_ReportHttp", "getCurrentLocationPoint isNeedGetFromEngine:" + z10);
        }
        if (z10) {
            Bundle bundleM32361d = m32361d();
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_ReportHttp", "getCurrentLocationPoint: " + bundleM32361d);
            }
            try {
                str = bundleM32361d.getInt("MCx") + SystemInfoUtil.COMMA + bundleM32361d.getInt("MCy");
            } catch (Exception e10) {
                e10.printStackTrace();
                EnumC7268i enumC7268i3 = EnumC7268i.UGC;
                if (enumC7268i3.m38117c()) {
                    enumC7268i3.m38116c("UgcModule_ReportHttp", "from engine get vehicle info exception: " + e10.toString());
                }
                str = null;
            }
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.UGC;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("UgcModule_ReportHttp", "from engine get current location failed, isNeedGetFromEngine: " + z10);
        }
        return m32360c();
    }

    /* JADX INFO: renamed from: a */
    public static String m32355a(int i10) {
        if (i10 == -1) {
            return "";
        }
        return i10 + "";
    }

    /* JADX INFO: renamed from: a */
    public static int m32354a() {
        return C6620k.f31313a.m33290a();
    }

    /* JADX INFO: renamed from: a */
    public static String m32356a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, DataUtil.UTF8);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }
}
