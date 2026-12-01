package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.model.datastruct.C4908n;
import com.baidu.navisdk.model.datastruct.C4909o;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5304b {

    /* JADX INFO: renamed from: a */
    private C4908n f25900a;

    /* JADX INFO: renamed from: b */
    private InterfaceC5305c f25901b = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.b$b */
    public static class b implements Comparator<C4907m> {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C4907m c4907m, C4907m c4907m2) {
            if (c4907m == null && c4907m2 == null) {
                return 0;
            }
            if (c4907m == null) {
                return Integer.MIN_VALUE;
            }
            if (c4907m2 == null) {
                return Integer.MAX_VALUE;
            }
            return c4907m.m22383a() - c4907m2.m22383a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.b$c */
    public class c implements InterfaceC5305c {
        private c(C5304b c5304b) {
        }

        @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.InterfaceC5305c
        /* JADX INFO: renamed from: a */
        public void mo25276a(C4908n c4908n) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMeteorModel", "NullMeteorDataChangeListener.onDataChanged --> meteorsAllRoute = " + c4908n);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x03b6  */
    /* JADX INFO: renamed from: b */
    public static C4908n m25271b() {
        String str;
        int i10;
        String str2;
        int i11;
        Bundle[] bundleArr;
        C4908n c4908n;
        ArrayList<C4909o> arrayList;
        int i12;
        C4909o c4909o;
        String str3;
        ArrayList<C4907m> arrayList2;
        int i13;
        String strOptString;
        String strOptString2;
        String str4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Bundle> cityPavementUgc = BNRouteGuider.getInstance().getCityPavementUgc();
        String str5 = "getAllMeteorsFromEngine";
        String str6 = "BNMeteorModel";
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("BNMeteorModel", "getAllMeteorsFromEngine", "routeBundleList", cityPavementUgc);
        }
        if (cityPavementUgc == null || cityPavementUgc.isEmpty()) {
            return null;
        }
        C4908n c4908n2 = new C4908n();
        ArrayList<C4909o> arrayList3 = new ArrayList<>();
        Iterator<Bundle> it = cityPavementUgc.iterator();
        int i14 = 0;
        int i15 = 0;
        while (it.hasNext()) {
            Bundle next = it.next();
            C4909o c4909o2 = new C4909o();
            String str7 = "";
            String string = next.getString("mrsl", "");
            int i16 = next.getInt("routeLen", i14);
            Bundle[] bundleArr2 = (Bundle[]) next.getParcelableArray("city_array");
            if (bundleArr2 != null) {
                HashSet hashSet = new HashSet();
                ArrayList<C4907m> arrayList4 = new ArrayList<>();
                long j10 = jCurrentTimeMillis;
                int length = bundleArr2.length;
                int i17 = 0;
                while (i17 < length) {
                    int i18 = length;
                    Bundle bundle = bundleArr2[i17];
                    Bundle bundle2 = bundle.getBundle("city_info");
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(str6, "getAllMeteorsFromEngine --> 第" + i15 + "条路线, cityInfoBundle = " + bundle2);
                    }
                    if (bundle2 == null) {
                        str4 = str5;
                        str6 = str6;
                        c4908n = c4908n2;
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        i13 = i15;
                        c4909o = c4909o2;
                        str3 = string;
                        str7 = str7;
                        i12 = i16;
                        bundleArr = bundleArr2;
                    } else {
                        String string2 = bundle2.getString("cityName");
                        bundleArr = bundleArr2;
                        String string3 = bundle2.getString("roadName");
                        c4908n = c4908n2;
                        int i19 = bundle2.getInt("cityId");
                        arrayList = arrayList3;
                        int i20 = bundle2.getInt("priority");
                        i12 = i16;
                        String str8 = "pointX";
                        c4909o = c4909o2;
                        str3 = string;
                        int i21 = (int) (bundle2.getDouble("pointX") * 100000.0d);
                        arrayList2 = arrayList4;
                        i13 = i15;
                        int i22 = (int) (bundle2.getDouble("pointY") * 100000.0d);
                        GeoPoint geoPoint = new GeoPoint(i21, i22);
                        Bundle bundleM38262c = C7286r.m38262c(i21, i22);
                        hashSet = hashSet;
                        String str9 = "roadName";
                        String str10 = "MCx";
                        String str11 = str5;
                        String str12 = "MCy";
                        C7505c c7505c = new C7505c(bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy"));
                        int i23 = bundle2.getInt("source");
                        int i24 = bundle2.getInt("cityAddDist");
                        int i25 = bundle2.getInt("cityEta");
                        String string4 = bundle2.getString("weatherDesc");
                        String string5 = bundle2.getString("weatherTemp");
                        String string6 = bundle2.getString("weatherImageUrl");
                        String str13 = "pointY";
                        boolean z10 = bundle2.getBoolean("isCritical");
                        try {
                            JSONObject jSONObject = new JSONObject(string6);
                            strOptString = jSONObject.optString("day", str7);
                            try {
                                strOptString2 = jSONObject.optString(NavigationLuaField.NAVI_LUA_NPC_LAUNCH_NIGHT, str7);
                                str7 = str7;
                            } catch (Exception e10) {
                                e = e10;
                                strOptString = strOptString;
                                if (LogUtil.LOGGABLE) {
                                    LogUtil.m37974e(str6, "getAllMeteorsFromEngine --> e = " + e);
                                }
                                strOptString2 = str7;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            strOptString = str7;
                        }
                        String str14 = strOptString;
                        C4907m.d dVar = new C4907m.d();
                        dVar.f23400a = string4;
                        dVar.f23401b = string5;
                        dVar.f23402c = str14;
                        dVar.f23403d = strOptString2;
                        dVar.f23404e = z10;
                        C4907m.b bVar = new C4907m.b();
                        bVar.f23386a = string2;
                        bVar.f23388c = string3;
                        bVar.f23387b = i19;
                        bVar.f23391f = i20;
                        bVar.f23390e = geoPoint;
                        bVar.f23389d = c7505c;
                        bVar.f23392g = i25;
                        Bundle[] bundleArr3 = (Bundle[]) bundle.getParcelableArray("ugc_array");
                        if (LogUtil.LOGGABLE) {
                            str4 = str11;
                            LogUtil.printList(str6, str4, "ugcBundles", bundleArr3 == null ? null : Arrays.asList(bundleArr3));
                        } else {
                            str4 = str11;
                        }
                        if (bundleArr3 != null && bundleArr3.length != 0) {
                            int length2 = bundleArr3.length;
                            int i26 = 0;
                            while (i26 < length2) {
                                Bundle bundle3 = bundleArr3[i26];
                                C4907m c4907m = new C4907m();
                                String string7 = bundle3.getString("description");
                                String string8 = bundle3.getString("visDesc");
                                int i27 = bundle3.getInt("pavementAddDist");
                                int i28 = length2;
                                Bundle[] bundleArr4 = bundleArr3;
                                int i29 = (int) (bundle3.getDouble(str8) * 100000.0d);
                                String str15 = str13;
                                String str16 = str8;
                                int i30 = (int) (bundle3.getDouble(str15) * 100000.0d);
                                GeoPoint geoPoint2 = new GeoPoint(i29, i30);
                                Bundle bundleM38262c2 = C7286r.m38262c(i29, i30);
                                String str17 = str10;
                                int i31 = i26;
                                int i32 = i20;
                                String str18 = str4;
                                String str19 = str12;
                                C7505c c7505c2 = new C7505c(bundleM38262c2.getInt(str17), bundleM38262c2.getInt(str19));
                                boolean z11 = bundle3.getBoolean("isForcePavementIcon");
                                int i33 = bundle3.getInt("source");
                                int i34 = bundle3.getInt("severityType");
                                int i35 = bundle3.getInt("roadEventType");
                                String str20 = str9;
                                String str21 = str6;
                                String string9 = bundle3.getString(str20);
                                long j11 = bundle3.getLong("id");
                                int i36 = bundle3.getInt("pavementEta");
                                c4907m.f23376a = i33;
                                c4907m.f23381f = dVar;
                                C4907m.c cVar = c4907m.f23380e;
                                cVar.f23393a = j11;
                                cVar.f23396d = string7;
                                cVar.f23397e = string8;
                                cVar.f23394b = string9;
                                cVar.f23395c = i34;
                                cVar.f23398f = i35;
                                cVar.f23399g = z11;
                                C4907m.b bVar2 = c4907m.f23378c;
                                bVar2.f23386a = string2;
                                bVar2.f23387b = i19;
                                bVar2.f23391f = c4907m.m22389e() ? i32 - 10 : i32;
                                C4907m.b bVar3 = c4907m.f23378c;
                                bVar3.f23390e = geoPoint2;
                                bVar3.f23389d = c7505c2;
                                bVar3.f23392g = i36;
                                C4907m.a aVar = c4907m.f23379d;
                                aVar.f23382a = i27;
                                aVar.f23385d = i27;
                                ArrayList<C4907m> arrayList5 = arrayList2;
                                if (m25270a(c4907m)) {
                                    arrayList5.add(c4907m);
                                }
                                i26 = i31 + 1;
                                arrayList2 = arrayList5;
                                str6 = str21;
                                bundleArr3 = bundleArr4;
                                str10 = str17;
                                str12 = str19;
                                str8 = str16;
                                length2 = i28;
                                i20 = i32;
                                str4 = str18;
                                str9 = str20;
                                str13 = str15;
                            }
                            str6 = str6;
                            str4 = str4;
                            arrayList2 = arrayList2;
                            hashSet = hashSet;
                        } else if (!hashSet.contains(string2)) {
                            C4907m c4907m2 = new C4907m();
                            c4907m2.f23376a = i23;
                            c4907m2.f23381f = dVar;
                            C4907m.a aVar2 = c4907m2.f23379d;
                            aVar2.f23382a = i24;
                            aVar2.f23385d = i24;
                            C4907m.c cVar2 = new C4907m.c();
                            c4907m2.f23380e = cVar2;
                            cVar2.f23399g = false;
                            cVar2.f23394b = string3;
                            c4907m2.f23378c = bVar;
                            bVar.f23391f = c4907m2.m22389e() ? i20 - 10 : i20;
                            if (m25270a(c4907m2)) {
                                arrayList2.add(c4907m2);
                                hashSet.add(string2);
                            }
                        }
                    }
                    i17++;
                    arrayList4 = arrayList2;
                    length = i18;
                    it = it;
                    bundleArr2 = bundleArr;
                    c4908n2 = c4908n;
                    arrayList3 = arrayList;
                    i16 = i12;
                    str6 = str6;
                    c4909o2 = c4909o;
                    string = str3;
                    i15 = i13;
                    str7 = str7;
                    str5 = str4;
                }
                String str22 = str5;
                String str23 = str6;
                C4908n c4908n3 = c4908n2;
                ArrayList<C4909o> arrayList6 = arrayList3;
                Iterator<Bundle> it2 = it;
                ArrayList<C4907m> arrayList7 = arrayList4;
                int i37 = i15;
                C4909o c4909o3 = c4909o2;
                String str24 = string;
                int i38 = i16;
                if (LogUtil.LOGGABLE) {
                    StringBuilder sb2 = new StringBuilder("第");
                    i10 = i37;
                    sb2.append(i10);
                    sb2.append("条路线, allMeteorListBeforeSort");
                    str = str23;
                    str2 = str22;
                    LogUtil.printList(str, str2, sb2.toString(), arrayList7);
                } else {
                    str = str23;
                    i10 = i37;
                    str2 = str22;
                }
                Collections.sort(arrayList7, new b());
                if (arrayList7.isEmpty()) {
                    i11 = 0;
                } else {
                    boolean zM25293a = C5307e.m25293a(arrayList7.get(0));
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(str, "getAllMeteorsFromEngine --> 第 " + i10 + "条路线, isShouldDeleteStartCityData = " + zM25293a);
                    }
                    if (zM25293a) {
                        i11 = 0;
                        arrayList7.remove(0);
                    } else {
                        i11 = 0;
                    }
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.printList(str, str2, "第" + i10 + "条路线, allMeteorListAfterSort", arrayList7);
                }
                c4909o3.m22410a(str24);
                c4909o3.m22409a(i38);
                c4909o3.m22411a(arrayList7);
                arrayList6.add(c4909o3);
                i15 = i10 + 1;
                arrayList3 = arrayList6;
                str6 = str;
                i14 = i11;
                str5 = str2;
                jCurrentTimeMillis = j10;
                it = it2;
                c4908n2 = c4908n3;
            }
        }
        long j12 = jCurrentTimeMillis;
        String str25 = str6;
        C4908n c4908n4 = c4908n2;
        c4908n4.m22401a(arrayList3);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(str25, "getAllMeteorsFromEngine --> get data from engine, costTime = " + (System.currentTimeMillis() - j12));
        }
        return c4908n4;
    }

    /* JADX INFO: renamed from: c */
    private void m25272c() {
        if (this.f25901b != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMeteorModel", "notifyDataChanged --> mMeteorsAllRoute = " + this.f25900a);
            }
            InterfaceC5305c interfaceC5305c = this.f25901b;
            C4908n c4908n = this.f25900a;
            interfaceC5305c.mo25276a(c4908n == null ? null : c4908n.m99649clone());
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m25273a() {
        try {
            C4908n c4908nM25271b = m25271b();
            if (c4908nM25271b == null) {
                this.f25900a = null;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNMeteorModel", "updateWeatherDataFromEngine!!!");
                }
                m25272c();
                return;
            }
            if (!c4908nM25271b.equals(this.f25900a)) {
                this.f25900a = c4908nM25271b;
                c4908nM25271b.m22400a(System.currentTimeMillis());
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNMeteorModel", "updateWeatherDataFromEngine!!!");
                }
                m25272c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25274a(InterfaceC5305c interfaceC5305c) {
        this.f25901b = interfaceC5305c;
        if (interfaceC5305c == null || this.f25900a == null) {
            return;
        }
        m25272c();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m25270a(C4907m c4907m) {
        C4907m.d dVar;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMeteorModel", "checkWeatherValid --> meteorInfo = " + c4907m);
        }
        if (c4907m == null || (dVar = c4907m.f23381f) == null || TextUtils.isEmpty(dVar.f23400a)) {
            return false;
        }
        C4907m.c cVar = c4907m.f23380e;
        if (cVar == null) {
            return true;
        }
        return !C5307e.m25295a(c4907m.f23381f.f23400a, cVar.f23396d, cVar.f23397e);
    }
}
