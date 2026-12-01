package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Handler;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p055ar.constants.HttpConstants;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.z */
/* JADX INFO: loaded from: classes3.dex */
public class C6830z {

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.z$a */
    public class a implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f32428a;

        public a(String str) {
            this.f32428a = str;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            return C6830z.this.m34994b(this.f32428a);
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("NavUserConfig");
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            boolean zM34993a = C6830z.this.m34993a(jSONObject);
            if (!zM34993a) {
                LogUtil.m37974e("UserConfigRequestManager", "parseResponseJSON failed");
            }
            return zM34993a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m34993a(JSONObject jSONObject) {
        StringBuilder sb2 = new StringBuilder("parseActJSON,jsonObj = ");
        sb2.append(jSONObject == null ? "null" : jSONObject.toString());
        LogUtil.m37974e("UserConfigRequestManager", sb2.toString());
        if (jSONObject == null) {
            return false;
        }
        try {
            if (jSONObject.getInt("errno") == 0) {
                m34995b(jSONObject.getJSONObject("data"));
                return true;
            }
            if (jSONObject.getInt("errno") == 0) {
                jSONObject.getString("errmsg").equals("success");
            }
            return false;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public List<InterfaceC7339m> m34994b(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            StringBuffer stringBuffer = new StringBuffer();
            String str2 = C7261e0.m38054e() + "";
            arrayList.add(new C7336j("cuid", str2));
            stringBuffer.append("cuid=" + URLEncoder.encode(str2, DataUtil.UTF8));
            arrayList.add(new C7336j(C11807bt.f67116x, "0"));
            stringBuffer.append("&os=" + URLEncoder.encode("0", DataUtil.UTF8));
            String str3 = C7261e0.m38065k() + "";
            arrayList.add(new C7336j("sv", str3));
            stringBuffer.append("&sv=" + URLEncoder.encode(str3, DataUtil.UTF8));
            String str4 = C7261e0.f34692b + "";
            arrayList.add(new C7336j("osv", str4));
            stringBuffer.append("&osv=" + URLEncoder.encode(str4, DataUtil.UTF8));
            arrayList.add(new C7336j(C11902a.f67838w, str));
            stringBuffer.append("&action=" + URLEncoder.encode(str, DataUtil.UTF8));
            C7325a.m38526a(arrayList);
            String strM23170a = C5042d.m23170a(arrayList);
            LogUtil.m37974e("UserConfigRequestManagerunsign str:", strM23170a);
            String str5 = JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a) + "";
            LogUtil.m37974e("UserConfigRequestManagerhassign sign:", str5);
            arrayList.add(new C7336j(HttpConstants.SIGN, str5));
            stringBuffer.append("&sign=" + URLEncoder.encode(str5, DataUtil.UTF8));
            LogUtil.m37974e("UserConfigRequestManagerparams:", stringBuffer.toString());
            return arrayList;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34996a(String str) {
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            LogUtil.m37974e("UserConfigRequestManager", "isNetworkAvailable = false!");
            return;
        }
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, (Handler) null, 0, 10000);
        CmdGeneralHttpRequestFunc.m20079a(c4538i, new a(str));
        C4526b.m20057a().m20064a(c4538i);
    }

    /* JADX INFO: renamed from: b */
    private void m34995b(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            LogUtil.m37974e("UserConfigRequestManager", "parseUgcvalidate, dataJSONObject == null");
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("ugcvalidate");
        if (jSONObject2 != null) {
            C6801b.m34390e().f32208e = jSONObject2.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 0);
        }
    }
}
