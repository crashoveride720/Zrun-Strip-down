package com.baidu.navisdk.module.carlogo.control;

import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.module.carlogo.C5007a;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5020c;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7327a;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5011d {

    /* JADX INFO: renamed from: a */
    private InterfaceC5020c f23953a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$d */
    public class d extends AbstractC7421f<String, String> {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C5011d.this.f23953a == null) {
                return null;
            }
            C5011d.this.f23953a.onFailed();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$e */
    public class e extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23961a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i10) {
            super(str);
            this.f23961a = i10;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (C5011d.this.f23953a != null) {
                C5011d.this.f23953a.mo23048a(this.f23961a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$f */
    public class f extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f23963a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f23964b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, Bitmap bitmap, String str3) {
            super(str, str2);
            this.f23963a = bitmap;
            this.f23964b = str3;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C5011d.this.f23953a == null) {
                return null;
            }
            C5011d.this.f23953a.mo23049a(this.f23963a, this.f23964b);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$g */
    public class g extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23966a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f23967b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, String str3, String str4) {
            super(str, str2);
            this.f23966a = str3;
            this.f23967b = str4;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C5011d.this.f23953a == null) {
                return null;
            }
            C5011d.this.f23953a.mo23050b(this.f23966a, this.f23967b);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23008a(int i10, String str, String str2) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "download3DLogo: " + str + ", id:" + i10 + ", configName:" + str2);
        }
        String strM22923d = C5007a.m22923d(str, "");
        if (TextUtils.isEmpty(strM22923d)) {
            C5010c.m22980c().m23003b(i10, str, new c(str2), false, 200);
        } else {
            m23014a(strM22923d, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23017b(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "load2DCarLogo: " + str);
        }
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        C7328b.m38537a().mo18692a(str, null, new b(str), c7331e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m23020c(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData: " + str);
        }
        if (TextUtils.isEmpty(str)) {
            m23015b();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("errno", -1);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData: " + iOptInt + ", msg:" + jSONObject.optString("errmsg", ""));
            }
            if (iOptInt != 0) {
                m23015b();
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData ataJson == null");
                }
                m23015b();
                return;
            }
            int iOptInt2 = jSONObjectOptJSONObject.optInt("type", -1);
            int iOptInt3 = jSONObjectOptJSONObject.optInt("id", 0);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData mCarLogoId:" + iOptInt3);
            }
            if (iOptInt3 != 0 && iOptInt3 != 227) {
                if (iOptInt2 == 0) {
                    m23013a(jSONObjectOptJSONObject.optString("icon", null));
                    return;
                }
                if (iOptInt2 != 1) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData carType: " + iOptInt2);
                    }
                    m23015b();
                    return;
                }
                if (C5044f.m23195c().f24150s.f24252d && EnumC4802b.FUNC_CAR_LOGO_3D_SELECT.m21675b()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("extra");
                    if (jSONObjectOptJSONObject2 == null) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData extraJson == null");
                        }
                        m23015b();
                        return;
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("used_color_id", null);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData 3d carlogo used_color_id:" + strOptString);
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        m23015b();
                        return;
                    }
                    m23008a(iOptInt3, jSONObjectOptJSONObject2.optString("3d_zip", null), strOptString + ".mtl");
                    return;
                }
                m23009a((Bitmap) null, (String) null);
                return;
            }
            m23007a(iOptInt3);
        } catch (Exception e10) {
            e10.printStackTrace();
            LogUtil.printCallStack();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "parseJsonData: " + e10);
            }
            m23015b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$c */
    public class c implements InterfaceC5021d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23958a;

        public c(String str) {
            this.f23958a = str;
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22941a(String str, String str2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "download3DLogo(), filePath = " + str2 + " url = " + str);
            }
            C5011d.this.m23014a(str2, this.f23958a);
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22940a(String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "download3DLogo.onFailed: " + str);
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22938a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "download3DLogo(), url = " + str + " progress = " + i10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7331e c7331e = new C7331e();
            c7331e.f35023a = false;
            C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("carLogoCurrent"), C5011d.this.m23019c(), new C21519a(), c7331e);
            return null;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$a$a, reason: collision with other inner class name */
        public class C21519a extends AbstractC7333g {
            public C21519a() {
            }

            @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
            /* JADX INFO: renamed from: a */
            public void mo18938a(int i10, String str, Throwable th2) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CurrentCarLogoManager", "onFailure: " + i10 + ", responseString: " + str);
                    th2.printStackTrace();
                }
                C5011d.this.m23015b();
            }

            @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
            /* JADX INFO: renamed from: a */
            public void mo18937a(int i10, String str) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CurrentCarLogoManager", "onSuccess: " + i10 + ", responseString: " + str);
                }
                C5011d.this.m23020c(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23015b() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            InterfaceC5020c interfaceC5020c = this.f23953a;
            if (interfaceC5020c != null) {
                interfaceC5020c.onFailed();
                return;
            }
            return;
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new d("currentCarLogo.onFailed", null), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m23022a(int i10, InterfaceC5020c interfaceC5020c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "requestCurrentLogoInfo: " + i10);
        }
        this.f23953a = interfaceC5020c;
        C7418c.m39119a().mo39126c(new a("requestCurrentLogoInfo", null), new C7420e(99, 0));
    }

    /* JADX INFO: renamed from: a */
    private void m23013a(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "get2DCarLogo: " + str);
        }
        if (TextUtils.isEmpty(str)) {
            m23015b();
            return;
        }
        Bitmap bitmapM22924e = C5007a.m22924e(str, "");
        if (bitmapM22924e != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "get2DCarLogo bitmap != null ");
            }
            m23009a(bitmapM22924e, C5007a.m22922c(str, ""));
            return;
        }
        m23017b(str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.d$b */
    public class b extends AbstractC7327a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23956a;

        public b(String str) {
            this.f23956a = str;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) throws Throwable {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "onSuccess: " + i10);
            }
            if (bArr == null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CurrentCarLogoManager", "onSuccess binaryData ==null");
                }
                C5011d.this.m23015b();
                return;
            }
            C5007a.m22918a(this.f23956a, "", bArr);
            Bitmap bitmapM22924e = C5007a.m22924e(this.f23956a, "");
            if (bitmapM22924e != null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CurrentCarLogoManager", "get2DCarLogo bitmap != null ");
                }
                C5011d.this.m23009a(bitmapM22924e, C5007a.m22922c(this.f23956a, ""));
            } else {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CurrentCarLogoManager", "get2DCarLogo bitmap == null ");
                }
                C5011d.this.m23015b();
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "onFailure().statusCode=" + i10);
            }
            C5011d.this.m23015b();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23007a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "onLocalSuccess: " + i10);
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            InterfaceC5020c interfaceC5020c = this.f23953a;
            if (interfaceC5020c != null) {
                interfaceC5020c.mo23048a(i10);
                return;
            }
            return;
        }
        C7424a.m39137c(new e("currentCarLogo.onLocalSuccess", i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23009a(Bitmap bitmap, String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "on2DSuccess: " + str);
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            InterfaceC5020c interfaceC5020c = this.f23953a;
            if (interfaceC5020c != null) {
                interfaceC5020c.mo23049a(bitmap, str);
                return;
            }
            return;
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new f("currentCarLogo.on2DSuccess", null, bitmap, str), new C7420e(2, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23014a(String str, String str2) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            InterfaceC5020c interfaceC5020c = this.f23953a;
            if (interfaceC5020c != null) {
                interfaceC5020c.mo23050b(str, str2);
                return;
            }
            return;
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new g("currentCarLogo.on3DSuccess", null, str, str2), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m23021a() {
        this.f23953a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public HashMap<String, String> m23019c() {
        StringBuffer stringBuffer = new StringBuffer();
        HashMap<String, String> map = new HashMap<>();
        try {
            int i10 = C4864a.m22006g().m22014d() != null ? C4864a.m22006g().m22014d().f23348b : 0;
            map.put("cityCode", "" + i10);
            stringBuffer.append("&cityCode=");
            stringBuffer.append(URLEncoder.encode("" + i10, DataUtil.UTF8));
            map.put("cuid", C7261e0.m38054e());
            stringBuffer.append("&cuid=");
            stringBuffer.append(URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8));
            map.put("mb", VDeviceAPI.getPhoneType());
            stringBuffer.append("&mb=");
            stringBuffer.append(URLEncoder.encode(VDeviceAPI.getPhoneType(), DataUtil.UTF8));
            map.put(C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE);
            stringBuffer.append("&os=");
            stringBuffer.append(URLEncoder.encode(HttpConstants.OS_TYPE_VALUE, DataUtil.UTF8));
            map.put("osv", VDeviceAPI.getOsVersion());
            stringBuffer.append("&osv=");
            stringBuffer.append(URLEncoder.encode(VDeviceAPI.getOsVersion(), DataUtil.UTF8));
            boolean zM21710e = C4820j.m21710e();
            String str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            map.put(MapItem.KEY_ITEM_SID, zM21710e ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            stringBuffer.append("&sid=");
            if (C4820j.m21710e()) {
                str = "1";
            }
            stringBuffer.append(URLEncoder.encode(str, DataUtil.UTF8));
            map.put("sv", C7261e0.m38065k());
            stringBuffer.append("&sv=");
            stringBuffer.append(URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8));
            C7325a.m38525a(map);
        } catch (Exception e10) {
            LogUtil.printCallStack();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CurrentCarLogoManager", "getMethodParams: " + e10.getMessage());
            }
        }
        String strM38541a = C7329c.m38541a(map);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CurrentCarLogoManager", "getMethodParams: " + ((Object) stringBuffer));
        }
        map.put(HttpConstants.SIGN, C7302z.m38345b("mop" + strM38541a + "6456bc093ca827bf3db43fb106fb2624").toLowerCase());
        return map;
    }
}
