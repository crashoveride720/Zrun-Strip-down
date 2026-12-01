package com.baidu.platform.comapi.util;

import android.text.TextUtils;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4101t;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7694g {

    /* JADX INFO: renamed from: com.baidu.platform.comapi.util.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C7694g f37271a = new C7694g();
    }

    /* JADX INFO: renamed from: c */
    private ArrayList<LatLng> m40988c(String str) {
        return new C4101t().m17786e(str);
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<LatLng> m40989a(String str, int i10) {
        if (!TextUtils.isEmpty(str) && i10 != EncodePointType.NONE.ordinal()) {
            if (i10 == EncodePointType.BUILDINGINFO.ordinal()) {
                return m40990b(str);
            }
            if (i10 == EncodePointType.AOI.ordinal()) {
                return m40987a(str);
            }
            if (i10 == EncodePointType.RECOGNIZE_AOI.ordinal()) {
                return m40988c(str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<LatLng> m40990b(String str) {
        return new C4101t().m17785d(str);
    }

    /* JADX INFO: renamed from: a */
    public static C7694g m40986a() {
        return a.f37271a;
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<LatLng> m40987a(String str) {
        return new C4101t().m17784b(str);
    }
}
