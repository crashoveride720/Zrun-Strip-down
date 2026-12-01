package com.baidu.tts;

import android.content.Context;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.tools.SharedPreferencesUtils;
import com.baidu.tts.tools.Utility;
import com.umeng.analytics.pro.C11791bd;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.l */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8055l implements Callable<Integer> {

    /* JADX INFO: renamed from: e */
    public static final String f38964e = "l";

    /* JADX INFO: renamed from: a */
    public String f38965a;

    /* JADX INFO: renamed from: b */
    public String f38966b;

    /* JADX INFO: renamed from: c */
    public String f38967c;

    /* JADX INFO: renamed from: d */
    public String f38968d;

    public CallableC8055l(String str, String str2, String str3, String str4) {
        this.f38965a = str;
        this.f38966b = str2;
        this.f38967c = str3;
        this.f38968d = str4;
    }

    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        String str;
        String string;
        String str2 = f38964e;
        LoggerProxy.m42870d(str2, "begins getLicense");
        C7984a4 c7984a4 = new C7984a4();
        EnumC8137y2 enumC8137y2 = EnumC8137y2.GETLICENSE_V2_SERVER;
        String str3 = enumC8137y2.f39466a;
        String strM43053b = enumC8137y2.m43053b();
        String strM43052a = enumC8137y2.m43052a();
        HashMap map = new HashMap();
        map.put("Host", strM43052a);
        c7984a4.f38518f = map;
        String str4 = this.f38968d;
        String str5 = this.f38967c;
        C8049k c8049k = new C8049k(str4);
        c8049k.f38933e = str5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LoggerProxy.m42870d(str2, "time = " + jCurrentTimeMillis);
        C8011e3 c8011e3M42903e = C8011e3.m42903e();
        Context contextM42905c = c8011e3M42903e.m42905c();
        boolean z10 = SharedPreferencesUtils.getBoolean(contextM42905c, SharedPreferencesUtils.LICENSE_IS_REGISTER, false);
        String string2 = SharedPreferencesUtils.getString(contextM42905c, SharedPreferencesUtils.LICENSE_LAST_SN, "");
        LoggerProxy.m42870d(str2, "time = " + jCurrentTimeMillis + " , isRegistered = " + z10);
        if (string2.equals(this.f38967c) && z10) {
            str = strM43053b + "/check?logid=" + jCurrentTimeMillis;
        } else {
            str = strM43053b + "/register?logid=" + jCurrentTimeMillis;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String strM42906d = c8011e3M42903e.m42906d();
            Context contextM42905c2 = c8011e3M42903e.m42905c();
            String strStringToMd5 = Utility.stringToMd5(this.f38966b + strM42906d);
            int i10 = SharedPreferencesUtils.getInt(contextM42905c2, SharedPreferencesUtils.LICENSE_LAST_ERROR_NO);
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONObject.put("cuid", strM42906d);
            jSONObject.put(HttpConstants.SIGN, strStringToMd5);
            jSONObject.put("id", this.f38966b);
            jSONObject.put("is_pid", 1);
            jSONObject.put(TtsStatsUploadBag.KEY_APP_ID, this.f38965a);
            jSONObject.put("sn", this.f38967c);
            jSONObject.put("app", Utility.getPackageName(contextM42905c2));
            jSONObject.put("selfDef", "android.etts");
            jSONObject.put(C11791bd.f66951x, Utility.getPlatform(contextM42905c2));
            jSONObject.put("errno", i10);
            jSONObject.put("sdkversion", "3.2.7.163009b");
            LoggerProxy.m42870d(str2, "getLicense params: " + jSONObject.toString());
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        c7984a4.m42843a(str, string, "POST", c8049k);
        int i11 = c8049k.f38930b;
        if (i11 == 0) {
            C7998c4.m42861a().m42865a(str3, str);
        }
        return Integer.valueOf(i11);
    }
}
