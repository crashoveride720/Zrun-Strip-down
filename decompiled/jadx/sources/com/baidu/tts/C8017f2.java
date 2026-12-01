package com.baidu.tts;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.tools.CommonUtility;
import com.baidu.tts.tools.SharedPreferencesUtils;
import com.baidu.tts.tools.Utility;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.f2 */
/* JADX INFO: loaded from: classes3.dex */
public class C8017f2 {
    /* JADX INFO: renamed from: a */
    public static boolean m42922a(Context context, String str, String str2) {
        boolean[] zArr = {false};
        EnumC8137y2 enumC8137y2 = EnumC8137y2.STATISTICS_SERVER;
        String str3 = enumC8137y2.f39466a;
        String strM43053b = enumC8137y2.m43053b();
        String strM43052a = enumC8137y2.m43052a();
        Utility.getNetType(context);
        LoggerProxy.m42870d("StatHelper", "statHelper url:" + strM43053b);
        JSONObject jSONObject = new JSONObject();
        String strStringToMd5 = Utility.stringToMd5(str);
        String[] strArrSplit = EmbeddedSynthesizerEngine.bdTTSGetAESKEY().split(SystemInfoUtil.COLON);
        String strDecryptBASE64 = Utility.decryptBASE64(strArrSplit[0]);
        String strDecryptBASE65 = Utility.decryptBASE64(strArrSplit[1]);
        try {
            String string = SharedPreferencesUtils.getString(context, "offline_speechDatInfo", "");
            jSONObject.put("flow", str2);
            jSONObject.put("cuid", C8011e3.m42903e().m42906d());
            jSONObject.put(HttpConstants.SIGN, strStringToMd5);
            jSONObject.put("app", Utility.getPackageName(context));
            jSONObject.put("selfDef", "android.etts");
            jSONObject.put("sdkversion", "3.2.7.163009b");
            jSONObject.put("platform", Utility.getPlatform(context));
            jSONObject.put("perinfo", string);
            jSONObject.put(C11807bt.f67116x, Utility.getOS());
            jSONObject.put("sdk_name", Utility.getSdkName());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        String strAES_cbc_encrypt = CommonUtility.AES_cbc_encrypt(jSONObject.toString(), strDecryptBASE64, strDecryptBASE65);
        C7984a4 c7984a4 = new C7984a4();
        HashMap map = new HashMap();
        map.put("Host", strM43052a);
        c7984a4.f38518f = map;
        c7984a4.m42843a(strM43053b, strAES_cbc_encrypt, "POST", new a(context, zArr, str3, strM43053b));
        return zArr[0];
    }

    /* JADX INFO: renamed from: com.baidu.tts.f2$a */
    public static class a extends AbstractC8040i4 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f38811b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean[] f38812c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f38813d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38814e;

        public a(Context context, boolean[] zArr, String str, String str2) {
            this.f38811b = context;
            this.f38812c = zArr;
            this.f38813d = str;
            this.f38814e = str2;
        }

        @Override // com.baidu.tts.AbstractC8040i4
        /* JADX INFO: renamed from: a */
        public void mo42851a(int i10, Map<String, List<String>> map, String str, byte[] bArr) {
            String str2 = new String(bArr);
            LoggerProxy.m42870d("StatHelper", " statusCode: " + i10 + " response=" + new String(bArr));
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if ("0".equals(jSONObject.optString("err_no"))) {
                    long jOptLong = jSONObject.optLong("expires");
                    long jOptLong2 = jSONObject.optLong("time");
                    SharedPreferencesUtils.putLong(this.f38811b, "statistics_expires", jOptLong);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j10 = jCurrentTimeMillis - jOptLong2;
                    if (j10 >= 60000 || j10 <= 0) {
                        SharedPreferencesUtils.putLong(this.f38811b, "statistics_time", jCurrentTimeMillis);
                    } else {
                        SharedPreferencesUtils.putLong(this.f38811b, "statistics_time", jOptLong2);
                    }
                    this.f38812c[0] = true;
                    C7998c4.m42861a().m42865a(this.f38813d, this.f38814e);
                    LoggerProxy.m42870d("StatHelper", "ret=" + this.f38812c[0]);
                }
            } catch (JSONException e10) {
                LoggerProxy.m42870d("StatHelper", "parse:" + e10.toString());
            } catch (Exception e11) {
                LoggerProxy.m42870d("StatHelper", "parse:" + e11.toString());
            }
        }

        @Override // com.baidu.tts.AbstractC8040i4
        /* JADX INFO: renamed from: a */
        public void mo42852a(int i10, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2) {
            LoggerProxy.m42870d("StatHelper", " statusCode: " + i10 + " responseBody: null");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42921a(Context context, String str) {
        boolean zM42922a;
        try {
            long j10 = SharedPreferencesUtils.getLong(context, "Success_Count", 0L);
            String str2 = j10 + "." + SharedPreferencesUtils.getLong(context, "Fail_Count", 0L);
            LoggerProxy.m42870d("StatHelper", " postContent:".concat(str2));
            if (j10 < 1) {
                return false;
            }
            try {
                zM42922a = m42922a(context, str, str2);
            } catch (Error e10) {
                e10.toString();
                zM42922a = false;
            }
            Utility.setLastUploadStatTime(context, System.currentTimeMillis());
            LoggerProxy.m42870d("StatHelper", "update ret: " + zM42922a);
            if (!zM42922a) {
                return false;
            }
            SharedPreferencesUtils.putLong(context, "Success_Count", 0L);
            SharedPreferencesUtils.putLong(context, "Fail_Count", 0L);
            return true;
        } catch (Exception e11) {
            LoggerProxy.m42870d("StatHelper", "exception:" + e11.toString());
            return false;
        }
    }
}
