package com.baidu.navisdk.p159ui.widget.debug;

import android.os.Handler;
import android.text.TextUtils;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.constants.HttpConstants;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CmdDebugModeGetURL {
    private static final String CACHE_FILE = C7285q0.m38240j().m38245b() + "/debug/http_debug_url.txt";
    private static final String TAG = "CmdDebugModeGetURL";
    private static JSONObject cacheUrlJson;
    private String errorMsg;
    private final List<DebugModeMessageBean> mGuideMsg = new ArrayList();

    public static void initDebugUrl() throws Throwable {
        try {
            String strM38317d = C7294v.m38317d(CACHE_FILE);
            if (TextUtils.isEmpty(strM38317d)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM38317d);
            cacheUrlJson = jSONObject;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = cacheUrlJson.getString(next);
                String strSubstring = string.substring(1);
                if (string.startsWith("0")) {
                    JNIGuidanceControl.getInstance().loadUrlAddrConfigParams(strSubstring, next);
                } else {
                    C7326b.m38528d().m38532a(strSubstring, next);
                }
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                EnumC7268i.COMMON.m38122e(TAG, "initDebugUrl,e=" + e10);
            }
        }
    }

    private void initSwitchStatus(DebugModeMessageSerBean debugModeMessageSerBean) {
        boolean zEquals;
        JSONObject jSONObject = cacheUrlJson;
        if (jSONObject == null || !jSONObject.has(debugModeMessageSerBean.value)) {
            zEquals = false;
        } else {
            zEquals = debugModeMessageSerBean.key.equals(cacheUrlJson.optString(debugModeMessageSerBean.value, "xxxxx").substring(1));
        }
        debugModeMessageSerBean.flag = zEquals;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean parseJSON(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        LogUtil.m37974e("wangyang", "parselightJSON json=" + jSONObject);
        try {
            int i10 = jSONObject.getInt("errno");
            this.errorMsg = jSONObject.getString("errmsg");
            if (i10 != 0) {
                return false;
            }
            JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("scene_list");
            List<DebugModeMessageBean> list = this.mGuideMsg;
            if (list != null) {
                list.clear();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    DebugModeMessageBean debugModeMessageBean = new DebugModeMessageBean();
                    debugModeMessageBean.mId = jSONObject2.getInt("id");
                    debugModeMessageBean.mSceneName = jSONObject2.getString("scene_name");
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("serlist");
                    for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i12);
                        DebugModeMessageSerBean debugModeMessageSerBean = new DebugModeMessageSerBean();
                        String string = jSONObject3.getString("key");
                        if (string != null) {
                            if (string.startsWith("0")) {
                                debugModeMessageSerBean.type = 0;
                            } else {
                                debugModeMessageSerBean.type = 1;
                            }
                            debugModeMessageSerBean.key = jSONObject3.getString("key").substring(2, string.length());
                            debugModeMessageSerBean.value = jSONObject3.getString("host");
                            if (debugModeMessageSerBean.key.equals("ugcControl")) {
                                debugModeMessageSerBean.key = "NavUserConfig";
                            }
                            initSwitchStatus(debugModeMessageSerBean);
                            debugModeMessageBean.serList.add(debugModeMessageSerBean);
                        }
                    }
                    this.mGuideMsg.add(debugModeMessageBean);
                }
            }
            return true;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeToSDCard(String str) {
        C7294v.m38314b(CACHE_FILE, str);
    }

    public void changedSwitchStatusToSDCard(DebugModeMessageSerBean debugModeMessageSerBean) {
        if (cacheUrlJson == null) {
            cacheUrlJson = new JSONObject();
        }
        try {
            if (cacheUrlJson.has(debugModeMessageSerBean.value) || !debugModeMessageSerBean.flag) {
                if (!cacheUrlJson.has(debugModeMessageSerBean.value) || debugModeMessageSerBean.flag) {
                    return;
                }
                cacheUrlJson.remove(debugModeMessageSerBean.value);
                return;
            }
            cacheUrlJson.put(debugModeMessageSerBean.value, debugModeMessageSerBean.type + debugModeMessageSerBean.key);
        } catch (JSONException e10) {
            if (EnumC7268i.f34754g0) {
                EnumC7268i.COMMON.m38121e("changedSwitchStatusToSDCard->e=" + e10);
                e10.printStackTrace();
            }
        }
    }

    public void clearSameKey(DebugModeMessageSerBean debugModeMessageSerBean) {
        JSONObject jSONObject = cacheUrlJson;
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        String str = debugModeMessageSerBean.type + debugModeMessageSerBean.key;
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                if (str.equals(cacheUrlJson.get(next))) {
                    cacheUrlJson.remove(next);
                }
            } catch (JSONException e10) {
                if (EnumC7268i.f34754g0) {
                    EnumC7268i.COMMON.m38121e("changedSwitchStatusToSDCard->e=" + e10);
                    e10.printStackTrace();
                }
            }
        }
    }

    public void flush() {
        if (cacheUrlJson == null) {
            return;
        }
        C7418c.m39119a().mo39126c(new AbstractC7421f<String, String>("writeToSDCard", null) { // from class: com.baidu.navisdk.ui.widget.debug.CmdDebugModeGetURL.2
            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                if (CmdDebugModeGetURL.cacheUrlJson == null) {
                    return null;
                }
                CmdDebugModeGetURL.this.writeToSDCard(CmdDebugModeGetURL.cacheUrlJson.toString());
                return null;
            }
        }, new C7420e(199, 0));
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public List<DebugModeMessageBean> getGuideMsg() {
        return this.mGuideMsg;
    }

    public boolean requestDebugModeUrl(Handler handler) {
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPPOST_FUNC, 7, handler, 1405, 10000);
        CmdGeneralHttpPostFunc.m20077a(c4538i, new CmdGeneralHttpPostFunc.InterfaceC4530a() { // from class: com.baidu.navisdk.ui.widget.debug.CmdDebugModeGetURL.1
            @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
            public List<InterfaceC7339m> getRequestParams() {
                try {
                    ArrayList arrayList = new ArrayList();
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    arrayList.add(new C7336j("ct", strValueOf));
                    URLEncoder.encode(strValueOf, DataUtil.UTF8);
                    arrayList.add(new C7336j("cuid", C7261e0.m38054e()));
                    URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8);
                    arrayList.add(new C7336j("mb", C7261e0.f34691a));
                    URLEncoder.encode(C7261e0.f34691a, DataUtil.UTF8);
                    arrayList.add(new C7336j(C11807bt.f67116x, "0"));
                    URLEncoder.encode("0", DataUtil.UTF8);
                    arrayList.add(new C7336j("p", "1"));
                    URLEncoder.encode("1", DataUtil.UTF8);
                    arrayList.add(new C7336j("sv", C7261e0.m38065k()));
                    URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8);
                    C7325a.m38526a(arrayList);
                    String strM38543b = C7329c.m38543b(arrayList);
                    LogUtil.m37974e("wangyang", "getRequestParams()=" + strM38543b);
                    arrayList.add(new C7336j(HttpConstants.SIGN, C7302z.m38345b("emode" + strM38543b + "093ca827bf3645b106fb26246bcdb43f").toLowerCase()));
                    return arrayList;
                } catch (UnsupportedEncodingException unused) {
                    return null;
                }
            }

            @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
            public int getRequestType() {
                return 1;
            }

            @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
            public String getUrl() {
                return C7326b.m38528d().m38534b("DebugModeGetURL");
            }

            @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
            public boolean parseResponseJSON(JSONObject jSONObject) {
                return CmdDebugModeGetURL.this.parseJSON(jSONObject);
            }

            public void responseImage(byte[] bArr) {
            }
        });
        C4526b.m20057a().m20064a(c4538i);
        return true;
    }

    public void reset() {
        cacheUrlJson = new JSONObject();
        flush();
    }
}
