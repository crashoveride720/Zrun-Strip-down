package com.baidu.navisdk.module.trafficrecord;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.C4876c0;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5351c;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.trafficrecord.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5342a {

    /* JADX INFO: renamed from: d */
    private static final List<InterfaceC7339m> f26129d = new ArrayList();

    /* JADX INFO: renamed from: a */
    C5343b f26130a;

    /* JADX INFO: renamed from: b */
    ArrayList<C4876c0> f26131b = null;

    /* JADX INFO: renamed from: c */
    int f26132c = 1;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trafficrecord.a$b */
    public class b implements Runnable {
        public b(C5342a c5342a) {
        }

        @Override // java.lang.Runnable
        public void run() {
            TipTool.toast("请沿报备路线行驶，避免违章");
        }
    }

    public C5342a(C5343b c5343b) {
        this.f26130a = c5343b;
    }

    /* JADX INFO: renamed from: a */
    public void m25487a() {
        if (this.f26131b == null) {
            this.f26131b = m25492b();
        }
        if (this.f26131b.size() != 0) {
            C4876c0 c4876c0 = this.f26131b.get(0);
            List<InterfaceC7339m> list = f26129d;
            list.add(new C7336j("pass_id", c4876c0.f23069a));
            list.add(new C7336j("plate", c4876c0.f23070b));
            list.add(new C7336j("vehicle_type", c4876c0.f23071c + ""));
            list.add(new C7336j("register_date", c4876c0.f23072d + ""));
            list.add(new C7336j("expire_date", c4876c0.f23073e + ""));
            list.add(new C7336j("status", c4876c0.f23074f + ""));
            list.add(new C7336j("pass_title", c4876c0.f23075g));
            list.add(new C7336j("city_id", c4876c0.f23076h + ""));
            list.add(new C7336j("city_name", c4876c0.f23077i));
            list.add(new C7336j("info_ids", c4876c0.f23078j));
            list.add(new C7336j("limit_rule", c4876c0.f23079k));
        }
    }

    /* JADX INFO: renamed from: b */
    public String m25491b(ArrayList<C5344c> arrayList) throws JSONException {
        if (arrayList == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pass_id", arrayList.get(i10).m25506c());
            JSONArray jSONArray2 = new JSONArray();
            if (arrayList.get(i10).m25504b() != null) {
                for (int i11 = 0; i11 < arrayList.get(i10).m25504b().size(); i11++) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("x", Math.round(arrayList.get(i10).m25504b().get(i11).m25507a().doubleValue() * 1000000.0d) / 1000000.0d);
                    jSONObject2.put("y", Math.round(arrayList.get(i10).m25504b().get(i11).m25509b().doubleValue() * 1000000.0d) / 1000000.0d);
                    jSONArray2.put(i11, jSONObject2);
                }
            }
            jSONObject.put("data", jSONArray2);
            String str = "";
            if (arrayList.get(i10).m25500a() != null) {
                for (int i12 = 0; i12 < arrayList.get(i10).m25500a().size(); i12++) {
                    str = (str + (Math.round(arrayList.get(i10).m25500a().get(i12).m25507a().doubleValue() * 1000000.0d) / 1000000.0d) + SystemInfoUtil.COMMA) + (Math.round(arrayList.get(i10).m25500a().get(i12).m25509b().doubleValue() * 1000000.0d) / 1000000.0d) + ";";
                }
            }
            jSONObject.put("eye_point", str);
            if (!C4666b.m21082m0()) {
                long j10 = C4876c0.m22048a(arrayList.get(i10).m25506c(), C4666b.m20993a(3, C5350b.m25536f().mo25529a())).f23072d;
                long j11 = C4876c0.m22048a(arrayList.get(i10).m25506c(), C4666b.m20993a(3, C5350b.m25536f().mo25529a())).f23073e;
                jSONObject.put("register_date", j10);
                jSONObject.put("expire_date", j11);
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C5344c> m25493c() {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        BNRoutePlaner.getInstance().m20352a(arrayList);
        ArrayList<C5344c> arrayList2 = new ArrayList<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C5344c c5344c = new C5344c();
            c5344c.m25501a(arrayList.get(i10).getInt("enRecordType"));
            c5344c.m25502a(arrayList.get(i10).getString("strPassPortId"));
            double[] doubleArray = arrayList.get(i10).getDoubleArray("NEPosX");
            double[] doubleArray2 = arrayList.get(i10).getDoubleArray("NEPosY");
            if (doubleArray != null) {
                ArrayList<C5344c.a> arrayList3 = new ArrayList<>();
                for (int i11 = 0; i11 < doubleArray.length; i11++) {
                    C5344c.a aVar = new C5344c.a();
                    aVar.m25508a(Double.valueOf(doubleArray[i11]));
                    aVar.m25510b(Double.valueOf(doubleArray2[i11]));
                    arrayList3.add(aVar);
                }
                c5344c.m25505b(arrayList3);
            }
            double[] doubleArray3 = arrayList.get(i10).getDoubleArray("CameraNEPosX");
            double[] doubleArray4 = arrayList.get(i10).getDoubleArray("CameraNEPosY");
            if (doubleArray3 != null) {
                ArrayList<C5344c.a> arrayList4 = new ArrayList<>();
                for (int i12 = 0; i12 < doubleArray3.length; i12++) {
                    C5344c.a aVar2 = new C5344c.a();
                    aVar2.m25508a(Double.valueOf(doubleArray3[i12]));
                    aVar2.m25510b(Double.valueOf(doubleArray4[i12]));
                    arrayList4.add(aVar2);
                }
                c5344c.m25503a(arrayList4);
            }
            arrayList2.add(c5344c);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: d */
    public String m25494d() throws JSONException {
        C5351c c5351c = new C5351c(C5350b.m25536f().mo25531b());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("truck_type", c5351c.f26152a);
        jSONObject.put("width", c5351c.f26158g);
        jSONObject.put("height", c5351c.f26159h);
        jSONObject.put("length", c5351c.f26157f);
        jSONObject.put("emission", c5351c.f26153b);
        jSONObject.put("truck_ext", c5351c.f26168q);
        jSONObject.put("power_type", c5351c.f26154c);
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: e */
    public void m25495e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("TrafficRecordPop", "二次报备——静默");
        }
        ArrayList<C4876c0> arrayListM25492b = m25492b();
        ArrayList<C5344c> arrayListM25493c = m25493c();
        if (arrayListM25493c == null || arrayListM25493c.size() == 0 || arrayListM25492b == null || arrayListM25492b.size() == 0) {
            return;
        }
        for (int i10 = 0; i10 < arrayListM25492b.size(); i10++) {
            if (m25490a(arrayListM25492b.get(i10).f23069a, arrayListM25493c)) {
                m25489a(true);
                new Handler(Looper.getMainLooper()).post(new b(this));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trafficrecord.a$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f26133a;

        public a(boolean z10) {
            this.f26133a = z10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            int i11;
            C5343b.a aVar;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("TrafficRecordPop1", "onSuccess().statusCode=" + i10 + str);
            }
            int i12 = -1;
            try {
                JSONObject jSONObject = new JSONObject(str);
                i11 = jSONObject.getJSONObject("content").getInt("status");
                try {
                    i12 = jSONObject.getJSONObject("content").getInt("retry");
                } catch (JSONException e10) {
                    e = e10;
                    if (LogUtil.LOGGABLE) {
                        e.printStackTrace();
                    }
                }
            } catch (JSONException e11) {
                e = e11;
                i11 = -1;
            }
            if (i11 == 1) {
                if (this.f26133a) {
                    return;
                }
                C5343b c5343b = C5342a.this.f26130a;
                if (c5343b != null) {
                    c5343b.f26135a = 1;
                    c5343b.m25498b();
                    throw null;
                }
                if (c5343b == null || (aVar = c5343b.f26136b) == null) {
                    return;
                }
                aVar.m25499a();
                return;
            }
            String string = "网络连接失败";
            try {
                JSONArray jSONArray = new JSONObject(str).getJSONObject("content").getJSONArray("list");
                for (int i13 = 0; i13 < jSONArray.length(); i13++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i13);
                    if (jSONObject2.getInt("status") != 1) {
                        string = jSONObject2.getString("message");
                    }
                }
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
            boolean z10 = this.f26133a;
            C5342a c5342a = C5342a.this;
            if (!z10) {
                C5343b c5343b2 = c5342a.f26130a;
                if (c5343b2 == null) {
                    return;
                }
                c5343b2.m25497a(string);
                throw null;
            }
            c5342a.f26132c++;
            if (i12 != 1) {
                c5342a.f26132c = 1;
                TipTool.toast(string);
            } else {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("TrafficRecordPop", " 重新发起静默报备");
                }
                C5342a.this.m25489a(true);
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("TrafficRecordPop2", "onFailure().statusCode=" + i10);
            }
            boolean z10 = this.f26133a;
            C5342a c5342a = C5342a.this;
            if (!z10) {
                C5343b c5343b = c5342a.f26130a;
                if (c5343b == null) {
                    return;
                }
                c5343b.m25497a("网络连接失败");
                throw null;
            }
            int i11 = c5342a.f26132c + 1;
            c5342a.f26132c = i11;
            if (i11 > 5) {
                c5342a.f26132c = 1;
                TipTool.toast("备案网络不畅，请稍后重新算路");
            } else {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("TrafficRecordPop", "onFailure() 重新发起静默报备");
                }
                C5342a.this.m25489a(true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25489a(boolean z10) {
        if (z10) {
            ArrayList<C5344c> arrayListM25493c = m25493c();
            if (arrayListM25493c == null || arrayListM25493c.size() == 0) {
                return;
            }
            m25488a(arrayListM25493c);
            C7331e c7331e = new C7331e();
            c7331e.f35023a = true;
            C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("TrafficRecord"), C7329c.m38542a(f26129d), new a(z10), c7331e);
            return;
        }
        this.f26130a.m25496a();
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m25488a(ArrayList<C5344c> arrayList) {
        String strM25491b;
        List<InterfaceC7339m> list = f26129d;
        list.add(new C7336j("source", MapItem.KEY_IS_MAP_ITEM));
        list.add(new C7336j("cuid", C7261e0.m38054e()));
        list.add(new C7336j("times", this.f26132c + ""));
        list.add(new C7336j("sv", C7261e0.m38065k()));
        if (C4666b.m21082m0()) {
            list.add(new C7336j("bduss", C4666b.m21059g()));
            m25487a();
        }
        list.add(new C7336j("vehicle_type", "3"));
        String strMo25529a = C5350b.m25536f().mo25529a();
        list.add(new C7336j("plate", strMo25529a));
        try {
            strM25491b = m25491b(arrayList);
        } catch (JSONException e10) {
            e10.printStackTrace();
            strM25491b = "";
        }
        List<InterfaceC7339m> list2 = f26129d;
        list2.add(new C7336j("pass_data", strM25491b));
        try {
            list2.add(new C7336j("truck_info", m25494d()));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        String str = (System.currentTimeMillis() / 1000) + "";
        List<InterfaceC7339m> list3 = f26129d;
        list3.add(new C7336j("time", str));
        list3.add(new C7336j(HttpConstants.SIGN, m25486a(MapItem.KEY_IS_MAP_ITEM + str + strM25491b + strMo25529a)));
    }

    /* JADX INFO: renamed from: a */
    public static String m25486a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m25490a(String str, ArrayList<C5344c> arrayList) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (str.equals(arrayList.get(i10).m25506c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C4876c0> m25492b() {
        return C4876c0.m22050a(C4666b.m20993a(3, C5350b.m25536f().mo25529a()));
    }
}
