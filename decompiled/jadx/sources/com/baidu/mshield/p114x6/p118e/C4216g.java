package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p116c.C4206a;
import com.baidu.mshield.p114x6.p116c.C4207b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8158a;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4216g {

    /* JADX INFO: renamed from: a */
    public Context f20893a;

    public C4216g(Context context, int i10) {
        this.f20893a = context;
    }

    /* JADX INFO: renamed from: a */
    public static String m18592a(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return null;
            }
            String stringExtra = intentRegisterReceiver.getStringExtra("technology");
            return TextUtils.isEmpty(stringExtra) ? NetworkUtil.NETWORK_CLASS_UNKNOWN : stringExtra;
        } catch (Exception e10) {
            C4223f.m18642b(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m18595b() {
        Throwable th2;
        String strOptString;
        String str;
        String str2;
        String str3;
        String strOptString2 = "";
        try {
            JSONObject jSONObjectM43095a = C8158a.m43095a();
            C4134a.m17965a("praseJsonData jsonObject=" + jSONObjectM43095a);
            if (jSONObjectM43095a != null) {
                C4204b c4204b = new C4204b(this.f20893a);
                jSONObjectM43095a.put("15004", C4223f.m18629a());
                jSONObjectM43095a.put("15101", EngineImpl.getInstance(this.f20893a).getPropertyByType("cuid"));
                jSONObjectM43095a.put("15110", EngineImpl.getInstance(this.f20893a).getPropertyByType("aid"));
                jSONObjectM43095a.put("15018", EngineImpl.getInstance(this.f20893a).getPropertyByType(EngineImpl.KEY_OAID));
                String propertyByType = EngineImpl.getInstance(this.f20893a).getPropertyByType("sl");
                jSONObjectM43095a.put("07001", propertyByType);
                jSONObjectM43095a.put("02037", C4223f.m18636a(this.f20893a) ? "1" : "0");
                jSONObjectM43095a.put("17001", C4207b.m18562a());
                jSONObjectM43095a.put("06005", m18592a(this.f20893a));
                C4134a.m17967b("07001 sensor list=" + propertyByType);
                try {
                    jSONObjectM43095a.put("15100", C4223f.m18651g(this.f20893a));
                    boolean zM18575a = C4210a.m18575a(this.f20893a, C4204b.f20863n);
                    jSONObjectM43095a.put("15090", zM18575a && C4210a.m18576a(this.f20893a, C4204b.f20863n, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, true) ? "1" : "0");
                    jSONObjectM43095a.put("15093", zM18575a ? "1" : "0");
                    jSONObjectM43095a.put("15099", c4204b.m18438C() ? "0" : "1");
                } catch (Throwable th3) {
                    C4223f.m18642b(th3);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("3", EngineImpl.getInstance(this.f20893a).getPropertyByType("p"));
                jSONObject.put("4", EngineImpl.getInstance(this.f20893a).getPropertyByType("s"));
                EngineImpl.getInstance(this.f20893a).getSecApi().mo18239a(this.f20893a, jSONObject);
                jSONObjectM43095a.put("1011105", jSONObject);
                try {
                    String strM18640b = C4223f.m18640b(this.f20893a);
                    if (TextUtils.isEmpty(strM18640b)) {
                        str3 = "";
                        str2 = str3;
                    } else {
                        JSONObject jSONObject2 = new JSONObject(strM18640b);
                        String strOptString3 = jSONObject2.optString("1");
                        if (TextUtils.isEmpty(strOptString3)) {
                            str = "";
                        } else {
                            str = new String(AbstractC4128c.m17944b(Base64.decode(strOptString3.getBytes(), 0)), DataUtil.UTF8);
                            C4134a.m17965a("getJsonDataPart18 ungzDrf : ".concat(str));
                        }
                        try {
                            strOptString = jSONObject2.optString("3");
                            try {
                                strOptString2 = jSONObject2.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                            } catch (Throwable th4) {
                                th2 = th4;
                                C4223f.m18642b(th2);
                                try {
                                    jSONObjectM43095a.put("15094", C4223f.m18633a(th2));
                                } catch (Throwable th5) {
                                    C4223f.m18642b(th5);
                                }
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            strOptString = "";
                        }
                        str2 = strOptString;
                        str3 = strOptString2;
                        strOptString2 = str;
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    strOptString = "";
                    str = strOptString;
                }
                jSONObjectM43095a.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                jSONObjectM43095a.put("15082", str3 + "#" + c4204b.m18440E());
                jSONObjectM43095a.put("15083", str2);
                if (!TextUtils.isEmpty(strOptString2)) {
                    C4134a.m17965a("real machine sig is not empty");
                    C4134a.m17965a("getEmulatorResultPolicy datas===".concat(strOptString2));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List<String> listM18544a = C4206a.m18544a(strOptString2);
                    jSONObjectM43095a.put("d0005", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    JSONArray jSONArray = new JSONArray();
                    if (listM18544a != null && listM18544a.size() > 0) {
                        Iterator<String> it = listM18544a.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                        C4134a.m17965a("getEmulatorResult 15084===" + jSONArray);
                    }
                    jSONObjectM43095a.put("15084", jSONArray);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    JSONObject jSONObjectM18549b = C4206a.m18549b(strOptString2);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    C4134a.m17965a("cpp param 2 result : " + jSONObjectM18549b);
                    jSONObjectM43095a.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                    jSONObjectM43095a.put("15085", jSONObjectM18549b.toString());
                }
                if (C4210a.m18575a(this.f20893a, C4204b.f20864o)) {
                    String strM18645c = C4223f.m18645c(this.f20893a);
                    if (!TextUtils.isEmpty(strM18645c)) {
                        C4134a.m17965a("getEmulatorResultPolicy===" + strM18645c);
                        List<String> listM18544a2 = C4206a.m18544a(strM18645c);
                        JSONArray jSONArray2 = new JSONArray();
                        if (listM18544a2 != null && listM18544a2.size() > 0) {
                            Iterator<String> it2 = listM18544a2.iterator();
                            while (it2.hasNext()) {
                                jSONArray2.put(it2.next());
                            }
                            C4134a.m17965a("getEmulatorResult 14001===" + jSONArray2);
                        }
                        jSONObjectM43095a.put("14001", jSONArray2);
                    }
                }
                jSONObjectM43095a.put("15086", C4223f.m18648e() + "#" + C4223f.m18646d());
            }
            return jSONObjectM43095a;
        } catch (Throwable th8) {
            m18594a(th8);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18594a(Throwable th2) {
        C4223f.m18642b(th2);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m18593a() {
        try {
            return m18595b();
        } catch (Throwable th2) {
            m18594a(th2);
            return null;
        }
    }
}
