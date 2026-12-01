package com.baidu.mshield.p102x0.p103c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.p088b.p089a.C4127b;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.xclient.gdid.C8158a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.c.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4173a extends C4174b {

    /* JADX INFO: renamed from: a */
    public static String f20765a = "";

    /* JADX INFO: renamed from: com.baidu.mshield.x0.c.a$a */
    public static class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ JSONObject f20766a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f20767b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4198a f20768c;

        public a(JSONObject jSONObject, Context context, C4198a c4198a) {
            this.f20766a = jSONObject;
            this.f20767b = context;
            this.f20768c = c4198a;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            String str2;
            String str3;
            String str4 = "4";
            try {
                int iOptInt = this.f20766a.optInt("1", 0);
                String strOptString = this.f20766a.optString("4", "");
                String strOptString2 = this.f20766a.optString("5", "");
                String strOptString3 = this.f20766a.optString("6", "");
                int iOptInt2 = this.f20766a.has("7") ? this.f20766a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                C4134a.m17967b("detect app encryptStr====" + C4173a.f20765a);
                String strM43102b = C8158a.m43102b(C4173a.f20765a);
                C4134a.m17967b("detect app decryptStr====" + strM43102b);
                JSONObject jSONObject = !TextUtils.isEmpty(strM43102b) ? new JSONObject(strM43102b) : new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                int length = jSONObject.length();
                String str5 = ResultKt.QUERY_DEVICE_TYPE;
                String str6 = "0";
                if (length > 0) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str7 = strOptString2;
                        String next = itKeys.next();
                        String str8 = strOptString;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        JSONObject jSONObject3 = jSONObject;
                        String strOptString4 = jSONObjectOptJSONObject.optString("p");
                        String str9 = strValueOf;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                        JSONObject jSONObject4 = new JSONObject();
                        JSONObject jSONObject5 = jSONObject2;
                        PackageInfo packageInfoM18243b = C4174b.m18243b(this.f20767b, strOptString4);
                        if (packageInfoM18243b != null) {
                            str2 = next;
                            if (iOptInt == 1) {
                                jSONObject4.put(str6, C4146e.m18015a(new File(packageInfoM18243b.applicationInfo.sourceDir)));
                            }
                            jSONObject4.put("1", "1");
                            if (C4174b.m18244c(this.f20767b, strOptString4)) {
                                jSONObject4.put(str4, "1");
                            } else {
                                jSONObject4.put(str4, str6);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    iOptInt2 = iOptInt2;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    str6 = str6;
                                    String next2 = itKeys2.next();
                                    str5 = str5;
                                    String strOptString5 = jSONObjectOptJSONObject2.optString(next2);
                                    if (!TextUtils.isEmpty(strOptString5)) {
                                        JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString5).exists()) {
                                            String[] strArrM17940a = C4127b.m17940a(strOptString5);
                                            stringBuffer.append(strArrM17940a[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM17940a[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM17940a[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM17940a[3]);
                                        }
                                        arrayList.add(strOptString5);
                                        jSONObject6.put(next2, stringBuffer.toString());
                                        jSONObjectOptJSONObject2 = jSONObject7;
                                    }
                                }
                            }
                            String str10 = str5;
                            JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                            String str11 = str6;
                            int i10 = iOptInt2;
                            jSONObject4.put("3", String.valueOf(C4174b.m18241a(this.f20767b, strOptString4, arrayList)));
                            jSONObject4.put("5", jSONObject6.toString());
                            jSONObject4.put("6", packageInfoM18243b.firstInstallTime);
                            jSONObject4.put("7", packageInfoM18243b.lastUpdateTime);
                            if (jSONObject8 == null || jSONObject8.length() <= 0) {
                                str5 = str10;
                                str3 = str11;
                                jSONObject4.put(str5, str3);
                            } else {
                                str5 = str10;
                                jSONObject4.put(str5, "1");
                                str3 = str11;
                            }
                            jSONObject4.put("9", packageInfoM18243b.versionName);
                            iOptInt2 = i10;
                            if (iOptInt2 == 1) {
                                String[] strArrM18242a = C4174b.m18242a(this.f20767b, strOptString4);
                                for (int i11 = 0; i11 < strArrM18242a.length; i11++) {
                                    String str12 = strArrM18242a[i11];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str12)) {
                                        String[] strArrM17940a2 = C4127b.m17940a(str12);
                                        stringBuffer2.append(strArrM17940a2[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM17940a2[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM17940a2[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM17940a2[3]);
                                    }
                                    jSONObject4.put(String.valueOf(i11 + 10), stringBuffer2.toString());
                                }
                            }
                        } else {
                            str = str4;
                            iOptInt = iOptInt;
                            str2 = next;
                            str3 = str6;
                            jSONObject4.put("1", str3);
                        }
                        jSONObject5.put(str2, jSONObject4);
                        jSONObject2 = jSONObject5;
                        str6 = str3;
                        strOptString = str8;
                        strOptString2 = str7;
                        jSONObject = jSONObject3;
                        strValueOf = str9;
                        iOptInt = iOptInt;
                        str4 = str;
                    }
                }
                JSONObject jSONObject9 = jSONObject2;
                String str13 = strOptString;
                String str14 = strOptString2;
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("3", jSONObject9);
                jSONObject10.put(str6, strValueOf);
                jSONObject10.put("5", str13);
                jSONObject10.put("6", str14);
                jSONObject10.put("7", strOptString3);
                jSONObject10.put(str5, EngineImpl.getInstance(this.f20767b).getPropertyByType("mod"));
                jSONArray.put(jSONObject10);
                C4134a.m17967b("handleNativeCollect: upArray=" + jSONArray);
                C4179d.m18280b(this.f20767b, jSONArray, "1001159");
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(str13);
                stringBuffer3.append(JNISearchConst.LAYER_ID_DIVIDER);
                stringBuffer3.append(str14);
                stringBuffer3.append(JNISearchConst.LAYER_ID_DIVIDER);
                stringBuffer3.append(strOptString3);
                this.f20768c.m18406f(stringBuffer3.toString());
                C4173a.f20765a = "";
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18240a(Context context) {
        JSONObject jSONObjectOptJSONObject;
        try {
            C4198a c4198a = new C4198a(context);
            String strM18391c = c4198a.m18391c("plc114");
            C4134a.m17967b("handleNativeCollect: policy=" + strM18391c);
            if (TextUtils.isEmpty(strM18391c)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM18391c);
            boolean z10 = jSONObject.optInt("1", 0) == 1;
            C4134a.m17967b("handleNativeCollect: sw=" + z10);
            if (z10 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv6")) != null) {
                C4134a.m17967b("detect app encrypt===" + f20765a);
                int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                if (TextUtils.isEmpty(f20765a)) {
                    return;
                }
                new Timer().schedule(new a(jSONObjectOptJSONObject, context, c4198a), iOptInt * 1000);
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }
}
