package com.baidu.navisdk.module.cloudconfig;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.config.jarvis.C5040b;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5042d {

    /* JADX INFO: renamed from: a */
    private C5045g f24075a;

    /* JADX INFO: renamed from: b */
    private int f24076b;

    /* JADX INFO: renamed from: c */
    private InterfaceC5046h f24077c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.d$b */
    public class b extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24080a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f24081b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f24082c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, int i10, String str2, int i11) {
            super(str);
            this.f24080a = i10;
            this.f24081b = str2;
            this.f24082c = i11;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5042d.this.m23171a(this.f24080a, this.f24081b, this.f24082c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.d$c */
    public class c extends AbstractRunnableC7425b {
        public c(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5042d.this.m23184f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016e  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca A[Catch: Exception -> 0x007b, TRY_ENTER, TryCatch #1 {Exception -> 0x007b, blocks: (B:25:0x005b, B:32:0x0089, B:34:0x008d, B:52:0x00ca, B:55:0x00d2, B:43:0x00ad, B:36:0x0096, B:41:0x00a6), top: B:106:0x005b, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd A[Catch: Exception -> 0x00e9, TRY_ENTER, TryCatch #2 {Exception -> 0x00e9, blocks: (B:59:0x00dd, B:62:0x00e5, B:77:0x0108, B:82:0x0119, B:84:0x011d, B:87:0x0128, B:90:0x0131, B:91:0x0136, B:66:0x00ef, B:74:0x0101), top: B:108:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef A[Catch: Exception -> 0x00e9, TryCatch #2 {Exception -> 0x00e9, blocks: (B:59:0x00dd, B:62:0x00e5, B:77:0x0108, B:82:0x0119, B:84:0x011d, B:87:0x0128, B:90:0x0131, B:91:0x0136, B:66:0x00ef, B:74:0x0101), top: B:108:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108 A[Catch: Exception -> 0x00e9, TryCatch #2 {Exception -> 0x00e9, blocks: (B:59:0x00dd, B:62:0x00e5, B:77:0x0108, B:82:0x0119, B:84:0x011d, B:87:0x0128, B:90:0x0131, B:91:0x0136, B:66:0x00ef, B:74:0x0101), top: B:108:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x0117  */
    /* JADX WARN: Code duplicated, block: B:82:0x0119 A[Catch: Exception -> 0x00e9, TryCatch #2 {Exception -> 0x00e9, blocks: (B:59:0x00dd, B:62:0x00e5, B:77:0x0108, B:82:0x0119, B:84:0x011d, B:87:0x0128, B:90:0x0131, B:91:0x0136, B:66:0x00ef, B:74:0x0101), top: B:108:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:84:0x011d A[Catch: Exception -> 0x00e9, TryCatch #2 {Exception -> 0x00e9, blocks: (B:59:0x00dd, B:62:0x00e5, B:77:0x0108, B:82:0x0119, B:84:0x011d, B:87:0x0128, B:90:0x0131, B:91:0x0136, B:66:0x00ef, B:74:0x0101), top: B:108:0x00db }] */
    /* JADX INFO: renamed from: a */
    private int m23169a(JSONObject jSONObject, int i10) {
        boolean z10;
        boolean z11;
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        boolean z12;
        boolean z13;
        boolean zM23177a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudConfigObtainManager", " handleResult jsonObj: " + jSONObject + ", requestType= " + i10);
        }
        boolean z14 = i10 == 1003 || i10 == 1001;
        boolean z15 = i10 == 1003 || i10 == 1002;
        if (jSONObject == null) {
            C7411b.m39083r().m39087a("7.4.1", "0", "-1", null);
            return 1;
        }
        try {
            if (LogUtil.LOGGABLE) {
                try {
                    LogUtil.m37974e("CloudConfigObtainManager", " handleResult safety errno: " + jSONObject.getInt("errno") + " errmsg: " + jSONObject.getString("errmsg"));
                } catch (Exception e10) {
                    e = e10;
                    z11 = false;
                    e.printStackTrace();
                    C7411b.m39083r().m39087a("7.4.1", "0", "-3", null);
                    if (z11) {
                        return 1;
                    }
                    return 2;
                }
            }
            int i11 = jSONObject.getInt("errno");
            try {
                if (i11 == 304) {
                    if (this.f24075a == null) {
                        this.f24075a = new C5045g();
                    }
                    if (z14) {
                        try {
                            jSONObject2 = this.f24075a.m23266f().getJSONObject("data");
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            jSONObject2 = null;
                            jSONObjectOptJSONObject = null;
                            z12 = false;
                        }
                    } else {
                        jSONObject2 = null;
                    }
                    jSONObjectOptJSONObject = z15 ? this.f24075a.m23265e() : null;
                    z12 = true;
                    if (z12) {
                        z13 = false;
                    } else {
                        jSONObject2 = jSONObject.getJSONObject("data");
                        if (z15 && jSONObject2 != null) {
                            jSONObjectOptJSONObject = jSONObject2.optJSONObject("ab_test");
                        }
                        z13 = true;
                    }
                    if (i10 == 1003) {
                        zM23177a = m23177a(jSONObject2, true);
                        if (i11 != 304 && jSONObject2 != null) {
                            m23176a(jSONObjectOptJSONObject);
                        }
                    } else if (i10 == 1001) {
                        zM23177a = m23177a(jSONObject2, true);
                    } else if (i10 == 1002 || i11 == 304) {
                        zM23177a = true;
                    } else {
                        zM23177a = jSONObject2 != null;
                        if (zM23177a) {
                            m23176a(jSONObjectOptJSONObject);
                        }
                    }
                    if (!zM23177a) {
                        C7411b.m39083r().m39087a("7.4.1", "0", "-2", null);
                        if (z13) {
                            return 1;
                        }
                        return 2;
                    }
                    if (z13) {
                        if (this.f24075a == null) {
                            this.f24075a = new C5045g();
                        }
                        if (z14 && jSONObject2 != null) {
                            this.f24075a.m23262b(jSONObject);
                        }
                        if (z15 && jSONObjectOptJSONObject != null) {
                            this.f24075a.m23259a(jSONObjectOptJSONObject);
                        }
                    }
                    C7411b.m39083r().m39087a("7.4.1", "1", null, null);
                    this.f24076b = 0;
                    return 0;
                }
                if (i11 != 0 || !jSONObject.getString("errmsg").equals("success")) {
                    z10 = false;
                    try {
                        C7411b.m39083r().m39087a("7.4.1", "0", "" + i11, null);
                        return 1;
                    } catch (Exception e12) {
                        e = e12;
                        z11 = z10;
                        e.printStackTrace();
                        C7411b.m39083r().m39087a("7.4.1", "0", "-3", null);
                        if (z11) {
                            return 2;
                        }
                        return 1;
                    }
                }
                if (i10 == 1003) {
                    zM23177a = m23177a(jSONObject2, true);
                    if (i11 != 304) {
                        m23176a(jSONObjectOptJSONObject);
                    }
                } else if (i10 == 1001) {
                    zM23177a = m23177a(jSONObject2, true);
                } else if (i10 == 1002) {
                    zM23177a = true;
                } else {
                    zM23177a = true;
                }
                if (!zM23177a) {
                    C7411b.m39083r().m39087a("7.4.1", "0", "-2", null);
                    if (z13) {
                        return 2;
                    }
                    return 1;
                }
                if (z13) {
                    if (this.f24075a == null) {
                        this.f24075a = new C5045g();
                    }
                    if (z14) {
                        this.f24075a.m23262b(jSONObject);
                    }
                    if (z15) {
                        this.f24075a.m23259a(jSONObjectOptJSONObject);
                    }
                }
                C7411b.m39083r().m39087a("7.4.1", "1", null, null);
                this.f24076b = 0;
                return 0;
            } catch (Exception e13) {
                e = e13;
                z11 = z13;
                e.printStackTrace();
                C7411b.m39083r().m39087a("7.4.1", "0", "-3", null);
                if (z11) {
                    return 2;
                }
                return 1;
            }
            jSONObject2 = null;
            jSONObjectOptJSONObject = null;
            z12 = false;
            if (z12) {
                jSONObject2 = jSONObject.getJSONObject("data");
                if (z15) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("ab_test");
                }
                z13 = true;
            } else {
                z13 = false;
            }
        } catch (Exception e14) {
            e = e14;
            z10 = false;
        }
    }

    /* JADX INFO: renamed from: b */
    private List<InterfaceC7339m> m23180b(int i10) {
        String str;
        String str2;
        String str3 = "0";
        String str4 = "1";
        try {
            ArrayList arrayList = new ArrayList();
            StringBuffer stringBuffer = new StringBuffer();
            String str5 = C7261e0.m38054e() + "";
            arrayList.add(new C7336j("cuid", str5));
            stringBuffer.append("cuid=" + URLEncoder.encode(str5, DataUtil.UTF8));
            arrayList.add(new C7336j(MapItem.KEY_ITEM_SID, "1"));
            stringBuffer.append("&sid=" + URLEncoder.encode("1", DataUtil.UTF8));
            arrayList.add(new C7336j(C11807bt.f67116x, "0"));
            stringBuffer.append("&os=" + URLEncoder.encode("0", DataUtil.UTF8));
            String str6 = C7261e0.m38065k() + "";
            arrayList.add(new C7336j("sv", str6));
            stringBuffer.append("&sv=" + URLEncoder.encode(str6, DataUtil.UTF8));
            String str7 = C7261e0.f34692b + "";
            arrayList.add(new C7336j("osv", str7));
            stringBuffer.append("&osv=" + URLEncoder.encode(str7, DataUtil.UTF8));
            if (C4820j.m21710e()) {
                String str8 = m23179b() + "";
                arrayList.add(new C7336j("cityCode", str8));
                stringBuffer.append("&cityCode=" + URLEncoder.encode(str8, DataUtil.UTF8));
            }
            arrayList.add(new C7336j("mb", VDeviceAPI.getPhoneType()));
            stringBuffer.append("&mb=" + URLEncoder.encode(VDeviceAPI.getPhoneType()));
            arrayList.add(new C7336j("brand", C7261e0.m38049b()));
            stringBuffer.append("&brand=" + URLEncoder.encode(C7261e0.m38049b(), DataUtil.UTF8));
            String strM38058g = C7261e0.m38058g();
            arrayList.add(new C7336j("pcn", strM38058g));
            stringBuffer.append("&pcn=" + URLEncoder.encode(strM38058g, DataUtil.UTF8));
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            String currentVoice = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : null;
            if (!TextUtils.isEmpty(currentVoice)) {
                str3 = currentVoice;
            }
            arrayList.add(new C7336j("tts_id", str3));
            stringBuffer.append("&tts_id=" + URLEncoder.encode(str3, DataUtil.UTF8));
            try {
                if (this.f24075a == null) {
                    this.f24075a = new C5045g();
                }
                if (i10 == 1003 || i10 == 1001) {
                    str = this.f24075a.m23268h() + "";
                } else {
                    str = "";
                }
                arrayList.add(new C7336j("etag", str));
                stringBuffer.append("&etag=" + URLEncoder.encode(str, DataUtil.UTF8));
                if (i10 == 1003) {
                    str4 = "3";
                } else if (i10 != 1001) {
                    str4 = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
                }
                arrayList.add(new C7336j("request_type", str4));
                stringBuffer.append("&request_type=" + URLEncoder.encode(str4, DataUtil.UTF8));
                if (i10 == 1003 || i10 == 1002) {
                    str2 = this.f24075a.m23263c() + "";
                } else {
                    str2 = "";
                }
                arrayList.add(new C7336j("ab_test_etag", str2));
                stringBuffer.append("&ab_test_etag=" + URLEncoder.encode(str2, DataUtil.UTF8));
                Bundle bundle = new Bundle();
                DefaultJniNavControl.sInstance.getConfigParamFromEngine(1, bundle);
                if (bundle.containsKey("polyphonic_sv")) {
                    String str9 = ((int) bundle.getDouble("polyphonic_sv")) + "";
                    arrayList.add(new C7336j("polyphonic_sv", str9));
                    stringBuffer.append("&polyphonic_sv=" + URLEncoder.encode(str9, DataUtil.UTF8));
                }
                C7325a.m38526a(arrayList);
                LogUtil.m37974e("CloudConfigObtainManagerunsign str:", m23170a(arrayList));
                String str10 = JNITrajectoryControl.sInstance.getUrlParamsSign(m23170a(arrayList)) + "";
                LogUtil.m37974e("CloudConfigObtainManagerhassign sign:", str10);
                arrayList.add(new C7336j(HttpConstants.SIGN, str10));
                stringBuffer.append("&sign=" + URLEncoder.encode(str10, DataUtil.UTF8));
                LogUtil.m37974e("CloudConfigObtainManagerparams:", stringBuffer.toString());
                return arrayList;
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                return null;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m23181c() {
        InterfaceC5046h interfaceC5046h = this.f24077c;
        if (interfaceC5046h != null) {
            interfaceC5046h.mo23122b();
            this.f24077c = null;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m23182d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudConfigObtainManager", "useABTestDataFromFile()");
        }
        if (this.f24075a == null) {
            this.f24075a = new C5045g();
        }
        try {
            JSONObject jSONObjectM23265e = this.f24075a.m23265e();
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("useABTestDataFromFile->jSONObject=");
                sb2.append(jSONObjectM23265e == null ? "null" : jSONObjectM23265e.toString());
                LogUtil.m37974e("EncryptData", sb2.toString());
            }
            if (jSONObjectM23265e != null) {
                m23176a(jSONObjectM23265e);
                return true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e("CloudConfigObtainManager", "useCloudDataFromFile() fail");
        return false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m23183e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudConfigObtainManager", "useCloudDataFromFile()");
        }
        if (this.f24075a == null) {
            this.f24075a = new C5045g();
        }
        try {
            JSONObject jSONObjectM23266f = this.f24075a.m23266f();
            JSONObject jSONObject = jSONObjectM23266f != null ? jSONObjectM23266f.getJSONObject("data") : null;
            if (jSONObject != null && m23177a(jSONObject, false)) {
                C5044f.m23195c().f24143o = true;
                return true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudConfigObtainManager", "useCloudDataFromFile() end");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m23184f() {
        m23183e();
        m23181c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.d$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24078a;

        public a(int i10) {
            this.f24078a = i10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CloudConfigObtainManager", "requestCloudConfig failed " + i10);
            }
            C5042d.this.m23172a(i10, str, this.f24078a, false);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CloudConfigObtainManager", "requestCloudConfig success " + i10);
            }
            C5042d.this.m23172a(i10, str, this.f24078a, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23187a(InterfaceC5046h interfaceC5046h) {
        this.f24077c = interfaceC5046h;
    }

    /* JADX INFO: renamed from: a */
    public void m23185a() {
        LogUtil.m37974e("CloudConfigObtainManager", "initCloudConfigOutline->");
        m23186a(1003);
    }

    /* JADX INFO: renamed from: a */
    public void m23186a(int i10) {
        C5040b.f24066g.m23159a().m23158d();
        LogUtil.m37974e("CloudConfigObtainManager", "requestCloudConfigOutline requestType=" + i10);
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            m23184f();
            return;
        }
        if (this.f24075a == null) {
            this.f24075a = new C5045g();
        }
        C7331e c7331e = new C7331e();
        c7331e.f35023a = true;
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("InitCloudConfig"), C7329c.m38542a(m23180b(i10)), new a(i10), c7331e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23172a(int i10, String str, int i11, boolean z10) {
        if (z10) {
            C7424a.m39131a((AbstractRunnableC7425b) new b("cloud_success", i10, str, i11), 10001);
        } else {
            C7424a.m39131a((AbstractRunnableC7425b) new c("cloud_fail"), 10001);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23171a(int i10, String str, int i11) {
        JSONObject jSONObject;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudConfigObtainManager", "cloudConfigSuccess ret = " + i10);
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.printStackTrace();
            jSONObject = null;
        }
        int iM23169a = m23169a(jSONObject, i11);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudConfigObtainManager", "handleResult ret = " + iM23169a);
        }
        if (iM23169a == 0) {
            C5044f.m23195c().f24143o = true;
            m23181c();
            return;
        }
        if (iM23169a == 2) {
            boolean zM23178a = m23178a(true, i11);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CloudConfigObtainManager", "restartQeqData result = " + zM23178a);
            }
            if (zM23178a) {
                return;
            } else {
                this.f24076b = 0;
            }
        }
        C5044f.m23195c().f24143o = false;
        if (i11 == 1003 || i11 == 1001) {
            m23183e();
        } else if (i11 == 1002) {
            m23182d();
        }
        m23181c();
    }

    /* JADX INFO: renamed from: a */
    private boolean m23177a(JSONObject jSONObject, boolean z10) {
        if (jSONObject == null) {
            return false;
        }
        try {
            C5044f.m23195c().f24117b = new C5044f.z0(jSONObject.getString("etag"), jSONObject.getLong("st"));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (!C5043e.f24086b.isEmpty()) {
            for (Map.Entry<String, InterfaceC5047i> entry : C5043e.f24086b.entrySet()) {
                try {
                    String key = entry.getKey();
                    InterfaceC5047i value = entry.getValue();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
                    if (jSONObjectOptJSONObject == null && LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CloudConfigObtainManager", key + " object is null");
                    }
                    value.mo23193a(jSONObjectOptJSONObject, z10);
                } catch (Throwable th2) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CloudConfigObtainManager", th2.getMessage());
                    }
                }
            }
        }
        if (!C5043e.f24087c.isEmpty()) {
            for (Map.Entry<String, InterfaceC5048j> entry2 : C5043e.f24087c.entrySet()) {
                String key2 = entry2.getKey();
                InterfaceC5048j value2 = entry2.getValue();
                Object objOpt = jSONObject.opt(key2);
                if (objOpt == null && LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CloudConfigObtainManager", key2 + " object is null");
                }
                try {
                    value2.m23270a(objOpt, z10);
                } catch (Exception e11) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CloudConfigObtainManager", e11.getMessage());
                    }
                }
            }
        }
        InterfaceC5046h interfaceC5046h = this.f24077c;
        if (interfaceC5046h == null) {
            return true;
        }
        interfaceC5046h.mo23121a(jSONObject);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m23178a(boolean z10, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudConfigObtainManager", "restartQeqData restartNeeded=" + z10 + ",requestType=" + i10 + ", mRetryCount= " + this.f24076b);
        }
        if (z10) {
            int i11 = this.f24076b + 1;
            this.f24076b = i11;
            if (i11 > 3) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CloudConfigObtainManager", "restart return, max 3");
                }
                this.f24076b = 0;
                return false;
            }
            if (this.f24075a == null) {
                this.f24075a = new C5045g();
            }
            if (i10 == 1003 || i10 == 1001) {
                this.f24075a.m23261b();
            }
            if (i10 == 1003 || i10 == 1002) {
                this.f24075a.m23258a();
            }
            m23186a(i10);
            return true;
        }
        this.f24076b = 0;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m23170a(List<InterfaceC7339m> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        int size = list.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                try {
                    strArr[i10] = (URLEncoder.encode(list.get(i10).mo38582a(), DataUtil.UTF8) + "=") + URLEncoder.encode(list.get(i10).mo38583b().replaceAll("\\\\", ""), DataUtil.UTF8);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return null;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        Arrays.sort(strArr);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < size; i11++) {
            stringBuffer.append(strArr[i11]);
            if (i11 != size - 1) {
                stringBuffer.append("&");
            }
        }
        LogUtil.m37974e("CloudConfigObtainManagerSortSequenceWithAscendingOder:", stringBuffer.toString());
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m23176a(JSONObject jSONObject) {
        C4678c.m21147p().m21148a().mo21131a(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    private int m23179b() {
        return C4666b.m21085p();
    }
}
