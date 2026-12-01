package com.baidu.navisdk.p159ui.routeguide.brule.data;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.umeng.analytics.pro.C11869f;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.data.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6791a implements InterfaceC4485c {
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX INFO: renamed from: b */
    private String m34278b(String str) {
        C5249e c5249eM26492l;
        if (!TextUtils.isEmpty(str) && str.startsWith("charge")) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length == 3) {
                C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
                if (!TextUtils.equals(strArrSplit[1], "first") || c5466iM37233a == null) {
                    c5249eM26492l = null;
                } else {
                    c5249eM26492l = c5466iM37233a.m26492l();
                    C4878b c4878b = c5249eM26492l == null ? null : (C4878b) c5249eM26492l.m24848a("charge_station_info");
                    if (c4878b == null || c4878b.m22106t()) {
                        c5249eM26492l = null;
                    }
                }
                C4878b c4878b2 = c5249eM26492l == null ? null : (C4878b) c5249eM26492l.m24848a("charge_station_info");
                if (TextUtils.equals(strArrSplit[2], "distance")) {
                    if (c5249eM26492l == null) {
                        return null;
                    }
                    return String.valueOf(c5249eM26492l.m24883m());
                }
                if (TextUtils.equals(strArrSplit[2], "name")) {
                    if (c4878b2 == null) {
                        return null;
                    }
                    return String.valueOf(c4878b2.m22098l());
                }
                if (TextUtils.equals(strArrSplit[2], "distance_km")) {
                    if (c5249eM26492l == null) {
                        return null;
                    }
                    return c5249eM26492l.m24885o() + c5249eM26492l.m24884n();
                }
                if (TextUtils.equals(strArrSplit[2], "number_all")) {
                    if (c4878b2 == null) {
                        return null;
                    }
                    return String.valueOf(c4878b2.m22088e().m22123d() + c4878b2.m22088e().m22131h());
                }
                if (TextUtils.equals(strArrSplit[2], "number_free")) {
                    if (c4878b2 == null) {
                        return null;
                    }
                    return String.valueOf(c4878b2.m22088e().m22120c() + c4878b2.m22088e().m22129g());
                }
                if (TextUtils.equals(strArrSplit[2], "lat")) {
                    if (c4878b2 == null || c4878b2.m22094h() == null) {
                        return null;
                    }
                    return String.valueOf(c4878b2.m22094h().getLatitudeE6());
                }
                if (TextUtils.equals(strArrSplit[2], C11869f.f67377D)) {
                    if (c4878b2 == null || c4878b2.m22094h() == null) {
                        return null;
                    }
                    return String.valueOf(c4878b2.m22094h().getLongitudeE6());
                }
                if (TextUtils.equals(strArrSplit[2], "uid")) {
                    return c4878b2 == null ? "" : String.valueOf(c4878b2.m22104r());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private String m34279c(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("charge")) {
            return m34278b(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    @Override // com.baidu.navisdk.behavrules.data.InterfaceC4485c
    /* JADX INFO: renamed from: a */
    public String mo19807a(String str) {
        byte b10;
        int iHashCode = str.hashCode();
        if (iHashCode != -1644996657) {
            if (iHashCode != 708590526) {
                if (iHashCode == 1415674099 && str.equals("end_node_type")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("ne_has_end_attch_charge")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str.equals("is_tesla_scene")) {
            b10 = 2;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            return m34277b();
        }
        if (b10 != 1) {
            return b10 != 2 ? m34279c(str) : String.valueOf(true);
        }
        return String.valueOf(m34280c());
    }

    /* JADX INFO: renamed from: c */
    private boolean m34280c() {
        return false;
    }

    @Override // com.baidu.navisdk.behavrules.data.InterfaceC4485c
    /* JADX INFO: renamed from: a */
    public String mo19806a() {
        return "nav_newEng";
    }

    /* JADX INFO: renamed from: b */
    private String m34277b() {
        return null;
    }
}
