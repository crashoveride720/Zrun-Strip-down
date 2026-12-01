package com.baidu.platform.core.share;

import android.text.TextUtils;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.share.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7947d extends AbstractC7566c {
    public C7947d(RouteShareURLOption routeShareURLOption) {
        m42631a(routeShareURLOption);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x01d0  */
    /* JADX INFO: renamed from: a */
    private void m42631a(RouteShareURLOption routeShareURLOption) {
        String str;
        String str2;
        String str3;
        String str4;
        C7959a c7959a = new C7959a();
        Point pointLl2point = CoordUtil.ll2point(routeShareURLOption.mFrom.getLocation());
        Point pointLl2point2 = CoordUtil.ll2point(routeShareURLOption.mTo.getLocation());
        String str5 = "2$$$$$$";
        if (pointLl2point != null) {
            str = "1$$$$" + pointLl2point.f36417x + SystemInfoUtil.COMMA + pointLl2point.f36418y + "$$";
        } else {
            str = "2$$$$$$";
        }
        String name = routeShareURLOption.mFrom.getName();
        String str6 = "";
        if (name == null || name.equals("")) {
            name = "起点";
        }
        String str7 = str + name + "$$0$$$$";
        if (pointLl2point2 != null) {
            str5 = "1$$$$" + pointLl2point2.f36417x + SystemInfoUtil.COMMA + pointLl2point2.f36418y + "$$";
        }
        String name2 = routeShareURLOption.mTo.getName();
        if (name2 == null || name2.equals("")) {
            name2 = "终点";
        }
        String str8 = str5 + name2 + "$$0$$$$";
        int iOrdinal = routeShareURLOption.mMode.ordinal();
        if (iOrdinal == 0) {
            c7959a.m42675a("sc", m42632b(routeShareURLOption.mFrom.getCity()) + "");
            c7959a.m42675a("ec", m42632b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=carRoute";
            str3 = "nav";
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    c7959a.m42675a("sc", m42632b(routeShareURLOption.mFrom.getCity()) + "");
                    c7959a.m42675a("ec", m42632b(routeShareURLOption.mTo.getCity()) + "");
                    str2 = "&sharecallbackflag=cycleRoute";
                    str3 = "cycle";
                } else if (iOrdinal != 3) {
                    str4 = "";
                } else {
                    str4 = "&i=" + routeShareURLOption.mPn + ",1,1&sharecallbackflag=busRoute";
                    c7959a.m42675a(C11807bt.f67028aL, routeShareURLOption.mCityCode + "");
                    str6 = "bt";
                }
                c7959a.m42675a("sn", str7);
                c7959a.m42675a("en", str8);
                if (!TextUtils.isEmpty(routeShareURLOption.mFrom.getPoiId())) {
                    c7959a.m42675a("origin_uid", routeShareURLOption.mFrom.getPoiId());
                }
                if (!TextUtils.isEmpty(routeShareURLOption.mTo.getPoiId())) {
                    c7959a.m42675a("destination_uid", routeShareURLOption.mTo.getPoiId());
                }
                this.f36397d.m42675a("url", "https://map.baidu.com/?newmap=1&s=" + str6 + (AppMD5.encodeUrlParamsValue("&" + c7959a.m42676a() + ("&start=" + name + "&end=" + name2)) + str4));
                this.f36397d.m42675a("from", "android_map_sdk");
            }
            c7959a.m42675a("sc", m42632b(routeShareURLOption.mFrom.getCity()) + "");
            c7959a.m42675a("ec", m42632b(routeShareURLOption.mTo.getCity()) + "");
            str2 = "&sharecallbackflag=footRoute";
            str3 = "walk";
        }
        String str9 = str2;
        str6 = str3;
        str4 = str9;
        c7959a.m42675a("sn", str7);
        c7959a.m42675a("en", str8);
        if (!TextUtils.isEmpty(routeShareURLOption.mFrom.getPoiId())) {
            c7959a.m42675a("origin_uid", routeShareURLOption.mFrom.getPoiId());
        }
        if (!TextUtils.isEmpty(routeShareURLOption.mTo.getPoiId())) {
            c7959a.m42675a("destination_uid", routeShareURLOption.mTo.getPoiId());
        }
        this.f36397d.m42675a("url", "https://map.baidu.com/?newmap=1&s=" + str6 + (AppMD5.encodeUrlParamsValue("&" + c7959a.m42676a() + ("&start=" + name + "&end=" + name2)) + str4));
        this.f36397d.m42675a("from", "android_map_sdk");
    }

    /* JADX INFO: renamed from: b */
    private int m42632b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42665o();
    }
}
