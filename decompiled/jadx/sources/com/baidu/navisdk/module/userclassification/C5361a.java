package com.baidu.navisdk.module.userclassification;

import android.content.Context;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5361a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.a$a */
    public class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f26204a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f26205b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC5362b f26206c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Context context, String str2, InterfaceC5362b interfaceC5362b) {
            super(str);
            this.f26204a = context;
            this.f26205b = str2;
            this.f26206c = interfaceC5362b;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5361a.this.m25698b(this.f26204a, this.f26205b, this.f26206c);
        }
    }

    /* JADX INFO: renamed from: a */
    private List<InterfaceC7339m> m25696a(String str) {
        String str2 = "";
        try {
            ArrayList arrayList = new ArrayList();
            StringBuffer stringBuffer = new StringBuffer("cuid=");
            String str3 = C7261e0.m38054e() + "";
            arrayList.add(new C7336j("cuid", str3));
            stringBuffer.append(URLEncoder.encode(str3, DataUtil.UTF8));
            arrayList.add(new C7336j(MapItem.KEY_ITEM_SID, "1"));
            stringBuffer.append("&sid=");
            stringBuffer.append(URLEncoder.encode("1", DataUtil.UTF8));
            arrayList.add(new C7336j(C11807bt.f67116x, "0"));
            stringBuffer.append("&os=");
            stringBuffer.append(URLEncoder.encode("0", DataUtil.UTF8));
            String str4 = C7261e0.m38065k() + "";
            arrayList.add(new C7336j("sv", str4));
            stringBuffer.append("&sv=");
            stringBuffer.append(URLEncoder.encode(str4, DataUtil.UTF8));
            String str5 = C7261e0.f34692b + "";
            arrayList.add(new C7336j("osv", str5));
            stringBuffer.append("&osv=");
            stringBuffer.append(URLEncoder.encode(str5, DataUtil.UTF8));
            String str6 = C4666b.m21085p() + "";
            arrayList.add(new C7336j("cityid", str6));
            stringBuffer.append("&cityid=");
            stringBuffer.append(URLEncoder.encode(str6, DataUtil.UTF8));
            arrayList.add(new C7336j("mb", VDeviceAPI.getPhoneType()));
            stringBuffer.append("&mb=");
            stringBuffer.append(URLEncoder.encode(VDeviceAPI.getPhoneType()));
            arrayList.add(new C7336j("brand", C7261e0.m38049b()));
            stringBuffer.append("&brand=");
            stringBuffer.append(URLEncoder.encode(C7261e0.m38049b(), DataUtil.UTF8));
            String strM38058g = C7261e0.m38058g();
            arrayList.add(new C7336j("pcn", strM38058g));
            stringBuffer.append("&pcn=");
            stringBuffer.append(URLEncoder.encode(strM38058g, DataUtil.UTF8));
            String str7 = C4666b.m21059g() + "";
            if (!str7.equals("null")) {
                str2 = str7;
            }
            arrayList.add(new C7336j("bduss", str2));
            stringBuffer.append("&bduss=");
            stringBuffer.append(URLEncoder.encode(str2, DataUtil.UTF8));
            arrayList.add(new C7336j("etag", str));
            stringBuffer.append("&etag=");
            stringBuffer.append(URLEncoder.encode(str, DataUtil.UTF8));
            C7325a.m38526a(arrayList);
            String strM25695a = m25695a(arrayList);
            LogUtil.m37974e("CloudUserClassConfigResource", "getReqParam --> hasSign sign = " + strM25695a);
            arrayList.add(new C7336j(HttpConstants.SIGN, strM25695a));
            stringBuffer.append("&sign=");
            stringBuffer.append(URLEncoder.encode(strM25695a, DataUtil.UTF8));
            if (!LogUtil.LOGGABLE) {
                return arrayList;
            }
            LogUtil.m37974e("CloudUserClassConfigResource", "getReqParam --> params = " + ((Object) stringBuffer));
            return arrayList;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25698b(Context context, String str, InterfaceC5362b interfaceC5362b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CloudUserClassConfigResource", "requestCloudInner --> context = " + context + ", etag = " + str + ", callback = " + interfaceC5362b);
        }
        if (!C7257c0.m38017d(context)) {
            interfaceC5362b.mo25700a(50000, (JSONObject) null);
            return;
        }
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("UserGroupConfig"), C7329c.m38542a(m25696a(str)), new b(this, interfaceC5362b), c7331e);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.a$b */
    public class b extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5362b f26208a;

        public b(C5361a c5361a, InterfaceC5362b interfaceC5362b) {
            this.f26208a = interfaceC5362b;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CloudUserClassConfigResource", "requestCloudInner::onSuccess --> statusCode = " + i10 + ", responseString = " + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("usergroup");
                if (jSONObject.optInt("errno") == 304) {
                    this.f26208a.mo25700a(304, jSONObjectOptJSONObject);
                    C5363c.m25709b(jSONObjectOptJSONObject);
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                InterfaceC5362b interfaceC5362b = this.f26208a;
                if (jSONObjectOptJSONObject2 == null) {
                    interfaceC5362b.mo25700a(40000, jSONObjectOptJSONObject);
                    C5363c.m25709b(jSONObjectOptJSONObject);
                } else {
                    interfaceC5362b.mo25701a(jSONObjectOptJSONObject2, jSONObjectOptJSONObject);
                    C5363c.m25705a(jSONObjectOptJSONObject2);
                    C5363c.m25709b(jSONObjectOptJSONObject);
                }
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CloudUserClassConfigResource", "requestInner --> exception = " + e10);
                }
                this.f26208a.mo25700a(30000, (JSONObject) null);
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CloudUserClassConfigResource", "requestCloudInner::onFailure --> statusCode = " + i10 + ", responseString = " + str + ", throwable = " + th2);
            }
            this.f26208a.mo25700a(i10, (JSONObject) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m25699a(Context context, String str, InterfaceC5362b interfaceC5362b) {
        C7424a.m39131a((AbstractRunnableC7425b) new a("CloudUserClassConfigResource::requestAllConfig", context, str, interfaceC5362b), 10002);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private String m25695a(List<InterfaceC7339m> list) {
        return C7302z.m38335a("group" + C7329c.m38543b(list) + "30e9cc480810c178406912cafbd2fd02");
    }
}
