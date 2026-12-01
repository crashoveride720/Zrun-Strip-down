package com.baidu.navisdk.adapter.impl.locallimit;

import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4299a;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4300b;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4301c;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4302d;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4303e;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.center.AbstractC7327a;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4307d {

    /* JADX INFO: renamed from: f */
    private static String f21199f = "NavLocalLimitModel";

    /* JADX INFO: renamed from: a */
    public C4299a f21200a = new C4299a();

    /* JADX INFO: renamed from: b */
    public C4309f[] f21201b = new C4309f[3];

    /* JADX INFO: renamed from: c */
    public List<C4300b> f21202c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public Map<String, C4301c> f21203d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private String f21204e;

    public AbstractC4307d(String str) {
        f21199f = str;
    }

    /* JADX INFO: renamed from: b */
    private String m19060b(int i10, List<InterfaceC7339m> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7336j("cuid", C7261e0.m38054e()));
        arrayList.add(new C7336j("mb", C7261e0.f34691a));
        arrayList.add(new C7336j(C11807bt.f67116x, SpeechSynthesizer.REQUEST_HTTP_DNS_ON));
        arrayList.add(new C7336j("osv", C7261e0.f34692b));
        arrayList.add(new C7336j("pcn", C7261e0.m38058g()));
        arrayList.add(new C7336j("qt", "carplatformnavi"));
        arrayList.add(new C7336j("sv", C7261e0.m38065k()));
        arrayList.add(new C7336j("rp_format", BodyData.TYPE_JSON));
        arrayList.add(new C7336j(C11807bt.f67028aL, "limit"));
        arrayList.add(new C7336j("maptoken", m19077e()));
        if (EnumC7268i.f34754g0) {
            arrayList.add(new C7336j("TOHOST", "QA1"));
        }
        String strM19078f = m19078f();
        if (!TextUtils.isEmpty(strM19078f)) {
            arrayList.add(new C7336j("plate", strM19078f));
        }
        if (i10 == 0) {
            arrayList.add(new C7336j("m", "getRstCity"));
            arrayList.add(new C7336j("status", "1"));
            arrayList.add(new C7336j("geom", "1"));
        } else if (i10 == 1) {
            arrayList.add(new C7336j("m", "getcitybyinfoid"));
        } else if (i10 == 2 || i10 == 3) {
            arrayList.add(new C7336j("m", "rstgeom"));
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        mo19057a(i10, arrayList);
        C7325a.m38526a(arrayList);
        String strM19061b = m19061b(arrayList);
        if (TextUtils.isEmpty(strM19061b)) {
            strM19061b = "";
        }
        arrayList.add(new C7336j(HttpConstants.SIGN, strM19061b));
        String strM38540a = C7329c.m38540a(m19075d(), arrayList);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f21199f, "NavLocalLimitModel->getUrl=" + strM38540a);
        }
        return strM38540a;
    }

    /* JADX INFO: renamed from: c */
    private String m19062c(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(list.get(i10));
            if (i10 < size - 1) {
                sb2.append(SystemInfoUtil.COMMA);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    private List<C4303e> m19063e(String str) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f21199f, "requestCustomCityList ids = " + str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7336j("info_ids", str));
        String strM19060b = m19060b(1, arrayList);
        ArrayList arrayList2 = new ArrayList();
        C7328b.m38537a().mo18692a(strM19060b, null, new c(this, arrayList2), new C7331e(false));
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public List<C4303e> m19069a(List<String> list, List<String> list2, int i10) {
        String str;
        if (m19068a(i10) != null && m19068a(i10).size() > 0) {
            return m19068a(i10);
        }
        String strM19062c = m19062c(list);
        String strM19062c2 = m19062c(list2);
        if (!TextUtils.isEmpty(strM19062c)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM19062c);
            if (TextUtils.isEmpty(strM19062c2)) {
                str = "";
            } else {
                str = SystemInfoUtil.COMMA + strM19062c2;
            }
            sb2.append(str);
            strM19062c2 = sb2.toString();
        }
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f21199f, "requestRouteCityList ids = " + strM19062c2);
        }
        return m19063e(strM19062c2);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo19057a(int i10, List<InterfaceC7339m> list);

    /* JADX INFO: renamed from: d */
    public String m19075d() {
        return "https://newclient.map.baidu.com/client/phpui2/?";
    }

    /* JADX INFO: renamed from: f */
    public String m19078f() {
        String strM19079g = m19079g();
        return strM19079g == null ? "" : strM19079g;
    }

    /* JADX INFO: renamed from: g */
    public String m19079g() {
        return BNSettingManager.getPlateFromLocal();
    }

    /* JADX INFO: renamed from: h */
    public String m19080h() {
        return this.f21204e;
    }

    /* JADX INFO: renamed from: i */
    public List<C4300b> m19081i() {
        ArrayList arrayList = new ArrayList();
        C7328b.m38537a().mo18692a(m19060b(0, new ArrayList()), null, new a(this, arrayList), new C7331e(false));
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public void m19076d(String str) {
        this.f21204e = str;
    }

    /* JADX INFO: renamed from: c */
    public void m19074c() {
        for (int i10 = 0; i10 < 3; i10++) {
            this.f21201b[i10] = null;
        }
        m19072b();
    }

    /* JADX INFO: renamed from: c */
    public List<C4303e> m19073c(String str) {
        return m19063e(str);
    }

    /* JADX INFO: renamed from: e */
    public String m19077e() {
        return "552dc39c7d7eca972455060daa3f4634";
    }

    /* JADX INFO: renamed from: a */
    public C4301c m19065a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7336j("cityId", str));
        String strM19060b = m19060b(2, arrayList);
        C4301c c4301c = new C4301c();
        C7328b.m38537a().mo18692a(strM19060b, null, new b(c4301c), new C7331e(false));
        return c4301c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.d$a */
    public class a extends AbstractC7327a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f21205a;

        public a(AbstractC4307d abstractC4307d, List list) {
            this.f21205a = list;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) {
            try {
                EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractC4307d.f21199f, "query success, bytes length = " + bArr.length);
                }
                JSONArray jSONArrayOptJSONArray = new JSONObject(new String(bArr)).optJSONObject("car_platform").optJSONArray("cityinfo");
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    C4300b c4300b = new C4300b();
                    c4300b.f21186a = jSONObjectOptJSONObject.optInt("city_id");
                    jSONObjectOptJSONObject.optString("city_name");
                    jSONObjectOptJSONObject.optString("cityname_pinyin");
                    this.f21205a.add(c4300b);
                }
            } catch (Exception unused) {
                EnumC7268i enumC7268i2 = EnumC7268i.OPEN_SDK;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(AbstractC4307d.f21199f, "aoi info parsing error, not a RoutePoiRec");
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractC4307d.f21199f, "request mz poi render date onFailure " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.d$d */
    public class d extends AbstractC7327a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4301c f21209a;

        public d(C4301c c4301c) {
            this.f21209a = c4301c;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) {
            try {
                LogUtil.m37974e(AbstractC4307d.f21199f, "query success, bytes length = " + bArr.length);
                JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr)).optJSONObject("car_platform");
                this.f21209a.f21188b = jSONObjectOptJSONObject.optString(MessageBundle.TITLE_ENTRY);
                this.f21209a.f21187a = jSONObjectOptJSONObject.optInt("cityId");
                this.f21209a.f21189c = jSONObjectOptJSONObject.optString("cityName");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("limitData");
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    this.f21209a.f21190d.add(AbstractC4307d.this.m19059a(jSONArrayOptJSONArray.optJSONObject(i11)));
                }
            } catch (Exception unused) {
                LogUtil.m37974e(AbstractC4307d.f21199f, "aoi info parsing error, not a RoutePoiRec");
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            LogUtil.m37974e(AbstractC4307d.f21199f, "request onFailure " + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C4302d m19059a(JSONObject jSONObject) {
        C4302d c4302d = new C4302d();
        jSONObject.optString("type");
        jSONObject.optInt("category");
        jSONObject.optInt("isLocal");
        jSONObject.optInt("isLimit", -1);
        c4302d.f21191a = jSONObject.optLong("max_x");
        c4302d.f21192b = jSONObject.optLong("max_y");
        c4302d.f21193c = jSONObject.optLong("min_x");
        c4302d.f21194d = jSONObject.optLong("min_y");
        jSONObject.optInt("carType");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("policies");
        C4302d.a aVar = new C4302d.a();
        jSONObjectOptJSONObject.optString("id");
        jSONObjectOptJSONObject.optString("date");
        jSONObjectOptJSONObject.optString("rule");
        jSONObjectOptJSONObject.optString("area");
        aVar.f21196a = jSONObjectOptJSONObject.optString("geom");
        c4302d.f21195e = aVar;
        return c4302d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.d$b */
    public class b extends AbstractC7327a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4301c f21206a;

        public b(C4301c c4301c) {
            this.f21206a = c4301c;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) {
            try {
                EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractC4307d.f21199f, "query success, bytes length = " + bArr.length);
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr)).optJSONObject("car_platform");
                this.f21206a.f21188b = jSONObjectOptJSONObject.optString(MessageBundle.TITLE_ENTRY);
                this.f21206a.f21187a = jSONObjectOptJSONObject.optInt("cityId");
                this.f21206a.f21189c = jSONObjectOptJSONObject.optString("cityName");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("limitData");
                int length = jSONArrayOptJSONArray == null ? 0 : jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    this.f21206a.f21190d.add(AbstractC4307d.this.m19059a(jSONArrayOptJSONArray.optJSONObject(i11)));
                }
            } catch (Exception unused) {
                EnumC7268i enumC7268i2 = EnumC7268i.OPEN_SDK;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(AbstractC4307d.f21199f, "aoi info parsing error, not a RoutePoiRec");
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractC4307d.f21199f, "request mz poi render date onFailure " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public List<C4303e> m19068a(int i10) {
        return this.f21201b[i10].f21217d;
    }

    /* JADX INFO: renamed from: a */
    public C4301c m19066a(String str, int i10) {
        C4309f c4309f = this.f21201b[i10];
        if (c4309f.f21218e.containsKey(str)) {
            return c4309f.f21218e.get(str);
        }
        for (C4303e c4303e : c4309f.f21217d) {
            if (str.equals(Integer.toString(c4303e.f21186a))) {
                return m19067a(c4303e.f21197b);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (!enumC7268i.m38120d()) {
            return null;
        }
        enumC7268i.m38122e(f21199f, "requestRouteCityLimitation mRouteCityList not find cityId:" + str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C4301c m19067a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7336j("info_id", m19062c(list)));
        String strM19060b = m19060b(3, arrayList);
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        C4301c c4301c = new C4301c();
        C7328b.m38537a().mo18692a(strM19060b, null, new d(c4301c), c7331e);
        return c4301c;
    }

    /* JADX INFO: renamed from: a */
    public void m19070a() {
        this.f21202c.clear();
        this.f21203d.clear();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.d$c */
    public class c extends AbstractC7327a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f21208a;

        public c(AbstractC4307d abstractC4307d, List list) {
            this.f21208a = list;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) {
            try {
                EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractC4307d.f21199f, "query success, bytes length = " + bArr.length);
                }
                String str = new String(bArr);
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONObject("car_platform").optJSONArray("citylist");
                int length = jSONArrayOptJSONArray.length();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractC4307d.f21199f, "query success, city len ：" + length + "jsonStr ：" + str);
                }
                for (int i11 = 0; i11 < length; i11++) {
                    C4303e c4303e = new C4303e();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    c4303e.f21186a = jSONObjectOptJSONObject.optInt("cityId");
                    jSONObjectOptJSONObject.optString("cityname");
                    jSONObjectOptJSONObject.optString("cityname_pinyin");
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("info_id");
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i12 = 0; i12 < length2; i12++) {
                        c4303e.m19053a(jSONArrayOptJSONArray2.optString(i12));
                    }
                    this.f21208a.add(c4303e);
                }
            } catch (Exception unused) {
                EnumC7268i enumC7268i2 = EnumC7268i.OPEN_SDK;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(AbstractC4307d.f21199f, "aoi info parsing error, not a RoutePoiRec");
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractC4307d.f21199f, "request mz poi render date onFailure " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m19072b() {
        C4299a c4299a = this.f21200a;
        c4299a.f21183a = null;
        c4299a.f21184b.clear();
        this.f21200a.f21185c.clear();
    }

    /* JADX INFO: renamed from: b */
    public C4301c m19071b(String str) {
        C4299a c4299a = this.f21200a;
        if (c4299a.f21185c.containsKey(str)) {
            return c4299a.f21185c.get(str);
        }
        for (C4303e c4303e : c4299a.f21184b) {
            if (str.equals(Integer.toString(c4303e.f21186a))) {
                return m19067a(c4303e.f21197b);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (!enumC7268i.m38120d()) {
            return null;
        }
        enumC7268i.m38122e(f21199f, "requestRouteCityLimitation mRouteCityList not find cityId:" + str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    private String m19061b(List<InterfaceC7339m> list) {
        return JNITrajectoryControl.sInstance.getUrlParamsSignRp(C7329c.m38543b(list));
    }
}
