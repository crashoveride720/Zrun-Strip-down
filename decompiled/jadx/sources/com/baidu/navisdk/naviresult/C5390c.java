package com.baidu.navisdk.naviresult;

import android.util.Base64;
import com.baidu.navisdk.comapi.trajectory.C4600d;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectory;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectoryGPSData;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.motorbike.logic.plate.C5112b;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5351c;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7280o;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;
import p687vo.C19605c;
import p687vo.C19606c0;

/* JADX INFO: renamed from: com.baidu.navisdk.naviresult.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5390c {

    /* JADX INFO: renamed from: a */
    public static final C5390c f26374a = new C5390c();

    private C5390c() {
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1 A[Catch: Exception -> 0x0086, TryCatch #0 {Exception -> 0x0086, blocks: (B:36:0x00c3, B:38:0x00f1, B:39:0x0100, B:8:0x001f, B:24:0x0072, B:28:0x0089, B:30:0x00a3, B:9:0x002d, B:11:0x0034, B:13:0x0042, B:15:0x004b, B:17:0x0054, B:19:0x005d, B:21:0x0066), top: B:43:0x0012, inners: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00f1, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final String m25937a(int i10, String str, ArrayList<NaviTrajectoryGPSData> arrayList) {
        String plate;
        int i11;
        int i12;
        String plate2;
        int i13;
        String string;
        EnumC7268i enumC7268i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (i10 == 1) {
                int i14 = C5276a.m25105b().m25115b(0).isEtc;
                plate = C5276a.m25105b().m25115b(0).getPlate();
                i11 = i14;
                i12 = 0;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        string = "";
                        plate2 = string;
                        i13 = 0;
                        i11 = 0;
                    } else {
                        C5351c c5351cMo25531b = C5350b.m25536f().mo25531b();
                        i11 = c5351cMo25531b.isEtc;
                        plate2 = c5351cMo25531b.getPlate();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("height", ((double) c5351cMo25531b.f26159h) / 1000.0d);
                            jSONObject2.put("width", ((double) c5351cMo25531b.f26158g) / 1000.0d);
                            jSONObject2.put("weight", ((double) c5351cMo25531b.f26156e) / 1000.0d);
                            jSONObject2.put("length", ((double) c5351cMo25531b.f26157f) / 1000.0d);
                            jSONObject2.put("axle_weight", ((double) c5351cMo25531b.f26160i) / 1000.0d);
                            jSONObject2.put("axle_count", c5351cMo25531b.f26161j);
                            string = jSONObject2.toString();
                            i13 = 2;
                        } catch (Exception e10) {
                            EnumC7268i.TRAJECTORY.m38116c("UgcFeeUtils", "get truck info error!" + e10);
                            i13 = 2;
                            string = "";
                        }
                    }
                    jSONObject.put("etc", i11 > 0 ? 1 : 0);
                    jSONObject.put("car_info", string);
                    jSONObject.put("car_plate", plate2);
                    jSONObject.put("vehicle_type", i13);
                    jSONObject.put("data_ver", str);
                    jSONObject.put("linkids", f26374a.m25939a(arrayList));
                    enumC7268i = EnumC7268i.TRAJECTORY;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38115c("create requestUgcFee json = " + jSONObject);
                    }
                    return new String(Base64.encode(C19606c0.m93812E(jSONObject.toString()), 2), C19605c.f98122b);
                }
                int i15 = C5112b.m23492d().mo23490b().isEtc;
                plate = C5112b.m23492d().mo23490b().getPlate();
                i11 = i15;
                i12 = 1;
            }
            plate2 = plate;
            i13 = i12;
            string = "";
            jSONObject.put("etc", i11 > 0 ? 1 : 0);
            jSONObject.put("car_info", string);
            jSONObject.put("car_plate", plate2);
            jSONObject.put("vehicle_type", i13);
            jSONObject.put("data_ver", str);
            jSONObject.put("linkids", f26374a.m25939a(arrayList));
            enumC7268i = EnumC7268i.TRAJECTORY;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38115c("create requestUgcFee json = " + jSONObject);
            }
            return new String(Base64.encode(C19606c0.m93812E(jSONObject.toString()), 2), C19605c.f98122b);
        } catch (Exception e11) {
            EnumC7268i.TRAJECTORY.m38116c("UgcFeeUtils", "create requestUgcFee param error!" + e11);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m25941b() {
        String string = UUID.randomUUID().toString();
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b("ugc_fee_tmp_id", string);
        return string;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m25940a(int i10, int i11) {
        boolean z10 = i10 == 1 || i10 == 3 || i10 == 2;
        int iM21095z = C4666b.m21095z();
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("shouldRequest carType = " + i10 + ", maxSize " + iM21095z);
        }
        return z10 && (iM21095z < 1 || i11 <= iM21095z);
    }

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, String> m25938a(String str, int i10, int i11) {
        String str2;
        HashMap<String, String> map = new HashMap<>();
        map.put("tmp_id", m25936a());
        map.put("cuid", C7261e0.m38054e());
        map.put("guid", str);
        map.put("classify", String.valueOf(i11));
        map.put("operate", "query");
        map.put("update_time", String.valueOf(System.currentTimeMillis()));
        NaviTrajectory naviTrajectoryM20627a = C4600d.m20641c().m20643a().m20627a(str);
        ArrayList<NaviTrajectoryGPSData> arrayListM20632b = C4600d.m20641c().m20643a().m20632b(str);
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getUgcFeeParams gpsDataList size = ");
            sb2.append(arrayListM20632b != null ? Integer.valueOf(arrayListM20632b.size()) : null);
            enumC7268i.m38121e(sb2.toString());
        }
        String str3 = naviTrajectoryM20627a != null ? naviTrajectoryM20627a.mDataVersion : null;
        String strM25937a = "";
        if (str3 != null && str3.length() != 0 && !C7280o.m38191a(arrayListM20632b)) {
            if (naviTrajectoryM20627a != null && (str2 = naviTrajectoryM20627a.mDataVersion) != null) {
                strM25937a = str2;
            }
            strM25937a = m25937a(i10, strM25937a, arrayListM20632b);
        }
        map.put("data", strM25937a);
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static final String m25936a() {
        String strM38134a = C7269i0.m38129a(C4665a.m20958c().m20959a()).m38134a("ugc_fee_tmp_id", "");
        return (strM38134a == null || strM38134a.length() == 0) ? m25941b() : strM38134a;
    }

    /* JADX INFO: renamed from: a */
    private final JSONArray m25939a(ArrayList<NaviTrajectoryGPSData> arrayList) {
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null && !arrayList.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (NaviTrajectoryGPSData naviTrajectoryGPSData : arrayList) {
                if (!hashSet.contains(Long.valueOf(naviTrajectoryGPSData.mLinkId))) {
                    long j10 = naviTrajectoryGPSData.mLinkId;
                    if (j10 > 0) {
                        hashSet.add(Long.valueOf(j10));
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("ld", naviTrajectoryGPSData.mLinkId);
                            jSONObject.put("ts", naviTrajectoryGPSData.mGpsTime);
                        } catch (Exception e10) {
                            EnumC7268i.TRAJECTORY.m38116c("UgcFeeUtils", "getLinkIdJSONArray error!" + e10);
                        }
                        jSONArray.put(jSONObject);
                    }
                }
            }
        }
        return jSONArray;
    }
}
