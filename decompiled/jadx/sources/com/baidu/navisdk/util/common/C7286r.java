package com.baidu.navisdk.util.common;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comjni.tools.JNITools;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.r */
/* JADX INFO: loaded from: classes3.dex */
public class C7286r {
    /* JADX INFO: renamed from: a */
    public static GeoPoint m38258a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("strkey", str);
        JNITools.TransGeoStr2Pt(bundle);
        GeoPoint geoPoint = new GeoPoint();
        int i10 = bundle.getInt(MapBundleKey.MapObjKey.OBJ_SL_PTX, 0);
        int i11 = bundle.getInt(MapBundleKey.MapObjKey.OBJ_SL_PTY, 0);
        if (i10 != 0 && i11 != 0) {
            Bundle bundleM38261b = m38261b(i10, i11);
            geoPoint.setLongitudeE6(bundleM38261b.getInt("LLx"));
            geoPoint.setLatitudeE6(bundleM38261b.getInt("LLy"));
        }
        return geoPoint;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m38261b(int i10, int i11) {
        Bundle bundleM38255a = m38255a(i10, i11);
        if (bundleM38255a == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("LLx", 0);
            bundle.putInt("LLy", 0);
            return bundle;
        }
        int i12 = (int) (bundleM38255a.getDouble("LLx") * 100000.0d);
        int i13 = (int) (bundleM38255a.getDouble("LLy") * 100000.0d);
        bundleM38255a.putInt("LLx", i12);
        bundleM38255a.putInt("LLy", i13);
        return bundleM38255a;
    }

    /* JADX INFO: renamed from: c */
    public static String m38263c(double d10, double d11) {
        Bundle bundleM38260b;
        if (d10 == 0.0d || d11 == 0.0d || (bundleM38260b = m38260b(d10, d11)) == null) {
            return null;
        }
        return bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy");
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m38265d(int i10, int i11) {
        Bundle bundle = new Bundle();
        bundle.putDouble("x", ((double) i10) / 100000.0d);
        bundle.putDouble("y", ((double) i11) / 100000.0d);
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    public static GeoPoint m38266e(double d10, double d11) {
        Bundle bundleWgs84ToGcj02;
        GeoPoint geoPoint = new GeoPoint();
        if ((d10 == 0.0d && d11 == 0.0d) || (bundleWgs84ToGcj02 = JNITools.Wgs84ToGcj02(d10, d11)) == null) {
            return geoPoint;
        }
        int i10 = (int) (bundleWgs84ToGcj02.getDouble("LLx") * 100000.0d);
        geoPoint.setLatitudeE6((int) (bundleWgs84ToGcj02.getDouble("LLy") * 100000.0d));
        geoPoint.setLongitudeE6(i10);
        return geoPoint;
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m38264d(double d10, double d11) {
        Bundle bundleGcj02ToWgs84 = JNITools.Gcj02ToWgs84(d10, d11);
        if (bundleGcj02ToWgs84 != null) {
            return bundleGcj02ToWgs84;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("LLx", 0);
        bundle.putInt("LLy", 0);
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m38260b(double d10, double d11) {
        try {
            Bundle bundleGcj02ToBd09mc = JNITools.Gcj02ToBd09mc(d10, d11);
            if (bundleGcj02ToBd09mc != null) {
                return bundleGcj02ToBd09mc;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        Bundle bundle = new Bundle();
        bundle.putInt("MCx", 0);
        bundle.putInt("MCy", 0);
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m38262c(int i10, int i11) {
        try {
            Bundle bundleGcj02ToBd09mc = JNITools.Gcj02ToBd09mc(((double) i10) / 100000.0d, ((double) i11) / 100000.0d);
            if (bundleGcj02ToBd09mc != null) {
                return bundleGcj02ToBd09mc;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        Bundle bundle = new Bundle();
        bundle.putInt("MCx", 0);
        bundle.putInt("MCy", 0);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static GeoPoint m38256a(double d10, double d11) {
        Bundle bundleBd09llToGcj02;
        GeoPoint geoPoint = new GeoPoint();
        if ((d10 == 0.0d && d11 == 0.0d) || (bundleBd09llToGcj02 = JNITools.Bd09llToGcj02(d10, d11)) == null) {
            return geoPoint;
        }
        int i10 = (int) (bundleBd09llToGcj02.getDouble("LLx") * 100000.0d);
        geoPoint.setLatitudeE6((int) (bundleBd09llToGcj02.getDouble("LLy") * 100000.0d));
        geoPoint.setLongitudeE6(i10);
        return geoPoint;
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m38255a(int i10, int i11) {
        try {
            Bundle bundleBd09mcToGcj02 = JNITools.Bd09mcToGcj02(i10, i11);
            if (bundleBd09mcToGcj02 != null) {
                return bundleBd09mcToGcj02;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("LLx", 0.0d);
        bundle.putDouble("LLy", 0.0d);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static double m38254a(double d10, double d11, double d12, double d13) {
        Bundle bundle = new Bundle();
        bundle.putDouble("x1", d10);
        bundle.putDouble("y1", d11);
        bundle.putDouble("x2", d12);
        bundle.putDouble("y2", d13);
        JNITools.GetDistanceByMC(bundle);
        if (bundle.containsKey("distance")) {
            return bundle.getDouble("distance");
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: a */
    public static GeoPoint m38257a(C7505c c7505c) {
        GeoPoint geoPoint = new GeoPoint();
        if (c7505c != null && !c7505c.m39803e()) {
            Bundle bundleM38261b = m38261b(c7505c.m39801c(), c7505c.m39802d());
            geoPoint.setLongitudeE6(bundleM38261b.getInt("LLx", 0));
            geoPoint.setLatitudeE6(bundleM38261b.getInt("LLy", 0));
        }
        return geoPoint;
    }

    /* JADX INFO: renamed from: a */
    public static C7505c m38259a(GeoPoint geoPoint) {
        C7505c c7505c = new C7505c();
        if (geoPoint != null && geoPoint.isValid()) {
            Bundle bundleM38262c = m38262c(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6());
            c7505c.m39796a(bundleM38262c.getInt("MCx", 0));
            c7505c.m39800b(bundleM38262c.getInt("MCy", 0));
        }
        return c7505c;
    }
}
