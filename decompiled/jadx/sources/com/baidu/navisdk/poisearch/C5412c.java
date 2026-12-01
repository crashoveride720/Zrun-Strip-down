package com.baidu.navisdk.poisearch;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.baidu.navisdk.cmdrequest.AbstractC4525a;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.jni.nativeif.JNISearchControl;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.poisearch.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5412c implements JNISearchConst {

    /* JADX INFO: renamed from: a */
    private static final String f26399a = "c";

    /* JADX INFO: renamed from: a */
    public static boolean m26024a(List<C4918x> list, int i10, int i11, int i12) {
        if (list == null) {
            return false;
        }
        LogUtil.m37974e(f26399a, "updateBkgCacheInfo: SearchPoi --> type: " + i10 + ", source: " + i11);
        ArrayList<Bundle> arrayList = new ArrayList<>();
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            try {
                C4918x c4918x = list.get(i13);
                GeoPoint geoPoint = c4918x.f23491k;
                Bundle bundle = new Bundle();
                bundle.putInt("Id", i13);
                bundle.putInt(JNISearchConst.JNI_LONGITUDE, geoPoint.getLongitudeE6());
                bundle.putInt("Latitude", geoPoint.getLatitudeE6());
                bundle.putInt(JNISearchConst.JNI_POI_BRAND_ID, c4918x.f23499s);
                bundle.putInt(JNISearchConst.JNI_SHOP_OPEN_TIME_COLOR, c4918x.f23504x);
                if (!TextUtils.isEmpty(c4918x.f23485e)) {
                    bundle.putString("Name", c4918x.f23485e);
                }
                if (!TextUtils.isEmpty(c4918x.f23500t)) {
                    bundle.putString(JNISearchConst.JNI_POI_TAG, c4918x.f23500t);
                }
                if (!TextUtils.isEmpty(c4918x.f23501u)) {
                    bundle.putString(JNISearchConst.JNI_ROUTE_COST, c4918x.f23501u);
                }
                if (!TextUtils.isEmpty(c4918x.f23505y)) {
                    bundle.putString(JNISearchConst.JNI_SHOP_OPEN_TIME, c4918x.f23505y);
                }
                if (!TextUtils.isEmpty(c4918x.f23478A)) {
                    bundle.putString(JNISearchConst.JNI_STD_TAG_INFO, c4918x.f23478A);
                }
                arrayList.add(bundle);
            } catch (Exception unused) {
                LogUtil.m37974e(f26399a, "exception for android system : java.lang.String cannot be cast to java.lang.Object[]");
            }
        }
        C5415a.m26041k().m26048b(i10);
        if (i11 == 2) {
            i11 = 1;
        }
        return JNISearchControl.sInstance.updateBkgCache(arrayList, i10, i11, i12) == 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m26026b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() <= 127) {
            return str;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f26399a, "trimKeywordByLength() to trim.  input=".concat(str));
        }
        return str.substring(0, 127);
    }

    /* JADX INFO: renamed from: c */
    public static int m26029c(int i10) {
        int iM26028c = m26028c();
        if (i10 == 3) {
            return (iM26028c == 2 || iM26028c == 0) ? 3 : 1;
        }
        if (i10 == 2) {
            return (iM26028c == 3 || iM26028c == 1) ? 4 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m26028c() {
        return JNISearchControl.sInstance.getNetModeOfLastResult();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m26027b() {
        int iClearPoiCache;
        try {
            iClearPoiCache = JNISearchControl.sInstance.clearPoiCache();
        } catch (Throwable th2) {
            LogUtil.m37974e(f26399a, "clearPoiCache throwable: " + th2);
            iClearPoiCache = -1;
        }
        return iClearPoiCache == 0;
    }

    /* JADX INFO: renamed from: b */
    public static C4904j m26025b(int i10) {
        return JNISearchControl.sInstance.getParentDistrict(i10);
    }

    /* JADX INFO: renamed from: a */
    public static C4904j m26017a(GeoPoint geoPoint, int i10) {
        LogUtil.m37974e("PoiSearch", "getDistrictByPoint");
        return JNISearchControl.sInstance.getDistrictByPoint(geoPoint, i10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26021a(GeoPoint geoPoint, int i10, int i11, Handler handler) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f26399a, "asynGetPoiByPoint: " + geoPoint);
        }
        if (geoPoint == null) {
            return false;
        }
        C4538i c4538i = new C4538i((Class<? extends AbstractC4525a>) CmdSearchByPoint.class, 1, handler, 1003, i11);
        CmdSearchByPoint.m25992a(c4538i, 1, geoPoint, i10);
        C4526b.m20057a().m20064a(c4538i);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26022a(GeoPoint geoPoint, int i10, Handler handler) {
        if (geoPoint == null || !geoPoint.isValid()) {
            return false;
        }
        if (!C5098a.m23421a()) {
            LogUtil.m37974e("PoiSearch", "engine is not onCreateView succ...");
            return false;
        }
        C4538i c4538i = new C4538i((Class<? extends AbstractC4525a>) CmdSearchByPoint.class, 1, handler, 1003, i10);
        CmdSearchByPoint.m25991a(c4538i, 2, geoPoint);
        C4526b.m20057a().m20064a(c4538i);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static C4904j m26016a(int i10) {
        return JNISearchControl.sInstance.getDistrictById(i10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26023a(ArrayList<GeoPoint> arrayList, int i10, int i11, int i12) {
        if (arrayList == null) {
            return false;
        }
        LogUtil.m37974e(f26399a, "updateBkgCacheInfo: GeoPoint --> type: " + i10 + ", source: " + i11);
        try {
            ArrayList<Bundle> arrayList2 = new ArrayList<>();
            int size = arrayList.size();
            for (int i13 = 0; i13 < size; i13++) {
                GeoPoint geoPoint = arrayList.get(i13);
                Bundle bundle = new Bundle();
                bundle.putInt("Id", i13);
                bundle.putInt(JNISearchConst.JNI_LONGITUDE, geoPoint.getLongitudeE6());
                bundle.putInt("Latitude", geoPoint.getLatitudeE6());
                arrayList2.add(bundle);
            }
            C5415a.m26041k().m26048b(i10);
            if (i11 == 2) {
                i11 = 1;
            }
            return JNISearchControl.sInstance.updateBkgCache(arrayList2, i10, i11, i12) == 0;
        } catch (Exception e10) {
            LogUtil.m37974e(f26399a, "updateBkgCache() --> e = " + e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26020a(C4919y c4919y, int i10, Handler handler) {
        if (c4919y == null) {
            return false;
        }
        EnumC7268i.SEARCH.m38104a("asynSearchWithPager1() -- " + LogUtil.getCallStack());
        C4538i c4538i = new C4538i((Class<? extends AbstractC4525a>) CmdSearchWithPager.class, 1, handler, 1005, i10);
        CmdSearchWithPager.m25995a(c4538i, c4919y);
        C4526b.m20057a().m20064a(c4538i);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26019a() {
        int iClearBkgCache;
        try {
            iClearBkgCache = JNISearchControl.sInstance.clearBkgCache();
        } catch (Throwable th2) {
            LogUtil.m37974e(f26399a, "clearBkgCache throwable: " + th2);
            iClearBkgCache = -1;
        }
        return iClearBkgCache == 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m26015a(String str) {
        if (str == null) {
            return -1;
        }
        String[] strArrSplit = str.split(JNISearchConst.LAYER_ID_DIVIDER);
        if (strArrSplit.length != 3) {
            return -2;
        }
        try {
            return Integer.parseInt(strArrSplit[0]);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26018a(int i10, boolean z10) {
        if (!z10) {
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410315", "410315");
            return;
        }
        if (i10 == 1) {
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410311", "410311");
            return;
        }
        if (i10 == 2) {
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410312", "410312");
        } else if (i10 == 3) {
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410314", "410314");
        } else {
            if (i10 != 4) {
                return;
            }
            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410313", "410313");
        }
    }
}
