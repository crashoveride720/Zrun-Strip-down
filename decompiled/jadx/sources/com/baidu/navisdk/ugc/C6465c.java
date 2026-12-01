package com.baidu.navisdk.ugc;

import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.ugc.report.data.datarepository.C6560b;
import com.baidu.navisdk.ugc.report.data.datarepository.C6562d;
import com.baidu.navisdk.ugc.report.data.datarepository.C6564f;
import com.baidu.navisdk.ugc.utils.C6613d;
import com.baidu.navisdk.ugc.utils.C6620k;
import com.baidu.navisdk.ugc.utils.C6623n;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6465c {

    /* JADX INFO: renamed from: b */
    private static String f29845b = "";

    /* JADX INFO: renamed from: a */
    private b f29846a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo31542a(boolean z10);
    }

    public C6465c(b bVar) {
        this.f29846a = bVar;
    }

    /* JADX INFO: renamed from: a */
    private List<InterfaceC7339m> m31535a(int i10, String str) {
        try {
            ArrayList arrayList = new ArrayList();
            C6623n c6623n = new C6623n();
            String str2 = C7261e0.m38054e() + "";
            arrayList.add(new C7336j("cuid", str2));
            c6623n.m33295a("cuid=" + URLEncoder.encode(str2, DataUtil.UTF8));
            arrayList.add(new C7336j(MapItem.KEY_ITEM_SID, "1"));
            c6623n.m33295a("&sid=" + URLEncoder.encode("1", DataUtil.UTF8));
            arrayList.add(new C7336j(C11807bt.f67116x, "0"));
            c6623n.m33295a("&os=" + URLEncoder.encode("0", DataUtil.UTF8));
            String str3 = C7261e0.m38065k() + "";
            arrayList.add(new C7336j("sv", str3));
            c6623n.m33295a("&sv=" + URLEncoder.encode(str3, DataUtil.UTF8));
            String str4 = C7261e0.f34692b + "";
            arrayList.add(new C7336j("osv", str4));
            c6623n.m33295a("&osv=" + URLEncoder.encode(str4, DataUtil.UTF8));
            String str5 = m31539b() + "";
            arrayList.add(new C7336j("cityCode", str5));
            c6623n.m33295a("&cityCode=" + URLEncoder.encode(str5, DataUtil.UTF8));
            arrayList.add(new C7336j("mb", VDeviceAPI.getPhoneType()));
            c6623n.m33295a("&mb=" + URLEncoder.encode(VDeviceAPI.getPhoneType()));
            String str6 = C6613d.m33256f(i10) + "";
            arrayList.add(new C7336j("business_trigger", str6));
            c6623n.m33295a("&business_trigger=".concat(str6));
            arrayList.add(new C7336j("key", str));
            c6623n.m33295a("&key=" + str);
            if (!TextUtils.isEmpty(f29845b)) {
                arrayList.add(new C7336j("etag", f29845b));
                c6623n.m33295a("&etag=" + f29845b);
            }
            C7325a.m38526a(arrayList);
            String strM23170a = C5042d.m23170a(arrayList);
            String urlParamsSign = JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_CloudConfig", "unsign str: " + strM23170a);
                enumC7268i.m38122e("UgcModule_CloudConfig", "hassign sign:" + urlParamsSign);
            }
            arrayList.add(new C7336j(HttpConstants.SIGN, urlParamsSign));
            c6623n.m33295a("&sign=" + URLEncoder.encode(urlParamsSign, DataUtil.UTF8));
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_CloudConfig", "params:" + c6623n.toString());
            }
            return arrayList;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private int m31539b() {
        return C6620k.f31313a.m33290a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.c$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f29847a;

        public a(int i10) {
            this.f29847a = i10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_CloudConfig", "getUgcExtremeEventCloudConfig onSuccess: " + i10 + ", " + str);
            }
            boolean zM31538a = false;
            try {
                zM31538a = C6465c.this.m31538a(new JSONObject(str), this.f29847a);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_CloudConfig", "onSuccess: " + zM31538a);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (!zM31538a || C6465c.this.f29846a == null) {
                return;
            }
            C6465c.this.f29846a.mo31542a(zM31538a);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_CloudConfig", "getUgcExtremeEventCloudConfig onFailure: " + i10 + ", responseString:" + str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31541a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_CloudConfig", "getUgcExtremeEventCloudConfig: " + i10);
        }
        List<InterfaceC7339m> listM31535a = m31535a(i10, "ugc_extreme_weather_item");
        if (listM31535a == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_CloudConfig", "getUgcExtremeEventCloudConfig getServiceReqParam exception");
                return;
            }
            return;
        }
        C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("GetCloudConf"), C7329c.m38542a(listM31535a), new a(i10), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m31538a(JSONObject jSONObject, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_CloudConfig", "parseUgcExtremeEventCloudConfig: " + jSONObject);
        }
        try {
            if (jSONObject.getInt("errno") == 0 && jSONObject.getString("errmsg").equals("success")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                ArrayList<C6560b> arrayList = new ArrayList<>(C6562d.m32736h().m32743c());
                ArrayList<C6560b> arrayList2 = new ArrayList<>(C6562d.m32736h().m32745e());
                boolean zM31537a = m31537a(arrayList, arrayList2);
                if (jSONObject2.has("ugc_extreme_weather_item")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("ugc_extreme_weather_item");
                    C6560b c6560b = jSONObjectOptJSONObject != null ? new C6560b(jSONObjectOptJSONObject.optString(MessageBundle.TITLE_ENTRY), jSONObjectOptJSONObject.optInt("type"), jSONObjectOptJSONObject.optString("icon")) : null;
                    if (c6560b != null && C6564f.m32767e().m32778d(c6560b.f30834b)) {
                        zM31537a = true;
                        C6564f.m32767e().m32772a(c6560b, 1);
                        arrayList.add(c6560b);
                        C6560b c6560b2 = new C6560b(c6560b.f30833a, c6560b.f30834b, c6560b.f30835c);
                        C6564f.m32767e().m32772a(c6560b2, 2);
                        arrayList2.add(c6560b2);
                        C6562d.m32736h().m32743c().clear();
                        C6562d.m32736h().m32743c().addAll(arrayList);
                        C6562d.m32736h().m32745e().clear();
                        C6562d.m32736h().m32745e().addAll(arrayList2);
                    }
                }
                f29845b = jSONObject2.optString("etag");
                return zM31537a;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_CloudConfig", "parseUgcExtremeEventCloudConfig get ugc cloud config failed or content not modified");
            }
            return false;
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_CloudConfig", "parseUgcExtremeEventCloudConfig exception: " + e10.toString());
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m31537a(ArrayList<C6560b> arrayList, ArrayList<C6560b> arrayList2) {
        boolean z10;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                z10 = false;
                break;
            }
            int i11 = arrayList.get(i10).f30834b;
            if (i11 == 55 || i11 == 51 || i11 == 54 || i11 == 53) {
                arrayList.remove(i10);
                z10 = true;
                break;
            }
            i10++;
        }
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            int i13 = arrayList2.get(i12).f30834b;
            if (i13 == 55 || i13 == 51 || i13 == 54 || i13 == 53) {
                arrayList2.remove(i12);
                return true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m31540a() {
        this.f29846a = null;
    }
}
